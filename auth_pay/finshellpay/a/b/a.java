package com.xunmeng.pinduoduo.auth_pay.finshellpay.a.b;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotRomOsUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static final C0478a d = new C0478a();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.auth_pay.finshellpay.a.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0478a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f8642a;
        public String b;
    }

    public static boolean a() {
        return l.S(BotRomOsUtil.ROM_OPPO, Build.BRAND);
    }

    public static boolean b() {
        if (l.S("OnePlus", Build.BRAND)) {
            return true;
        }
        try {
            if (Build.VERSION.SDK_INT < 24) {
                return false;
            }
            return NewBaseApplication.getContext().getPackageManager().hasSystemFeature("com.oneplus.mobilephone");
        } catch (Exception e) {
            Logger.e("Pay.BrandUtil", e);
            return false;
        }
    }

    public static boolean c() {
        String e;
        if (l.S("realme", Build.BRAND)) {
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fp", "0");
        C0478a c0478a = d;
        if (c0478a.f8642a) {
            e = c0478a.b;
        } else {
            e = e();
        }
        return l.S("realme", e);
    }

    private static String e() {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
            Object[] objArr = {"ro.product.brand.sub", com.pushsdk.a.d};
            C0478a c0478a = d;
            c0478a.f8642a = true;
            c0478a.b = (String) declaredMethod.invoke(null, objArr);
        } catch (Exception e) {
            Logger.e("Pay.BrandUtil", e);
            C0478a c0478a2 = d;
            c0478a2.f8642a = false;
            c0478a2.b = com.pushsdk.a.d;
        }
        return d.b;
    }
}
