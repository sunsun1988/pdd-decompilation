package com.xunmeng.pinduoduo.goods.w.c;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.goods.w.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements com.xunmeng.pinduoduo.goods.w.d {
    private com.xunmeng.pinduoduo.goods.w.a.a f;

    public b(m mVar, String str, boolean z) {
        this(mVar, str, z, null, null);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public void b(m mVar) {
        JSONObject jSONObject;
        com.xunmeng.pinduoduo.goods.share.a d = n.d(mVar, false);
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
        } catch (JSONException unused) {
        }
        try {
            jSONObject.put("goods_id", mVar.u());
            jSONObject.put("sku_data_key", mVar.q());
            jSONObject.put("browser_price_info", JSONFormatUtils.toJson(d));
        } catch (JSONException unused2) {
            jSONObject2 = jSONObject;
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073EY", "0");
            jSONObject = jSONObject2;
            this.f.g = jSONObject;
        }
        this.f.g = jSONObject;
    }

    public b(m mVar, String str, boolean z, String str2, JSONArray jSONArray) {
        com.xunmeng.pinduoduo.goods.w.a.a g = com.xunmeng.pinduoduo.goods.w.b.b.g(mVar);
        this.f = g;
        g.b = 1;
        this.f.f16229a = true;
        this.f.d = com.xunmeng.pinduoduo.goods.w.b.b.j(1);
        this.f.f = com.xunmeng.pinduoduo.goods.w.b.b.a(mVar, str, z, str2, jSONArray);
    }

    public b(com.xunmeng.pinduoduo.goods.w.a.a aVar) {
        this.f = aVar;
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public boolean d(Context context, m mVar) {
        return e.d(this, context, mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public void a(Fragment fragment) {
        e.a(this, fragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public void c(Fragment fragment) {
        e.c(this, fragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public com.xunmeng.pinduoduo.goods.w.a.a e() {
        return this.f;
    }
}
