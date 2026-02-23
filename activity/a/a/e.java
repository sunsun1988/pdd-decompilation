package com.xunmeng.pinduoduo.activity.a.a;

import android.app.Activity;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.TextUtils;
import android.view.Choreographer;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends a {
    private static Field c;
    private static Field d;
    private static Field e;
    private static Field f;
    private static boolean g;

    private b h() {
        try {
            if (c == null) {
                c = com.xunmeng.pinduoduo.activity.a.b.g.b(Choreographer.class, "mboostfwkAdapter");
            }
            Object obj = c.get(null);
            if (obj == null) {
                return null;
            }
            if (d == null) {
                d = com.xunmeng.pinduoduo.activity.a.b.g.b(obj.getClass(), "mScrollScenario");
            }
            Object obj2 = d.get(obj);
            if (obj2 == null) {
                return null;
            }
            if (e == null) {
                e = com.xunmeng.pinduoduo.activity.a.b.g.b(obj2.getClass(), "mContext");
            }
            Object obj3 = e.get(obj2);
            if (obj3 != null && TextUtils.equals(obj3.getClass().getName(), ContextWrapper.class.getName())) {
                if (f == null) {
                    f = com.xunmeng.pinduoduo.activity.a.b.g.b(ContextWrapper.class, "mBase");
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071My", "0");
                Field field = f;
                if (field != null) {
                    return new b(obj3, field);
                }
            }
            return new b(obj2, e);
        } catch (Throwable th) {
            Logger.e("LeakFixes", th);
            g = true;
            return null;
        }
    }

    public void b(Activity activity) {
        if (activity != null && Build.VERSION.SDK_INT >= 31 && !g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Mx", "0");
            a(activity, h());
        }
    }
}
