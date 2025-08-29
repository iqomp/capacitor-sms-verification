export interface SmsVerificationPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
