package com.xunmeng.pinduoduo.patch;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SampleResultReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            try {
                if (intent.getAction() != null) {
                    String action = intent.getAction();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074gY\u0005\u0007%s", "0", action);
                    if (j$$ExternalSynthetic0.m0(action, "ACTION_SET_PATCH_CLEAN")) {
                        com.xunmeng.pinduoduo.volantis.d.a.b().d();
                    } else if (j$$ExternalSynthetic0.m0(action, "ACTION_ON_PATCH_RECEIVED")) {
                        String stringExtra = intent.getStringExtra("path");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            com.xunmeng.pinduoduo.volantis.d.a.b().c(stringExtra);
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.e("Upgrade.SampleResultReceiver", "[onReceive] error", th);
            }
        }
    }
}
