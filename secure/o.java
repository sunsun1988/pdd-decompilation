package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class o {
    public static synchronized String a(Context context, String str, Map<String, String> map) {
        String d;
        synchronized (o.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074My", "0");
            d = com.xunmeng.pinduoduo.secure.c.e.d(context, str, map);
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static synchronized void b(List<String> list) {
        synchronized (o.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074MC", "0");
            com.xunmeng.pinduoduo.secure.c.e.b(list);
        }
    }
}
