import { registerPlugin } from '@capacitor/core'
import type { SmsVerificationPlugin } from './definitions'

const SmsVerification = registerPlugin<SmsVerificationPlugin>('SmsVerification')

export * from './definitions';
export { SmsVerification };
