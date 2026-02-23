package com.xunmeng.pinduoduo.app_pay.core.b.a.g;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.app_pay.core.b.a.c;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.app_pay.core.b.a.a<C0412a> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_pay.core.b.a.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0412a extends c {

        /* renamed from: a  reason: collision with root package name */
        public String f7662a;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public JSONObject a() {
        JSONObject k = k();
        try {
            k.put("term", ((C0412a) this.h).f7662a);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return k;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.d
    public void b(int i, JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        c(i, jSONObject, cVar);
    }

    public a(C0412a c0412a, BaseFragment baseFragment) {
        super(c0412a, baseFragment);
    }
}
