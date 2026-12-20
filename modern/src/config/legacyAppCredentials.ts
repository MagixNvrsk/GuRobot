/**
 * Application-level credential recovered from the original GuRobot 1.0.1 APK.
 * This is a shared app credential, NOT a user's login/session token.
 * The original APK embeds it in JavaScript and sends it as the access_token
 * query parameter for API calls and as the token header for voice uploads.
 * It is already extractable from the distributed APK; do not treat it as a
 * secret or use it to identify an individual user.
 */
/** Header used by the legacy multipart voice-upload endpoint. */
export function createLegacyAppTokenHeader(): {token: string} {
  return {token: LEGACY_APP_ACCESS_TOKEN};
}

export const LEGACY_APP_ACCESS_TOKEN = '82500370-c0df-11e5-b57f-57604e1441bf';
