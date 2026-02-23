package com.xunmeng.pinduoduo.aj;

import com.aimi.android.common.build.ServerEnv;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.aj.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0333a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f6177a = new a();
    }

    public String b() {
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            if (NewAppConfig.d()) {
                return "https://api-staging.yangkeduo.com";
            }
            return "https://api.pinduoduo.com";
        }
        return "https://apiv2.hutaojie.com";
    }

    public String c() {
        return d();
    }

    public String d() {
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            if (NewAppConfig.d()) {
                return "https://m-staging.yangkeduo.com";
            }
            if (p.g(com.xunmeng.pinduoduo.bridge.a.s())) {
                return "https://panduoduo.yangkeduo.com";
            }
            if (AbTest.instance().isFlowControl("ab_enable_use_new_web_remote_domian_64600", false)) {
                return "https://m.pinduoduo.net";
            }
            return "https://mobile.yangkeduo.com";
        }
        return "https://m.hutaojie.com";
    }

    public String e() {
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            if (NewAppConfig.d()) {
                return "https://api-staging.yangkeduo.com";
            }
            return "https://apiv3.yangkeduo.com";
        }
        return "https://apiv2.hutaojie.com";
    }

    public String f() {
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            if (NewAppConfig.d()) {
                return "https://api-staging.yangkeduo.com";
            }
            return "https://meta.yangkeduo.com";
        }
        return "https://apiv2.hutaojie.com";
    }

    public String g() {
        if (com.aimi.android.common.build.c.b() != ServerEnv.TEST && !NewAppConfig.c()) {
            return "https://meta.pinduoduo.com";
        }
        return "https://apiv2.hutaojie.com";
    }

    public String h() {
        if (com.aimi.android.common.build.c.c() != ServerEnv.TEST && !NewAppConfig.c()) {
            return "https://th.pinduoduo.com";
        }
        return "https://th-sandbox.hutaojie.com";
    }

    public String i() {
        if (com.aimi.android.common.build.c.c() != ServerEnv.TEST && !NewAppConfig.c()) {
            return "https://tp.pinduoduo.com";
        }
        return "https://th-sandbox.hutaojie.com";
    }

    public String j() {
        if (com.aimi.android.common.build.c.c() != ServerEnv.TEST && !NewAppConfig.c()) {
            return "https://a.tracking.yangkeduo.com";
        }
        return "https://th-sandbox.hutaojie.com";
    }

    public String k() {
        if (com.aimi.android.common.build.c.c() != ServerEnv.TEST && !NewAppConfig.c()) {
            return "https://ta.pinduoduo.com";
        }
        return "https://th-sandbox.hutaojie.com";
    }

    public String l() {
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            return "https://file.pinduoduo.com";
        }
        return "https://file.hutaojie.com";
    }

    private a() {
    }

    public static final a a() {
        return C0333a.f6177a;
    }
}
