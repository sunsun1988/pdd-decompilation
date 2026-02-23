package com.xunmeng.pinduoduo.app_default_home.c;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7125a;
    private static long p;
    private static Boolean r;
    private static final Map<String, Boolean> q = new HashMap();
    private static boolean s = false;
    private static Boolean t = null;
    private static Boolean u = null;
    private static Boolean v = null;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7125a, true, 3492);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_home_not_show_server_shade_6890", false);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7125a, true, 3493);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_home_not_show_bottom_tip_banner_6970", false);
    }

    public static boolean d(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7125a, true, 3494);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        final String str2 = "ab_home_not_show_6890_" + str;
        Map<String, Boolean> map = q;
        if (!map.containsKey(str)) {
            l.I(map, str, Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a(str2, false)));
            if (com.xunmeng.pinduoduo.app_default_home.util.c.r()) {
                AbTest.registerKeyChangeListener(str2, true, new com.xunmeng.core.ab.api.d(str2, str) { // from class: com.xunmeng.pinduoduo.app_default_home.c.d

                    /* renamed from: a  reason: collision with root package name */
                    private final String f7126a;
                    private final String b;

                    @Override // com.xunmeng.core.ab.api.b
                    public void c() {
                        c.o(this.f7126a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7126a = str2;
                        this.b = str;
                    }
                });
            }
        }
        w(Boolean.TRUE.equals(l.h(map, str)), str2);
        return Boolean.TRUE.equals(l.h(map, str));
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7125a, true, 3495);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_home_not_show_promotion_floating_view_6890", false);
    }

    public static void f() {
        r = null;
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7125a, true, 3496);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = r;
        if (bool == null) {
            bool = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_support_gray_mode_6900", false));
            r = bool;
            if (!s && com.xunmeng.pinduoduo.app_default_home.util.c.r()) {
                s = true;
                AbTest.registerKeyChangeListener("ab_home_support_gray_mode_6900", true, new com.xunmeng.core.ab.api.d("ab_home_support_gray_mode_6900") { // from class: com.xunmeng.pinduoduo.app_default_home.c.e

                    /* renamed from: a  reason: collision with root package name */
                    private final String f7127a;

                    @Override // com.xunmeng.core.ab.api.b
                    public void c() {
                        c.n(this.f7127a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7127a = r1;
                    }
                });
            }
        }
        w(p.g(bool), "ab_home_support_gray_mode_6900");
        return p.g(bool);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7125a, true, 3497);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (t == null) {
            t = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_support_server_top_skin_6990", true));
            if (com.xunmeng.pinduoduo.app_default_home.util.c.r()) {
                AbTest.registerKeyChangeListener("ab_home_support_server_top_skin_6990", true, new com.xunmeng.core.ab.api.d("ab_home_support_server_top_skin_6990", true) { // from class: com.xunmeng.pinduoduo.app_default_home.c.f

                    /* renamed from: a  reason: collision with root package name */
                    private final String f7128a;
                    private final boolean b;

                    @Override // com.xunmeng.core.ab.api.b
                    public void c() {
                        c.m(this.f7128a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7128a = r1;
                        this.b = r2;
                    }
                });
            }
        }
        return p.g(t);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7125a, true, 3498);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (u == null) {
            u = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_not_use_top_tab_6900", false));
            if (com.xunmeng.pinduoduo.app_default_home.util.c.r()) {
                AbTest.registerKeyChangeListener("ab_home_not_use_top_tab_6900", true, new com.xunmeng.core.ab.api.d("ab_home_not_use_top_tab_6900") { // from class: com.xunmeng.pinduoduo.app_default_home.c.g

                    /* renamed from: a  reason: collision with root package name */
                    private final String f7129a;

                    @Override // com.xunmeng.core.ab.api.b
                    public void c() {
                        c.l(this.f7129a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7129a = r1;
                    }
                });
            }
        }
        w(p.g(u), "ab_home_not_use_top_tab_6900");
        return p.g(u);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7125a, true, 3499);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (v == null) {
            v = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_not_use_bottom_tab_6900", false));
            if (com.xunmeng.pinduoduo.app_default_home.util.c.r()) {
                AbTest.registerKeyChangeListener("ab_home_not_use_bottom_tab_6900", true, new com.xunmeng.core.ab.api.d("ab_home_not_use_bottom_tab_6900") { // from class: com.xunmeng.pinduoduo.app_default_home.c.h

                    /* renamed from: a  reason: collision with root package name */
                    private final String f7130a;

                    @Override // com.xunmeng.core.ab.api.b
                    public void c() {
                        c.k(this.f7130a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7130a = r1;
                    }
                });
            }
        }
        w(p.g(v), "ab_home_not_use_bottom_tab_6900");
        return p.g(v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(String str) {
        Boolean valueOf = Boolean.valueOf(AbTest.isTrue(str, false));
        v = valueOf;
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007214\u0005\u0007%s\u0005\u0007%s", "0", str, valueOf);
        a.a().e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(String str) {
        Boolean valueOf = Boolean.valueOf(AbTest.isTrue(str, false));
        u = valueOf;
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007214\u0005\u0007%s\u0005\u0007%s", "0", str, valueOf);
        a.a().e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(String str) {
        if (!AbTest.isTrue(str, false)) {
            r = false;
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007214\u0005\u0007%s\u0005\u0007%s", "0", str, false);
            a.a().e();
            a.a().d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(String str, String str2) {
        boolean isTrue = AbTest.isTrue(str, false);
        l.I(q, str2, Boolean.valueOf(isTrue));
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007214\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(isTrue));
        if (isTrue) {
            a.a().d();
        }
    }

    private static void w(boolean z, String str) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, null, f7125a, true, 3500).f1422a && z && System.currentTimeMillis() - p > 300000) {
            com.xunmeng.pinduoduo.home.base.g.a.a(1000, str, null);
            p = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(String str, boolean z) {
        Boolean valueOf = Boolean.valueOf(AbTest.isTrue(str, z));
        t = valueOf;
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007214\u0005\u0007%s\u0005\u0007%s", "0", str, valueOf);
        if (!p.g(t)) {
            a.a().e();
        }
    }
}
