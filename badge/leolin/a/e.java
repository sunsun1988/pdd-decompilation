package com.xunmeng.pinduoduo.badge.leolin.a;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotRomOsUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.badge.leolin.ShortcutBadgeException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends f {
    public static com.android.efix.a c;
    private int d = -1;
    private int e = -1;

    private Object g(Class cls, String str, Class[] clsArr, Object[] objArr) {
        Method h;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{cls, str, clsArr, objArr}, this, c, false, 4708);
        if (c2.f1422a) {
            return c2.b;
        }
        if (cls == null || j(str) || (h = h(cls, str, clsArr)) == null) {
            return null;
        }
        h.setAccessible(true);
        try {
            return h.invoke(null, objArr);
        } catch (IllegalAccessException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        } catch (InvocationTargetException e2) {
            ThrowableExtension.printStackTrace(e2);
            return null;
        }
    }

    private Method h(Class cls, String str, Class[] clsArr) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{cls, str, clsArr}, this, c, false, 4711);
        if (c2.f1422a) {
            return (Method) c2.b;
        }
        if (cls == null || j(str)) {
            return null;
        }
        try {
            try {
                cls.getMethods();
                cls.getDeclaredMethods();
                return cls.getDeclaredMethod(str, clsArr);
            } catch (Exception unused) {
                return cls.getMethod(str, clsArr);
            }
        } catch (Exception unused2) {
            if (cls.getSuperclass() == null) {
                return null;
            }
            return h(cls.getSuperclass(), str, clsArr);
        }
    }

    private Class i(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, c, false, 4714);
        if (c2.f1422a) {
            return (Class) c2.b;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private boolean j(Object obj) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{obj}, this, c, false, 4716);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return obj == null || l.R(obj.toString(), com.pushsdk.a.d) || l.R(l.l(obj.toString()), "null");
    }

    private String k() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 4718);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return com.xunmeng.pinduoduo.basekit.util.e.a().b(BotRomOsUtil.KEY_VERSION_OPPO);
    }

    @Override // com.xunmeng.pinduoduo.badge.leolin.a.f, com.xunmeng.pinduoduo.badge.leolin.a
    public void a(Context context, ComponentName componentName, int i) throws ShortcutBadgeException {
        int i2;
        if (com.android.efix.d.c(new Object[]{context, componentName, new Integer(i)}, this, c, false, 4699).f1422a || f() < 6 || i == (i2 = this.e)) {
            return;
        }
        if (i2 > 99 && i > 99) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i);
        if (AbTest.instance().isFlowControl("ab_oppo_badge_async_5110", true)) {
            bundle.putStringArrayList("app_shortcut_custom_id", null);
            bundle.putString("app_shortcut_class_name", l.F(context) + ".ui.activity.MainFrameActivity");
        }
        try {
            com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.badge.leolin.impl.OPPOBadger").call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
            this.e = i;
        } catch (Throwable th) {
            throw new ShortcutBadgeException(1, "Write shortcut number[" + i + "] FAILED!", th);
        }
    }

    private int f() {
        int i;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 4703);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i2 = this.d;
        if (i2 >= 0) {
            return i2;
        }
        try {
            if (Build.VERSION.SDK_INT <= 29) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072FR", "0");
                i = ((Integer) g(i("com.color.os.ColorBuild"), "getColorOSVERSION", null, null)).intValue();
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072FS", "0");
                i = ((Integer) g(i("com.oplus.os.OplusBuild"), "getOplusOSVERSION", null, null)).intValue();
            }
        } catch (Exception unused) {
            i = 0;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gk\u0005\u0007%s", "0", Integer.valueOf(i));
        if (i == 0) {
            try {
                String k = k();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gt\u0005\u0007%s", "0", k);
                if (k.startsWith("V1.4")) {
                    return 3;
                }
                if (k.startsWith("V2.0")) {
                    return 4;
                }
                if (k.startsWith("V2.1")) {
                    return 5;
                }
            } catch (Exception unused2) {
            }
        }
        this.d = i;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gk\u0005\u0007%s", "0", Integer.valueOf(i));
        return this.d;
    }
}
