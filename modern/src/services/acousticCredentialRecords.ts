/**
 * Static reconstruction of the original GuRobot acoustic credential packer.
 *
 * IMPORTANT:
 * - This creates sensitive records containing Wi-Fi credentials.
 * - Never log, persist, analytics-track, or display the returned bytes.
 * - This is a forensic reference implementation, not a production transmitter.
 * - Validate against an owned physical robot before enabling provisioning.
 */

const MAX_RECORDS = 10;

function encodeJniModifiedUtf8(value: string): number[] {
  const bytes: number[] = [];

  // JNI GetStringUTFChars uses Modified UTF-8: NUL is C0 80, and UTF-16
  // surrogate code units are encoded separately as three-byte sequences.
  for (let index = 0; index < value.length; index += 1) {
    const codeUnit = value.charCodeAt(index);

    if (codeUnit === 0) {
      bytes.push(0xc0, 0x80);
    } else if (codeUnit <= 0x7f) {
      bytes.push(codeUnit);
    } else if (codeUnit <= 0x7ff) {
      bytes.push(0xc0 | (codeUnit >> 6));
      bytes.push(0x80 | (codeUnit & 0x3f));
    } else {
      bytes.push(0xe0 | (codeUnit >> 12));
      bytes.push(0x80 | ((codeUnit >> 6) & 0x3f));
      bytes.push(0x80 | (codeUnit & 0x3f));
    }
  }

  return bytes;
}

function hex(value: number, width = 1): number[] {
  return Array.from(value.toString(16).padStart(width, '0')).map(
    character => character.charCodeAt(0),
  );
}

/**
 * Reconstructs encodessid() records as raw bytes.
 *
 * Layout recovered from the native format strings:
 *   source = %02lx%s%s  (SSID byte length in hex, SSID, password)
 *   framed = %01x%01x%s (constant 1, recordCount - 1, source)
 *   record text = %01x%s (record index, up to 10 framed bytes)
 *   record = %s%02hhx (record text, one's-complement checksum)
 *
 * A full record is 13 bytes: one ASCII hex index, up to 10 raw Modified-UTF-8 credential bytes, and two ASCII hex checksum digits. A partial final record is shorter.
 * The native 30-byte output stride is not part of the serialized record.
 */
export function buildAcousticCredentialRecords(
  ssid: string,
  password: string,
): Uint8Array[] {
  const ssidBytes = encodeJniModifiedUtf8(ssid);
  const passwordBytes = encodeJniModifiedUtf8(password);

  const source = [
    ...hex(ssidBytes.length, 2),
    ...ssidBytes,
    ...passwordBytes,
  ];

  const recordCount = Math.ceil((source.length + 2) / 10);
  if (recordCount < 1 || recordCount > MAX_RECORDS) {
    throw new RangeError('Credential data exceeds the native record capacity.');
  }

  const framed = [...hex(1), ...hex(recordCount - 1), ...source];
  const records: Uint8Array[] = [];

  for (let recordIndex = 0; recordIndex < recordCount; recordIndex += 1) {
    const chunk = framed.slice(recordIndex * 10, (recordIndex + 1) * 10);
    const recordText = [...hex(recordIndex), ...chunk];
    const sum = recordText.reduce((total, byte) => total + byte, 0);
    const checksum = (~sum) & 0xff;
    records.push(new Uint8Array([...recordText, ...hex(checksum, 2)]));
  }

  return records;
}
