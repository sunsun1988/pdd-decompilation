package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16966a;
    private long d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static c f16967a = new c();
    }

    public LegoView c(Context context, ILegoModuleService.Biz biz, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, biz, str}, this, f16966a, false, 8703);
        if (c.f1422a) {
            return (LegoView) c.b;
        }
        long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
        LegoView legoView = new LegoView(context, biz, str);
        legoView.L((com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a2) + this.d);
        this.d = 0L;
        return legoView;
    }

    private c() {
        long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
        com.xunmeng.pinduoduo.lego.util.a.b();
        this.d = com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a2;
    }

    public static c b() {
        return a.f16967a;
    }
}
