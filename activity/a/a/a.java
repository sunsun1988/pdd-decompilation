package com.xunmeng.pinduoduo.activity.a.a;

import android.app.Activity;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Activity activity, b bVar) {
        if (bVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Mb", "0");
            return;
        }
        try {
            Object a2 = bVar.a();
            if (a2 == activity) {
                bVar.b();
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Mc", "0");
            } else if ((a2 instanceof Activity) && com.xunmeng.pinduoduo.util.a.d((Activity) a2)) {
                bVar.b();
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Md", "0");
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Me", "0");
                c.c(bVar);
            }
        } catch (Throwable th) {
            Logger.e("LeakFixes", th);
        }
    }
}
