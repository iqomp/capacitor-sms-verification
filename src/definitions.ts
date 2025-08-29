import type { PluginListenerHandle } from '@capacitor/core';

export interface SMSVerificationResult {
  /**
   * The SMS text
   * @since 1.0.0
   */
  text: string;
}

export interface SmsVerificationPlugin {
  /**
   * Start listening for incoming sms verification
   * @since 1.0.0
   */
  addListener(
    eventName: 'SMSVerificationReceived',
    listenerFunc: (result: SMSVerificationResult) => void
  ): Promise<PluginListenerHandle>;

  /**
   * Get for development app signature
   * @since 1.0.0
   */
  getAppSignatures(): Promise<void>;

  /**
   * Remove listener for sms verification
   * @since 1.0.0
   */
  removeAllListeners(): Promise<void>;

  /**
   * Start listening for SMS verification
   * @since 1.0.0
   */
  startListening(): Promise<void>;
}
