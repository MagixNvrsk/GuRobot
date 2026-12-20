/**
 * HTTPS-only client for the recovered GuRobot API.
 *
 * The original APK puts access_token, version and regionCode in the URL query
 * string. The modern app must receive a rotated/server-issued token at runtime;
 * the exposed legacy APK token is intentionally not embedded here.
 */
const API_ORIGIN = 'https://api.en.gurobot.cn';
const API_VERSION = 'v1';
const DEFAULT_APP_VERSION = '1.1.0';
const DEFAULT_REGION_CODE = 'en-US';
const DEFAULT_TIMEOUT_MS = 15000;

export type ApiRequestOptions = {
  /** Runtime credential supplied by the app's authenticated session. */
  accessToken: string;
  appVersion?: string;
  regionCode?: string;
  queryParams?: Record<string, string>;
  timeoutMs?: number;
};

export class ApiError extends Error {
  readonly status: number;
  readonly responseBody: unknown;

  constructor(message: string, status: number, responseBody: unknown) {
    super(message);
    this.name = 'ApiError';
    this.status = status;
    this.responseBody = responseBody;
  }
}

function parseResponseBody(text: string): unknown {
  if (!text) return null;
  try {
    return JSON.parse(text);
  } catch {
    return text;
  }
}

export async function postApi<TResponse, TBody extends object>(
  path: string,
  body: TBody,
  options: ApiRequestOptions,
): Promise<TResponse> {
  if (!options.accessToken.trim()) {
    throw new Error('A runtime GuRobot access token is required');
  }
  if (!path.startsWith('/') || path.startsWith('//')) {
    throw new Error('API path must be an absolute path within the configured API origin');
  }

  // Recovered from the original APK URL builder:
  // ?access_token=...&version=1.0.1&regionCode=<device region>
  // Never hard-code the APK's exposed static token in the modern app.
  const query = new URLSearchParams({
    ...(options.queryParams || {}),
    access_token: options.accessToken,
    version: options.appVersion ?? DEFAULT_APP_VERSION,
    regionCode: options.regionCode ?? DEFAULT_REGION_CODE,
  });
  const url = `${API_ORIGIN}/web_api/${API_VERSION}${path}?${query.toString()}`;
  const controller = new AbortController();
  const timeout = setTimeout(
    () => controller.abort(),
    options.timeoutMs ?? DEFAULT_TIMEOUT_MS,
  );

  try {
    const response = await fetch(url, {
      method: 'POST',
      headers: {
        Accept: 'application/json',
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(body),
      signal: controller.signal,
    });

    const responseText = await response.text();
    const responseBody = parseResponseBody(responseText);
    if (!response.ok) {
      throw new ApiError(
        `GuRobot API request failed with HTTP ${response.status}`,
        response.status,
        responseBody,
      );
    }
    return responseBody as TResponse;
  } finally {
    clearTimeout(timeout);
  }
}

/** Recovered endpoint identifiers. Mutating methods require explicit confirmation. */
export const API_PATHS = {
  accountSignIn: '/mobile/user/signin',
  accountSignUp: '/mobile/user/signup',
  accountCheck: '/mobile/user/account/check',
  accountEmailCode: '/mobile/user/email/code',
  accountEmailAuth: '/mobile/user/email/auth',
  deviceInfoById: '/device/info/by_id',
  bindDevice: '/device/bind',
  bindDeviceByUuid: '/device/bind/by_uuid',
  deviceList: '/device/list',
  deviceAppVersion: '/device/app/version',
  deviceOtaNewVersionByUuid: '/device/ota/new_version/by_uuid',
} as const;
