package com.xunmeng.pinduoduo.glide.config;

import android.content.Context;
import com.bumptech.glide.g;
import com.bumptech.glide.l;
import com.bumptech.glide.manager.c;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.monitor.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d implements l {
    private static d D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static d f15549a = new d();
    }

    private void M() {
        boolean z;
        if (!com.aimi.android.common.build.a.f883a && !com.xunmeng.pinduoduo.glide.e.a.d()) {
            z = false;
        } else {
            z = true;
        }
        this.F = z;
        g.a().j(this);
        j("init");
        u("init");
        m("init");
        n("init");
        o("init");
        p("init");
        e();
        f();
        d();
        t();
        r();
        g.a().ap(com.xunmeng.pinduoduo.glide.e.a.z("ab_enable_load_thumbnail", false));
        N();
    }

    public static d c() {
        if (D == null) {
            D = a.f15549a;
        }
        return D;
    }

    @Override // com.bumptech.glide.l
    public com.bumptech.glide.manager.c b(Context context, c.a aVar) {
        return new e(context, aVar);
    }

    public void d() {
        boolean z;
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.glide.e.a.y("ab_image_use_new_query_rules_6820", "false")) && !this.F) {
            z = false;
        } else {
            z = true;
        }
        GlideUtils.f = z;
    }

    public void e() {
        this.J = com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.glide.e.a.y("ab_image_use_ipv6_first_dns_6820", "true"));
    }

    public void f() {
        this.K = com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.glide.e.a.y("ab_image_fix_startup_anr_6840", "false"));
        g.a().c(com.xunmeng.pinduoduo.glide.e.a.z("ab_image_fix_anr_6910", false));
    }

    public void i(String str) {
        boolean z = false;
        this.E = (com.xunmeng.pinduoduo.glide.config.a.a("ab_image_open_pdic_decode_monitor_5850", false) || this.F) ? true : true;
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isOpen:" + this.E + ", abKey:ab_image_open_pdic_decode_monitor_5850", "0");
    }

    public void j(String str) {
        boolean a2 = com.xunmeng.pinduoduo.glide.config.a.a("ab_image_close_load_steps_5830", false);
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isClose:" + a2 + ", abKey:ab_image_close_load_steps_5830", "0");
        g.a().C(a2);
    }

    public void k(String str) {
        boolean z = false;
        this.G = (com.xunmeng.pinduoduo.glide.config.a.a("ab_image_gif_lib_6100", false) || this.F) ? true : true;
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isUseGifLib:" + this.G + ", abKey:ab_image_gif_lib_6100", "0");
    }

    public void l(String str) {
        boolean z = false;
        this.H = (com.xunmeng.pinduoduo.glide.config.a.a("ab_image_is_use_pnet_6540", false) || this.F) ? true : true;
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isUsePNet:" + this.H + ", abKey:ab_image_is_use_pnet_6540", "0");
    }

    public void m(String str) {
        boolean z = false;
        this.I = (com.xunmeng.pinduoduo.glide.config.a.a("ab_image_is_use_relation_cache_6360", false) || this.F) ? true : true;
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isUseRelationCache:" + this.I + ", abKey:ab_image_is_use_relation_cache_6360", "0");
        g.a().G(this.I);
    }

    public void n(String str) {
        boolean z = false;
        z = (com.xunmeng.pinduoduo.glide.config.a.a("ab_image_is_open_local_watermark_6530", false) || this.F) ? true : true;
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isOpen:" + z + ", abKey:ab_image_is_open_local_watermark_6530", "0");
        g.a().I(z);
    }

    public void o(String str) {
        boolean z = false;
        z = (com.xunmeng.pinduoduo.glide.config.a.a("ab_image_is_fix_oversize_multiple_6550", false) || this.F) ? true : true;
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isFix:" + z + ", abKey:ab_image_is_fix_oversize_multiple_6550", "0");
        g.a().K(z);
    }

    public void p(String str) {
        boolean a2 = com.xunmeng.pinduoduo.glide.config.a.a("ab_image_is_close_bitmap_recycle_6550", false);
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isClose:" + a2 + ", abKey:ab_image_is_close_bitmap_recycle_6550", "0");
        g.a().M(a2);
    }

    public void q() {
        boolean isTrue = AbTest.isTrue("ab_image_dont_cancenl_previous_request", false);
        g.a().ac(isTrue);
        Logger.logI("Image.FlowControl", "dontCancelPreviousRequest:" + isTrue + ", abKey:ab_image_dont_cancenl_previous_request", "0");
    }

    public void r() {
        this.L = com.xunmeng.pinduoduo.glide.e.a.z("ab_image_dont_use_pdic", false);
    }

    public void t() {
        boolean z = false;
        g.a().i((com.xunmeng.pinduoduo.glide.e.a.z("ab_image_dont_stop_request_6900", false) || this.F) ? true : true);
    }

    public void u(String str) {
        boolean a2 = com.xunmeng.pinduoduo.glide.config.a.a("ab_image_close_disk_cache_6180", false);
        Logger.logI("Image.FlowControl", "opportunity:" + str + ", isClose:" + a2 + ", abKey:ab_image_close_disk_cache_6180", "0");
        g.a().E(a2);
    }

    public boolean w() {
        return com.xunmeng.pinduoduo.glide.config.a.a("ab_image_force_downgrade_ipv4_5760", false);
    }

    public boolean x() {
        if (!com.xunmeng.pinduoduo.glide.config.a.a("ab_image_pmm_error_load_failed_6440", false) && !this.F) {
            return false;
        }
        return true;
    }

    public boolean y() {
        if (!com.xunmeng.pinduoduo.glide.config.a.a("ab_image_page_close_clear_memory_6550", false) && !this.F) {
            return false;
        }
        return true;
    }

    public boolean z() {
        boolean a2 = com.xunmeng.pinduoduo.glide.config.a.a("ab_image_close_okhttp_h2_6240", false);
        Logger.logI("Image.FlowControl", "isCloseOkHttpH2:" + a2 + ", abKey:ab_image_close_okhttp_h2_6240", "0");
        return a2;
    }

    private d() {
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = false;
        M();
    }

    private void N() {
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.glide.config.d.1
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                d.this.i("ab changed");
                d.this.j("ab changed");
                d.this.k("ab changed");
                d.this.u("ab changed");
                d.this.l("ab changed");
                d.this.m("ab changed");
                d.this.n("ab changed");
                d.this.o("ab changed");
                d.this.p("ab changed");
            }
        });
    }

    public boolean A() {
        try {
            return Boolean.parseBoolean(AbTest.instance().getExpValue("pinduoduo.Android_image_fast_fallback_6470", "false"));
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean B() {
        return this.G;
    }

    public boolean C() {
        return this.I;
    }

    @Override // com.bumptech.glide.l
    public boolean a() {
        return this.F;
    }

    public boolean g() {
        return this.K;
    }

    public boolean h() {
        return this.J;
    }

    public boolean s() {
        return this.L;
    }

    public boolean v() {
        return this.E;
    }
}
