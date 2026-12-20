import {NativeModules} from 'react-native';

type GuRobotSecurePreferences = {
  getAccessToken(): Promise<string | null>;
  setAccessToken(token: string): Promise<boolean>;
  clearAccessToken(): Promise<boolean>;
};

const securePreferences = NativeModules.GuRobotPreferences as
  | GuRobotSecurePreferences
  | undefined;

function requireSecurePreferences(): GuRobotSecurePreferences {
  if (
    !securePreferences ||
    typeof securePreferences.getAccessToken !== 'function' ||
    typeof securePreferences.setAccessToken !== 'function' ||
    typeof securePreferences.clearAccessToken !== 'function'
  ) {
    throw new Error('ANDROID_SECURE_SESSION_STORE_UNAVAILABLE');
  }
  return securePreferences;
}

/** Reads the session credential from Android Keystore-backed encrypted storage. */
export async function readSessionAccessToken(): Promise<string | null> {
  const token = await requireSecurePreferences().getAccessToken();
  return token && token.length > 0 ? token : null;
}

/** Stores a runtime-issued credential; never logs or mirrors it into JS preferences. */
export async function saveSessionAccessToken(token: string): Promise<void> {
  if (!token.trim()) throw new Error('EMPTY_SESSION_ACCESS_TOKEN');
  const saved = await requireSecurePreferences().setAccessToken(token);
  if (!saved) throw new Error('SESSION_ACCESS_TOKEN_SAVE_FAILED');
}

/** Removes the encrypted session credential during sign-out. */
export async function removeSessionAccessToken(): Promise<void> {
  const cleared = await requireSecurePreferences().clearAccessToken();
  if (!cleared) throw new Error('SESSION_ACCESS_TOKEN_CLEAR_FAILED');
}
