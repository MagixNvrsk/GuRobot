import {API_PATHS, postApi, type ApiRequestOptions} from './apiClient';

export type AccountApiEnvelope<TData = unknown> = {
  errcode: number | string;
  data?: TData;
  message?: string;
  msg?: string;
};

export type AccountSessionData = {
  user_id?: string | number;
  account?: string;
  [key: string]: unknown;
};

export type AccountCheckData = {
  [key: string]: unknown;
};

export type SignInInput = {account: string; password: string};
export type SignUpInput = {account: string; password: string; name: string};

function requireTrimmed(value: string, field: string): string {
  const result = value.trim();
  if (!result) throw new Error(`${field} is required`);
  return result;
}

export function validateEmailAccount(account: string): string {
  const email = requireTrimmed(account, 'EMAIL');
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
    throw new Error('INVALID_EMAIL');
  }
  return email;
}

export function validateAccountPassword(password: string): void {
  if (password.length < 8 || password.length > 32) {
    throw new Error('INVALID_PASSWORD_LENGTH');
  }
}

export function validateAccountName(name: string): string {
  const value = requireTrimmed(name, 'NAME');
  if (value.length < 3 || value.length > 16) {
    throw new Error('INVALID_ACCOUNT_NAME_LENGTH');
  }
  return value;
}

/**
 * Calls only the account endpoints recovered from the original application.
 * The app-level errcode is returned unchanged because its success/error
 * mapping must be confirmed against a live backend response.
 */
export function checkEmailAccount(
  account: string,
  options: ApiRequestOptions,
): Promise<AccountApiEnvelope<AccountCheckData>> {
  const email = validateEmailAccount(account);
  return postApi(API_PATHS.accountCheck, {account: email}, options);
}

export function signInWithEmail(
  input: SignInInput,
  options: ApiRequestOptions,
): Promise<AccountApiEnvelope<AccountSessionData>> {
  const account = validateEmailAccount(input.account);
  validateAccountPassword(input.password);
  return postApi(API_PATHS.accountSignIn, {account, password: input.password}, options);
}

export function signUpWithEmail(
  input: SignUpInput,
  options: ApiRequestOptions,
): Promise<AccountApiEnvelope<AccountSessionData>> {
  const account = validateEmailAccount(input.account);
  validateAccountPassword(input.password);
  const name = validateAccountName(input.name);
  return postApi(API_PATHS.accountSignUp, {account, password: input.password, name}, options);
}


/** Requests the original app's five-digit mailbox verification code. */
export function requestEmailVerificationCode(
  emailAccount: string,
  options: ApiRequestOptions,
): Promise<AccountApiEnvelope<EmailVerificationCode>> {
  const email = validateEmailAccount(emailAccount);
  return postApi(API_PATHS.accountEmailCode, {email}, options);
}

/** Confirms the mailbox using the original {email, code} request contract. */
export function verifyEmailAccount(
  emailAccount: string,
  code: string,
  options: ApiRequestOptions,
): Promise<AccountApiEnvelope<unknown>> {
  const email = validateEmailAccount(emailAccount);
  if (!/^\\d{5}$/.test(code)) throw new Error('INVALID_EMAIL_VERIFICATION_CODE');
  return postApi(API_PATHS.accountEmailAuth, {email, code: Number(code)}, options);
}
