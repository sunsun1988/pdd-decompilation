package com.xunmeng.pinduoduo.arch.config;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.arch.config.k;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract /* synthetic */ class l {
    public static Map e(k kVar) {
        return new HashMap();
    }

    public static Map f(k kVar) {
        return new HashMap();
    }

    public static Map g(k kVar) {
        return new HashMap();
    }

    public static k.a h(k kVar) {
        return new k.a(false, false, false);
    }

    public static k.b i(final k kVar) {
        return new k.b() { // from class: com.xunmeng.pinduoduo.arch.config.k.1
            @Override // com.xunmeng.pinduoduo.arch.config.k.b
            public String c() {
                return com.pushsdk.a.d;
            }

            @Override // com.xunmeng.pinduoduo.arch.config.k.b
            public String d() {
                return com.pushsdk.a.d;
            }

            @Override // com.xunmeng.pinduoduo.arch.config.k.b
            public String b(boolean z) {
                return com.pushsdk.a.d;
            }
        };
    }

    public static boolean j(k kVar) {
        return AbTest.isTrue("fix_update_exp_when_login_6820", true);
    }

    public static boolean d(k kVar, String str, com.xunmeng.pinduoduo.arch.config.internal.abexp.b bVar) {
        return false;
    }

    public static void a(k kVar, k.d dVar) {
    }

    public static boolean b(k kVar) {
        return true;
    }

    public static String c(k kVar) {
        return com.pushsdk.a.d;
    }
}
