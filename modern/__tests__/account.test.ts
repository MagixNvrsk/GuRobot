import {
  validateEmailAccount,
  validateAccountPassword,
  validateAccountName,
  checkEmailAccount,
  signInWithEmail,
  signUpWithEmail,
  requestEmailVerificationCode,
  verifyEmailAccount,
} from '../src/services/account';

const options = {accessToken: 'runtime-test-token'};

describe('email account validation', () => {
  test('normalizes email whitespace and rejects invalid addresses', () => {
    expect(validateEmailAccount('  child@example.com  ')).toBe('child@example.com');
    expect(() => validateEmailAccount('not-an-email')).toThrow('INVALID_EMAIL');
  });

  test('enforces the recovered 8–32 character password range', () => {
    expect(() => validateAccountPassword('short')).toThrow('INVALID_PASSWORD_LENGTH');
    expect(() => validateAccountPassword('x'.repeat(33))).toThrow('INVALID_PASSWORD_LENGTH');
    expect(() => validateAccountPassword('12345678')).not.toThrow();
  });

  test('enforces the recovered 3–16 character account-name range', () => {
    expect(() => validateAccountName('ab')).toThrow('INVALID_ACCOUNT_NAME_LENGTH');
    expect(() => validateAccountName('x'.repeat(17))).toThrow('INVALID_ACCOUNT_NAME_LENGTH');
    expect(validateAccountName('  Alex  ')).toBe('Alex');
  });
});

describe('recovered account API calls', () => {
  const originalFetch = globalThis.fetch;

  afterEach(() => {
    globalThis.fetch = originalFetch;
    jest.restoreAllMocks();
  });

  test('checks email availability using the recovered request body', async () => {
    const fetchMock = jest.fn().mockResolvedValue({
      ok: true,
      text: async () => JSON.stringify({errcode: 0, data: {available: true}}),
    });
    globalThis.fetch = fetchMock as any;
    const result = await checkEmailAccount('child@example.com', options);
    expect(result.errcode).toBe(0);
    const [url, request] = fetchMock.mock.calls[0];
    expect(String(url)).toContain('/mobile/user/account/check');
    expect(JSON.parse(request.body)).toEqual({account: 'child@example.com'});
  });

  test('signs in with the recovered account/password body', async () => {
    const fetchMock = jest.fn().mockResolvedValue({
      ok: true,
      text: async () => JSON.stringify({errcode: 0, data: {user_id: 'test-user'}}),
    });
    globalThis.fetch = fetchMock as any;
    const result = await signInWithEmail({account: 'child@example.com', password: '12345678'}, options);
    expect(result.data?.user_id).toBe('test-user');
    expect(JSON.parse(fetchMock.mock.calls[0][1].body)).toEqual({
      account: 'child@example.com',
      password: '12345678',
    });
  });

  test('signs up only when explicitly invoked with the recovered body', async () => {
    const fetchMock = jest.fn().mockResolvedValue({
      ok: true,
      text: async () => JSON.stringify({errcode: 0, data: {user_id: 'new-user'}}),
    });
    globalThis.fetch = fetchMock as any;
    await signUpWithEmail({account: 'child@example.com', password: '12345678', name: 'Alex'}, options);
    expect(String(fetchMock.mock.calls[0][0])).toContain('/mobile/user/signup');
    expect(JSON.parse(fetchMock.mock.calls[0][1].body)).toEqual({
      account: 'child@example.com',
      password: '12345678',
      name: 'Alex',
    });
  });
});

describe('recovered email verification API calls', () => {
  const originalFetch = globalThis.fetch;

  afterEach(() => {
    globalThis.fetch = originalFetch;
    jest.restoreAllMocks();
  });

  test('requests the code using the original email field', async () => {
    const fetchMock = jest.fn().mockResolvedValue({
      ok: true,
      text: async () => JSON.stringify({errcode: 0, data: '12345'}),
    });
    globalThis.fetch = fetchMock as any;
    const result = await requestEmailVerificationCode('child@example.com', options);
    expect(result.data).toBe('12345');
    expect(String(fetchMock.mock.calls[0][0])).toContain('/mobile/user/email/code');
    expect(JSON.parse(fetchMock.mock.calls[0][1].body)).toEqual({email: 'child@example.com'});
  });

  test('confirms the code using the original email and numeric code fields', async () => {
    const fetchMock = jest.fn().mockResolvedValue({
      ok: true,
      text: async () => JSON.stringify({errcode: 0, data: {}}),
    });
    globalThis.fetch = fetchMock as any;
    await verifyEmailAccount('child@example.com', '01234', options);
    expect(String(fetchMock.mock.calls[0][0])).toContain('/mobile/user/email/auth');
    expect(JSON.parse(fetchMock.mock.calls[0][1].body)).toEqual({
      email: 'child@example.com',
      code: 1234,
    });
  });

  test('rejects verification codes that are not five digits', async () => {
    await expect(verifyEmailAccount('child@example.com', '1234', options))
      .rejects.toThrow('INVALID_EMAIL_VERIFICATION_CODE');
  });
});
