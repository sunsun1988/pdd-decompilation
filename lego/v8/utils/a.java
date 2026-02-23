package com.xunmeng.pinduoduo.lego.v8.utils;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static String a() {
        if (k.g("lego_disable_get_accesstoken_6790", false, com.pushsdk.a.d)) {
            return b() + ";" + e() + ";" + d() + ";" + f();
        }
        return c() + ";" + b() + ";" + e() + ";" + d() + ";" + f();
    }

    private static String b() {
        String g = com.aimi.android.common.auth.b.g();
        if (TextUtils.isEmpty(g)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "pdd_user_id", g);
    }

    private static String c() {
        String f = com.aimi.android.common.auth.b.f();
        if (TextUtils.isEmpty(f)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "PDDAccessToken", f);
    }

    private static String d() {
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        if (TextUtils.isEmpty(e)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "ETag", e);
    }

    private static String e() {
        String N = com.aimi.android.common.auth.b.N();
        if (TextUtils.isEmpty(N)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "pdd_user_uin", N);
    }

    private static String f() {
        String uuid = DeviceUtil.getUUID(NewBaseApplication.getContext());
        if (TextUtils.isEmpty(uuid)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "install_token", uuid);
    }
}
