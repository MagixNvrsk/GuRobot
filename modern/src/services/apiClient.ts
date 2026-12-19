/**
 * HTTPS-only client for the recovered GuRobot API.
 * No legacy static token or permissive TLS behavior is reproduced.
 */
const API_ORIGIN = 'https://api.en.gurobot.cn';
const API_VERSION = 'v1';
const DEFAULT_TIMEOUT_MS = 15000;

export type ApiRequestOptions = {
  accessToken: string;
  regionCode?: string;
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
    throw new Error('An authenticated access token is required');
  }
  if (!path.startsWith('/') || path.startsWith('//')) {
    throw new Error('API path must be an absolute path within the configured API origin');
  }

  const query = new URLSearchParams({
    app_version: '1.1.0',
    region_code: options.regionCode || '',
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
        Authorization: `Bearer ${options.accessToken}`,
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

/** Recovered endpoint identifiers; request/response payloads still require validation. */
export const API_PATHS = {
  deviceInfoById: '/device/info/by_id',
  bindDevice: '/device/bind',
  bindDeviceByUuid: '/device/bind/by_uuid',
  deviceList: '/device/list',
} as const;
