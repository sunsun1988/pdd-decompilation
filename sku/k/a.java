package com.xunmeng.pinduoduo.sku.k;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.sku.a.b;
import com.xunmeng.pinduoduo.sku.entity.SkuResponse;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku.n.s;
import com.xunmeng.router.Router;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public SkuResponse f20931a;
    public int b;
    public HttpError c;
    public Exception d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku.k.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0858a {
        void a();
    }

    public void e(Object obj, String str, long j, final InterfaceC0858a interfaceC0858a) {
        String jSONObject;
        this.f20931a = null;
        if (b.k()) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String k = s.k("NORMAL_SKU_TOP_LEGO_TEMPLATE_ENTITY", 1);
                if (com.xunmeng.pinduoduo.sku.a.a.u() && !TextUtils.isEmpty(k) && ((ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class)).isM1Template(k)) {
                    k = com.pushsdk.a.d;
                }
                if (!TextUtils.isEmpty(k)) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(k);
                    jSONObject2.put("cached_templates", jSONArray);
                }
                jSONObject = jSONObject2.toString();
            } catch (Exception e) {
                Logger.e("SkuRequestService", e);
            }
            HttpCall.get().requestTimeout(j).tag(obj).url(com.xunmeng.pinduoduo.sku.i.a.b()).method("post").params(jSONObject).header(c.b()).callback(new CMTCallback<SkuResponse>() { // from class: com.xunmeng.pinduoduo.sku.k.a.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, SkuResponse skuResponse) {
                    r.b("SkuRequestService", "sku数据请求成功");
                    a.this.f20931a = skuResponse;
                    a.this.b = i;
                    InterfaceC0858a interfaceC0858a2 = interfaceC0858a;
                    if (interfaceC0858a2 != null) {
                        interfaceC0858a2.a();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    String str2;
                    StringBuilder sb = new StringBuilder();
                    sb.append("sku数据请求失败,Exception:");
                    if (exc != null) {
                        str2 = exc.toString();
                    } else {
                        str2 = com.pushsdk.a.d;
                    }
                    sb.append(str2);
                    r.c("SkuRequestService", sb.toString());
                    super.onFailure(exc);
                    a.this.d = exc;
                    InterfaceC0858a interfaceC0858a2 = interfaceC0858a;
                    if (interfaceC0858a2 != null) {
                        interfaceC0858a2.a();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    String httpError2;
                    StringBuilder sb = new StringBuilder();
                    sb.append("sku数据请求失败,httpError:");
                    if (httpError == null) {
                        httpError2 = com.pushsdk.a.d;
                    } else {
                        httpError2 = httpError.toString();
                    }
                    sb.append(httpError2);
                    r.c("SkuRequestService", sb.toString());
                    super.onResponseError(i, httpError);
                    a.this.b = i;
                    a.this.c = httpError;
                    InterfaceC0858a interfaceC0858a2 = interfaceC0858a;
                    if (interfaceC0858a2 != null) {
                        interfaceC0858a2.a();
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public SkuResponse parseResponseString(String str2) throws Throwable {
                    try {
                        SkuResponse skuResponse = (SkuResponse) super.parseResponseString(str2);
                        if (skuResponse != null) {
                            skuResponse.onParse();
                        }
                        return skuResponse;
                    } catch (Throwable th) {
                        PLog.w("GoodsRequestModel", th);
                        throw th;
                    }
                }
            }).build().execute();
            r.b("SkuRequestService", "请求sku数据(url:" + com.xunmeng.pinduoduo.sku.i.a.b() + ", params:" + str + ")");
        }
        jSONObject = str;
        HttpCall.get().requestTimeout(j).tag(obj).url(com.xunmeng.pinduoduo.sku.i.a.b()).method("post").params(jSONObject).header(c.b()).callback(new CMTCallback<SkuResponse>() { // from class: com.xunmeng.pinduoduo.sku.k.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, SkuResponse skuResponse) {
                r.b("SkuRequestService", "sku数据请求成功");
                a.this.f20931a = skuResponse;
                a.this.b = i;
                InterfaceC0858a interfaceC0858a2 = interfaceC0858a;
                if (interfaceC0858a2 != null) {
                    interfaceC0858a2.a();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str2;
                StringBuilder sb = new StringBuilder();
                sb.append("sku数据请求失败,Exception:");
                if (exc != null) {
                    str2 = exc.toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                sb.append(str2);
                r.c("SkuRequestService", sb.toString());
                super.onFailure(exc);
                a.this.d = exc;
                InterfaceC0858a interfaceC0858a2 = interfaceC0858a;
                if (interfaceC0858a2 != null) {
                    interfaceC0858a2.a();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String httpError2;
                StringBuilder sb = new StringBuilder();
                sb.append("sku数据请求失败,httpError:");
                if (httpError == null) {
                    httpError2 = com.pushsdk.a.d;
                } else {
                    httpError2 = httpError.toString();
                }
                sb.append(httpError2);
                r.c("SkuRequestService", sb.toString());
                super.onResponseError(i, httpError);
                a.this.b = i;
                a.this.c = httpError;
                InterfaceC0858a interfaceC0858a2 = interfaceC0858a;
                if (interfaceC0858a2 != null) {
                    interfaceC0858a2.a();
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public SkuResponse parseResponseString(String str2) throws Throwable {
                try {
                    SkuResponse skuResponse = (SkuResponse) super.parseResponseString(str2);
                    if (skuResponse != null) {
                        skuResponse.onParse();
                    }
                    return skuResponse;
                } catch (Throwable th) {
                    PLog.w("GoodsRequestModel", th);
                    throw th;
                }
            }
        }).build().execute();
        r.b("SkuRequestService", "请求sku数据(url:" + com.xunmeng.pinduoduo.sku.i.a.b() + ", params:" + str + ")");
    }
}
