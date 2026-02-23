package com.xunmeng.pinduoduo.address.lbs;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.location_api.PoiData;
import com.xunmeng.pinduoduo.location_api.f;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.location_api.h f6165a;

    public void c(HttpError httpError) {
        httpError.setError_code(-1);
        httpError.setError_msg("getPoiList.response null");
        this.f6165a.C().a(httpError, new ArrayList());
    }

    public void b() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f6165a.b() != null) {
                jSONObject.put("extra_info", this.f6165a.b());
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BaseFragment.EXTRA_KEY_SCENE, this.f6165a.a());
            jSONObject.put("payload", jSONObject2);
        } catch (JSONException e) {
            Logger.e("Pdd.LocationPoiModel", e);
        }
        com.xunmeng.pinduoduo.location_api.f E = f.a.e().n("/api/ptolemeaus/poi/nearby/poi_list").o(jSONObject).g(this.f6165a.k()).h(this.f6165a.i()).j(this.f6165a.h()).i(true).k(this.f6165a.l()).l(this.f6165a.m()).m(this.f6165a.n()).D(this.f6165a.A()).q(new com.xunmeng.pinduoduo.location_api.j<JSONObject>() { // from class: com.xunmeng.pinduoduo.address.lbs.m.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject3) {
                HttpError httpError = new HttpError();
                if (jSONObject3 != null) {
                    Logger.logI("Pdd.LocationPoiModel", "getPoiList.onResponseSuccess." + jSONObject3.toString(), "0");
                    JSONObject optJSONObject = jSONObject3.optJSONObject("result");
                    if (optJSONObject == null) {
                        m.this.c(httpError);
                        return;
                    }
                    httpError.setError_code(jSONObject3.optInt(Consts.ERRPR_CODE));
                    httpError.setError_msg(jSONObject3.optString(Consts.ERROR_MSG));
                    m.this.f6165a.C().a(httpError, JSONFormatUtils.fromJson2List(optJSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), PoiData.class));
                    return;
                }
                m.this.c(httpError);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void e() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071OJ", "0");
                m.this.f6165a.C().d();
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void f(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071P3", "0");
                m.this.f6165a.C().e(i);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void g() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071OI", "0");
                m.this.f6165a.C().g();
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void h(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Pv", "0");
                m.this.f6165a.C().f(i);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void i() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071P4", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Oa", "0");
                super.onFailure(exc);
                m.this.f6165a.C().b(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071O9", "0");
                super.onResponseError(i, httpError);
                m.this.f6165a.C().c(i, httpError);
            }
        }).E();
        new i(E, "PoiModel#" + this.f6165a.a()).e();
    }

    public m(com.xunmeng.pinduoduo.location_api.h hVar) {
        this.f6165a = hVar;
    }
}
