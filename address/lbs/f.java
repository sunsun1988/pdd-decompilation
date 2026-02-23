package com.xunmeng.pinduoduo.address.lbs;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.location_api.AreaData;
import com.xunmeng.pinduoduo.location_api.f;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.location_api.b f6128a;

    public void e(HttpError httpError) {
        httpError.setError_code(-1);
        httpError.setError_msg("getArea.response null");
        this.f6128a.b().c(httpError, new AreaData());
    }

    public static void c(JSONObject jSONObject, CMTCallback<JSONObject> cMTCallback) {
        if (jSONObject == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071NU", "0");
            return;
        }
        String jSONObject2 = jSONObject.toString();
        Logger.logI("Pdd.LocationAreaModel", "getAreaList.param:" + jSONObject2, "0");
        HttpCall.Builder header = HttpCall.get().method("post").header(com.xunmeng.pinduoduo.aj.c.b());
        header.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + "/api/ptolemeaus/location/location/batch/decode").params(jSONObject2).callback(cMTCallback).build().execute();
    }

    public static String d(JSONObject jSONObject) {
        if (jSONObject == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Of", "0");
            return com.pushsdk.a.d;
        }
        String jSONObject2 = jSONObject.toString();
        Logger.logI("Pdd.LocationAreaModel", "getAreaList.sync.param:" + jSONObject2, "0");
        HttpCall.Builder header = HttpCall.get().method("post").header(com.xunmeng.pinduoduo.aj.c.b());
        return header.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + "/api/ptolemeaus/location/location/batch/decode").params(jSONObject2).build().call();
    }

    public void b() {
        JSONObject jSONObject = new JSONObject();
        if (this.f6128a.a() != null) {
            try {
                jSONObject.put("payload", this.f6128a.a());
            } catch (JSONException e) {
                Logger.e("Pdd.LocationAreaModel", e);
            }
        }
        new i(f.a.e().n("/api/galen/huygens/location/sdk/decode/reduced").o(jSONObject).g(this.f6128a.k()).h(this.f6128a.i()).j(this.f6128a.h()).i(true).k(this.f6128a.l()).l(this.f6128a.m()).m(this.f6128a.n()).D(this.f6128a.A()).q(new com.xunmeng.pinduoduo.location_api.j<JSONObject>() { // from class: com.xunmeng.pinduoduo.address.lbs.f.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                HttpError httpError = new HttpError();
                if (jSONObject2 != null) {
                    Logger.logE("Pdd.LocationAreaModel", "getArea.onResponseSuccess." + jSONObject2.toString(), "0");
                    httpError.setError_code(jSONObject2.optInt(Consts.ERRPR_CODE));
                    httpError.setError_msg(jSONObject2.optString(Consts.ERROR_MSG));
                    AreaData areaData = (AreaData) JSONFormatUtils.fromJson(jSONObject2.optString("result"), AreaData.class);
                    if (areaData == null) {
                        f.this.e(httpError);
                        return;
                    } else {
                        f.this.f6128a.b().c(httpError, areaData);
                        return;
                    }
                }
                f.this.e(httpError);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void e() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Oj", "0");
                f.this.f6128a.b().f();
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void f(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ok", "0");
                f.this.f6128a.b().g(i);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void g() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Oi", "0");
                f.this.f6128a.b().i();
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void h(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Om", "0");
                f.this.f6128a.b().h(i);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void i() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ol", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Oh", "0");
                super.onFailure(exc);
                f.this.f6128a.b().d(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Og", "0");
                super.onResponseError(i, httpError);
                f.this.f6128a.b().e(i, httpError);
            }
        }).E(), "getArea").e();
    }

    public f(com.xunmeng.pinduoduo.location_api.b bVar) {
        this.f6128a = bVar;
    }
}
