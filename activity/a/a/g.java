package com.xunmeng.pinduoduo.activity.a.a;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g extends a {
    private static Field c;
    private static Field d;
    private static Field e;
    private static boolean f;

    private b g(Activity activity) {
        try {
            View peekDecorView = activity.getWindow().peekDecorView();
            if (peekDecorView == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ml", "0");
                return null;
            }
            if (c == null) {
                c = com.xunmeng.pinduoduo.activity.a.b.g.b(peekDecorView.getClass(), "mDecorCaptionView");
            }
            Object obj = c.get(peekDecorView);
            if (obj == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Mo", "0");
                return null;
            }
            if (d == null) {
                d = com.xunmeng.pinduoduo.activity.a.b.g.b(obj.getClass(), "mVivoDecorCaptionView");
            }
            Object obj2 = d.get(obj);
            if (obj2 == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071ML", "0");
                return null;
            }
            if (e == null) {
                e = com.xunmeng.pinduoduo.activity.a.b.g.b(obj2.getClass(), "mOwner");
            }
            return new b(obj2, e);
        } catch (Throwable th) {
            Logger.e("LeakFixes", th);
            f = true;
            return null;
        }
    }

    public void b(Activity activity) {
        if (activity != null && Build.VERSION.SDK_INT >= 31 && ((!f) & RomOsUtil.c())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Mm", "0");
            try {
                b g = g(activity);
                if (g != null) {
                    g.b();
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Mn", "0");
                }
            } catch (Throwable th) {
                Logger.e("LeakFixes", th);
            }
        }
    }
}
