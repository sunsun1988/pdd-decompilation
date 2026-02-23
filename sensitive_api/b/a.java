package com.xunmeng.pinduoduo.sensitive_api.b;

import android.content.Context;
import android.media.Ringtone;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String a(Ringtone ringtone, Context context, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("1", "99", str);
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074MV", "0");
            return com.pushsdk.a.d;
        }
        return ringtone.getTitle(context);
    }
}
