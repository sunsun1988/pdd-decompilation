package com.xunmeng.pinduoduo.web.d;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> f() {
        return h(a(), b(), c(), d(), e());
    }

    private List<String> h(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1328061867:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "install_token")) {
                    c = 4;
                    break;
                }
                break;
            case -381251499:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "pdd_user_uin")) {
                    c = 2;
                    break;
                }
                break;
            case -12298816:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "pdd_user_id")) {
                    c = 0;
                    break;
                }
                break;
            case 2139413:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "ETag")) {
                    c = 3;
                    break;
                }
                break;
            case 546317317:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDAccessToken")) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            return com.pushsdk.a.d;
                        }
                        return m();
                    }
                    return k();
                }
                return l();
            }
            return j();
        }
        return i();
    }

    private static String i() {
        String g = com.aimi.android.common.auth.b.g();
        if (TextUtils.isEmpty(g)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "pdd_user_id", g);
    }

    private static String j() {
        String f = com.aimi.android.common.auth.b.f();
        if (TextUtils.isEmpty(f)) {
            return com.pushsdk.a.d;
        }
        if (a.f25949a) {
            f = f + "; httponly";
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "PDDAccessToken", f);
    }

    private static String k() {
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        if (TextUtils.isEmpty(e)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "ETag", e);
    }

    private static String l() {
        String N = com.aimi.android.common.auth.b.N();
        if (TextUtils.isEmpty(N)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "pdd_user_uin", N);
    }

    private static String m() {
        String uuid = DeviceUtil.getUUID(NewBaseApplication.getContext());
        if (TextUtils.isEmpty(uuid)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", "install_token", uuid);
    }

    String a() {
        if (com.aimi.android.common.auth.b.K()) {
            return "pdd_user_id";
        }
        return com.pushsdk.a.d;
    }

    String b() {
        if (com.aimi.android.common.auth.b.K()) {
            return "PDDAccessToken";
        }
        return com.pushsdk.a.d;
    }

    String d() {
        if (com.aimi.android.common.auth.b.K()) {
            return "pdd_user_uin";
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c() {
        return "ETag";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e() {
        return "install_token";
    }
}
