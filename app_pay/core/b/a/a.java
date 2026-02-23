package com.xunmeng.pinduoduo.app_pay.core.b.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.b.a.c;
import com.xunmeng.pinduoduo.app_pay.core.b.d;
import com.xunmeng.pinduoduo.app_pay.core.b.e;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<P extends c> implements d, e {
    protected P h;
    protected WeakReference<BaseFragment> i;

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean m(JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        boolean z;
        boolean z2;
        if (cVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072cS", "0");
            return false;
        }
        if (jSONObject.optInt("is_pap_pay", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (jSONObject.optInt("double_confirm") == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            cVar.c(jSONObject);
        } else if (!z) {
            return false;
        } else {
            cVar.a(jSONObject);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int i, JSONObject jSONObject, com.xunmeng.pinduoduo.app_pay.core.b.c cVar) {
        if (cVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072cg", "0");
        } else if (jSONObject != null) {
            cVar.b(n(this.h.f, jSONObject));
        } else {
            cVar.d(0, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e
    public void f(JSONObject jSONObject, e.a aVar) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072b6", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e
    public e.b g(JSONObject jSONObject) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072b6", "0");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject k() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_pay.core.b.a.a.k():org.json.JSONObject");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(JSONObject jSONObject, String str, String str2) {
        JSONObject optJSONObject = jSONObject.optJSONObject("attribute_fields");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        try {
            optJSONObject.put(str, str2);
            jSONObject.put("attribute_fields", optJSONObject);
        } catch (JSONException e) {
            Logger.e("PaymentRequestApi", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JSONObject n(int i, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", i);
            jSONObject2.put("params", jSONObject);
        } catch (JSONException e) {
            Logger.e("PaymentRequestApi", e);
        }
        return jSONObject2;
    }

    public a(P p, BaseFragment baseFragment) {
        this.h = p;
        this.i = new WeakReference<>(baseFragment);
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e
    public boolean d() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.e
    public boolean e() {
        return false;
    }

    public boolean j() {
        return true;
    }
}
