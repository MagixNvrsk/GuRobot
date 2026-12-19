import {buildAcousticCredentialRecords} from '../src/services/acousticCredentialRecords';

function ascii(bytes: Uint8Array): string {
  return String.fromCharCode(...bytes);
}

describe('buildAcousticCredentialRecords', () => {
  it('builds a single record with the recovered header and checksum', () => {
    const [record] = buildAcousticCredentialRecords('abc', 'pw');

    // source = "03abcpw"; framed = "1003abcpw"
    // record text = "01003abcpw"; checksum = one's-complement byte sum.
    const recordText = '01003abcpw';
    const checksum = (~Array.from(recordText).reduce(
      (sum, character) => sum + character.charCodeAt(0),
      0,
    )) & 0xff;

    expect(ascii(record)).toBe(
      recordText + checksum.toString(16).padStart(2, '0'),
    );
  });

  it('splits a longer credential string into indexed 10-byte chunks', () => {
    const records = buildAcousticCredentialRecords('MyWifi', 'secret');

    expect(records).toHaveLength(2);
    expect(records[0]).toHaveLength(13);
    expect(records[1].length).toBeLessThan(13);
    expect(ascii(records[0]).startsWith('011')).toBe(true);
    expect(ascii(records[1]).startsWith('1')).toBe(true);
  });

  it('uses JNI Modified UTF-8 for embedded NUL and supplementary characters', () => {
    const [withNul] = buildAcousticCredentialRecords('a\u0000b', '');
    const [withEmoji] = buildAcousticCredentialRecords('😀', '');

    // MUTF-8 NUL is C0 80; the SSID byte length is 4, not JS length 3.
    expect(Array.from(withNul)).toContain(0xc0);
    expect(Array.from(withNul)).toContain(0x80);
    expect(ascii(withNul).slice(1, 3)).toBe('10');
    // A supplementary character is two UTF-16 surrogates, each encoded in 3 bytes.
    expect(Array.from(withEmoji)).toHaveLength(2 + 1 + 2 + 6 + 2);
    expect(ascii(withEmoji).slice(1, 3)).toBe('06');
  });

  it('rejects inputs exceeding the native ten-record capacity', () => {
    expect(() => buildAcousticCredentialRecords('s'.repeat(32), 'p'.repeat(80)))
      .toThrow(RangeError);
  });
});
