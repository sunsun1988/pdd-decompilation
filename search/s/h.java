package com.xunmeng.pinduoduo.search.s;

import android.content.Context;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static void a(String str, String str2, BaseCallback baseCallback) {
        HashMap hashMap = new HashMap(2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "query", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goodsId", str2);
        HttpCall.get().method("GET").url(com.xunmeng.pinduoduo.aj.b.i("/api/search/hotquery/orderquery", hashMap)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(baseCallback).build().execute();
    }

    public static void b(Context context, String str, final com.xunmeng.pinduoduo.search.p.a aVar) {
        Object obj;
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        HttpCall.get().method("POST").tag(obj).url(com.xunmeng.pinduoduo.aj.b.i("/api/search/dynamic/filter", null)).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.search.entity.e>() { // from class: com.xunmeng.pinduoduo.search.s.h.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public com.xunmeng.pinduoduo.search.entity.e parseResponseString(String str2) throws Throwable {
                try {
                    JSONObject optJSONObject = new JSONObject(str2).optJSONObject("dynamic_filter_bars");
                    if (optJSONObject != null) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray("outside_filter");
                        com.xunmeng.pinduoduo.search.p.a aVar2 = com.xunmeng.pinduoduo.search.p.a.this;
                        if (aVar2 != null && optJSONArray != null) {
                            aVar2.c(optJSONArray);
                        }
                    }
                } catch (Throwable unused) {
                }
                return (com.xunmeng.pinduoduo.search.entity.e) super.parseResponseString(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.search.entity.e eVar) {
                if (com.xunmeng.pinduoduo.search.p.a.this != null && eVar != null) {
                    com.xunmeng.pinduoduo.search.p.a.this.d(eVar.a());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
            }
        }).build().execute();
    }
}
