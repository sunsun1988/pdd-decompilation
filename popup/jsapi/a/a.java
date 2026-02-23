package com.xunmeng.pinduoduo.popup.jsapi.a;

import android.content.Context;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.lego.service.a {
    public static int b = 2051;
    private com.xunmeng.pinduoduo.popup.jsapi.b c;

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List<Object> list, Context context) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (list != null && !list.isEmpty() && (list.get(0) instanceof JSONObject)) {
            jSONObject = (JSONObject) list.get(0);
        }
        this.c.f(jSONObject);
        return null;
    }

    public a(com.xunmeng.pinduoduo.popup.jsapi.b bVar) {
        this.c = bVar;
    }
}
