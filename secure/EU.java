package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EU {
    public static String emptyAction1 = "";
    public static String emptyAction2 = "";
    public static String emptyAction3 = "";
    public static String emptyUri1 = "";
    public static String emptyUri2 = "";
    public static String emptyUri3 = "";

    public static boolean fs() {
        if (!TextUtils.isEmpty(ab.f20514a.g()) && com.xunmeng.pinduoduo.secure.d.a.n()) {
            return false;
        }
        return true;
    }

    public static String gp() {
        return ab.f20514a.g();
    }

    public static boolean ih() {
        return ab.f20514a.h();
    }

    public static int ldc(String str, int i) {
        return ab.f20514a.f(str);
    }

    public static boolean rp(String str, String str2) {
        return ab.f20514a.e(str, str2);
    }

    public static String dp(Context context, String str) {
        return com.xunmeng.pinduoduo.secure.d.a.p(context, str);
    }

    public static String gad() {
        return com.xunmeng.pinduoduo.secure.d.a.c();
    }

    public static boolean gs(String str, boolean z) {
        return AbTest.isTrue(str, AbTest.instance().isFlowControl(str, z));
    }

    public static long gts() {
        return TimeStamp.getRealLocalTimeV2();
    }

    public static String m(String str) {
        try {
            return com.xunmeng.pinduoduo.secure.d.f.b(str);
        } catch (Throwable unused) {
            return com.pushsdk.a.d;
        }
    }

    public static List<String> t() {
        return com.xunmeng.pinduoduo.sensitive_api.c.b.b();
    }

    public static int tr(String str, int i, HashMap<String, String> hashMap) {
        return 0;
    }

    public static String gc(String str, String str2) {
        return str2;
    }
}
