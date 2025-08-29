package com.iqbalfn.capacitor.smsverification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import com.getcapacitor.Plugin;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;

public class SmsVerification extends BroadcastReceiver {
    private SmsVerificationPlugin plugin;

    @Override
    public void onReceive(Context context, Intent intent) {
        if (SmsRetriever.SMS_RETRIEVED_ACTION.equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            Status status = (Status) extras.get(SmsRetriever.EXTRA_STATUS);

            switch(status.getStatusCode()) {
                case CommonStatusCodes.SUCCESS:
                    String message = extras.getString(SmsRetriever.EXTRA_SMS_MESSAGE);
                    assert message != null;
                    this.plugin.onSMSVerificationReceived(message);
                case CommonStatusCodes.TIMEOUT:
                    break;
            }
        }
    }

    public SmsVerification(SmsVerificationPlugin plugin) {
        this.plugin = plugin;
    }
}
