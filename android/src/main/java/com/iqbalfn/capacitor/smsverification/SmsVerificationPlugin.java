package com.iqbalfn.capacitor.smsverification;

import android.content.Context;
import android.content.IntentFilter;

import androidx.core.content.ContextCompat;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.auth.api.phone.SmsRetrieverClient;
import com.google.android.gms.tasks.Task;

import java.util.ArrayList;

@CapacitorPlugin(name = "SmsVerification")
public class SmsVerificationPlugin extends Plugin {
    PluginCall call;
    private SmsVerification implementation;

    public void onSMSVerificationReceived(String text) {
        JSObject ret = new JSObject();
        ret.put("text", text);
        notifyListeners("SMSVerificationReceived", ret);
    }

    @PluginMethod
    public void getAppSignatures(PluginCall call) {
        AppSignatureHelper helper = new AppSignatureHelper(getContext());
        ArrayList<String> appCodes = helper.getAppSignatures();
        JSObject ret = new JSObject();
        ret.put("signature", appCodes);
        call.resolve(ret);
    }

    @PluginMethod
    public void startListening(PluginCall call) {
        this.call = call;
        Context context = getContext();
        SmsRetrieverClient client = SmsRetriever.getClient(context);
        Task<Void> task = client.startSmsRetriever();
        SmsVerification verifier = new SmsVerification(this);
        IntentFilter filter = new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION);
        int flags = ContextCompat.RECEIVER_EXPORTED;
        ContextCompat.registerReceiver(context, verifier, filter, flags);
    }
}
