# capacitor-sms-verification

Implementation of [Android sms-retriever](https://developer.android.com/identity/sms-retriever) feature for capacitor project.

It only support android for now.

## Install

```bash
npm install capacitor-sms-verification
npx cap sync
```

## Usage

After installation completed, continue the process as below:

1. Get app signature, this step should be removed on production. Please follow
[this instruction](https://developers.google.com/identity/sms-retriever/verify#computing_your_apps_hash_string)
to generate app signature on production.

```js
import { SmsVerification } from 'capacitor-sms-verification'

const appSignature = SmsVerification.getAppSignatures()
// Append the appSignature to the very bottom of sms content.
```

2. Start listening for `SMSVerificationReceived` of `SmsVerification` for incoming
sms verification and take action based on sms content

```js
import { SmsVerification } from 'capacitor-sms-verification'

SmsVerification.addListener('SMSVerificationReceived', sms => {
    let text = sms.text
    // Do something with the text

    // Remove all started listener
    SmsVerification.removeAllListeners()
})
```

3. Send request to server and start sms-retriever service

```js
import { SmsVerification } from 'capacitor-sms-verification'

// api.post('/me/login', {phone})
SmsVerification.startListening()
```

## API

<docgen-index>

* [`addListener('SMSVerificationReceived', ...)`](#addlistenersmsverificationreceived-)
* [`getAppSignatures()`](#getappsignatures)
* [`removeAllListeners()`](#removealllisteners)
* [`startListening()`](#startlistening)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### addListener('SMSVerificationReceived', ...)

```typescript
addListener(eventName: 'SMSVerificationReceived', listenerFunc: (result: SMSVerificationResult) => void) => Promise<PluginListenerHandle>
```

Start listening for incoming sms verification

| Param              | Type                                                                                         |
| ------------------ | -------------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'SMSVerificationReceived'</code>                                                       |
| **`listenerFunc`** | <code>(result: <a href="#smsverificationresult">SMSVerificationResult</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 1.0.0

--------------------


### getAppSignatures()

```typescript
getAppSignatures() => Promise<void>
```

Get for development app signature

**Since:** 1.0.0

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

Remove listener for sms verification

**Since:** 1.0.0

--------------------


### startListening()

```typescript
startListening() => Promise<void>
```

Start listening for SMS verification

**Since:** 1.0.0

--------------------


### Interfaces


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### SMSVerificationResult

| Prop       | Type                | Description  | Since |
| ---------- | ------------------- | ------------ | ----- |
| **`text`** | <code>string</code> | The SMS text | 1.0.0 |

</docgen-api>
