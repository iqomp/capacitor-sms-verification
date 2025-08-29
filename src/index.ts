import { registerPlugin } from '@capacitor/core';

import type { SmsVerificationPlugin } from './definitions';

const SmsVerification = registerPlugin<SmsVerificationPlugin>('SmsVerification', {
  web: () => import('./web').then((m) => new m.SmsVerificationWeb()),
});

export * from './definitions';
export { SmsVerification };
