import { WebPlugin } from '@capacitor/core';

import type { SmsVerificationPlugin } from './definitions';

export class SmsVerificationWeb extends WebPlugin implements SmsVerificationPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
