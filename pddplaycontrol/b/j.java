package com.xunmeng.pinduoduo.pddplaycontrol.b;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f19022a;
    protected k b;

    public int d() {
        k kVar = this.b;
        if (kVar != null) {
            return kVar.p();
        }
        return -1;
    }

    public BitStream e() {
        k kVar = this.b;
        if (kVar == null) {
            return null;
        }
        return kVar.s();
    }

    public com.xunmeng.pdd_av_foundation.playcontrol.data.b f(int i) {
        l d;
        if (this.b == null) {
            return null;
        }
        b.a L = new b.a().K(i).R(this.b.f()).S(this.b.h()).V(this.b.j()).W(this.b.l()).ac(this.b.b()).L(this.b.n());
        if (f19022a && (d = this.b.d()) != null) {
            L.O(d.c());
            L.P(d.e());
            L.N(d.a());
        }
        if (!TextUtils.isEmpty(this.b.a())) {
            L.ae(this.b.a());
        }
        return L.ak();
    }

    static {
        boolean z;
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_moore_play_model_set_business_info_60800", "false"))) {
            z = false;
        } else {
            z = true;
        }
        f19022a = z;
    }

    public j(k kVar) {
        this.b = kVar;
    }

    public k c() {
        return this.b;
    }
}
