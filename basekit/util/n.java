package com.xunmeng.pinduoduo.basekit.util;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotRomOsUtil;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8803a = g();
    private static List<Integer> f;

    public static String d(List<String> list) {
        if (f == null) {
            f = a.c(BotRomOsUtil.ROM_MIUI);
        }
        return a.g(f, list, com.pushsdk.a.d, false);
    }

    public static boolean b(Activity activity, boolean z) {
        int i;
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i2 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Window window = activity.getWindow();
            Object[] objArr = new Object[2];
            if (z) {
                i = i2;
            } else {
                i = 0;
            }
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            method.invoke(window, objArr);
            return true;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    public static String c() {
        return RomOsUtil.t();
    }

    public static boolean e(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                return ((Boolean) Class.forName("miui.security.SecurityManager").getMethod("getApplicationAccessControlEnabled", String.class).invoke(context.getSystemService("security"), str)).booleanValue();
            } catch (Throwable th) {
                Logger.w("MiUIUtils", th);
            }
        }
        return false;
    }

    private static boolean g() {
        e a2 = e.a();
        if (TextUtils.isEmpty(a2.b("ro.miui.ui.version.code")) && TextUtils.isEmpty(a2.b(BotRomOsUtil.KEY_VERSION_MIUI)) && TextUtils.isEmpty(a2.b("ro.miui.internal.storage"))) {
            return false;
        }
        return true;
    }
}
