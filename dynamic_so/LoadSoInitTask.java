package com.xunmeng.pinduoduo.dynamic_so;

import android.content.Context;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LoadSoInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14339a;

    public static void c() {
        String str;
        if (com.android.efix.d.c(new Object[0], null, f14339a, true, 5970).f1422a) {
            return;
        }
        if (com.aimi.android.common.util.n.j()) {
            str = "component.dynamic_so_black_config_v64";
        } else {
            str = "component.dynamic_so_black_config_v7a";
        }
        com.aimi.android.common.util.k.y(Configuration.getInstance().getConfiguration(str, com.pushsdk.a.d), ad.c());
    }

    private void d() {
        if (com.android.efix.d.c(new Object[0], this, f14339a, false, 5967).f1422a) {
            return;
        }
        b();
        if (ad.c()) {
            AbTest.registerKeyChangeListener("ab_dynamic_so_enable_black_so_6930", false, new com.xunmeng.core.ab.api.d() { // from class: com.xunmeng.pinduoduo.dynamic_so.LoadSoInitTask.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f14340a;

                @Override // com.xunmeng.core.ab.api.b
                public void c() {
                    if (com.android.efix.d.c(new Object[0], this, f14340a, false, 5964).f1422a) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073j1", "0");
                    LoadSoInitTask.this.b();
                }
            });
        }
    }

    private static void e() {
        String str;
        if (com.android.efix.d.c(new Object[0], null, f14339a, true, 5969).f1422a) {
            return;
        }
        if (com.aimi.android.common.util.n.j()) {
            str = "component.dynamic_so_black_config_v64";
        } else {
            str = "component.dynamic_so_black_config_v7a";
        }
        c();
        Configuration.getInstance().registerListener(str, new a());
    }

    private static void f() {
        if (com.android.efix.d.c(new Object[0], null, f14339a, true, 5971).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073j2", "0");
        d.c();
    }

    public void b() {
        if (com.android.efix.d.c(new Object[0], this, f14339a, false, 5968).f1422a) {
            return;
        }
        com.aimi.android.common.util.k.x(com.xunmeng.pinduoduo.e.i.b("ab_dynamic_so_enable_black_so_6930", com.pushsdk.a.d), ad.c());
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f14339a, false, 5966).f1422a) {
            return;
        }
        d();
        e();
        if (com.xunmeng.pinduoduo.aop_defensor.l.S("true", com.xunmeng.pinduoduo.e.i.b("ab_dynamic_so_enable_fix_6910", "true"))) {
            aj.a();
        }
        f();
        com.aimi.android.common.util.so.a.e();
        if (!NewAppConfig.e()) {
            if (com.aimi.android.common.util.n.j()) {
                if (com.aimi.android.common.util.so.d.e()) {
                    ak.g("satisfy");
                    if (com.aimi.android.common.util.so.d.f() > 0) {
                        xmg.mobilebase.d.a.c();
                        return;
                    }
                    return;
                }
                ak.g("short");
                return;
            }
            ak.g("v7a");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements com.xunmeng.core.config.d {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f14341a;

        @Override // com.xunmeng.core.config.d
        public void onConfigChanged(String str, String str2, String str3) {
            if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f14341a, false, 5972).f1422a) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073j0", "0");
            LoadSoInitTask.c();
        }

        private a() {
        }
    }
}
