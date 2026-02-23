package com.xunmeng.pinduoduo.app_pay.core.b.a.f;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.core.b.a.c;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.app_pay.core.b.a.a<C0411a> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_pay.core.b.a.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0411a extends c {

        /* renamed from: a  reason: collision with root package name */
        public String f7661a;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public JSONObject a() {
        JSONObject k = k();
        try {
            k.put("term", ((C0411a) this.h).f7661a);
        } catch (Exception e) {
            Logger.logW("Pay.FinShellPaymentRequest", "json error: " + l.s(e), "0");
        }
        return k;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public void b(int i, JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        c(i, jSONObject, cVar);
    }

    public a(C0411a c0411a, BaseFragment baseFragment) {
        super(c0411a, baseFragment);
    }
}
