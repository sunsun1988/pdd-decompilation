package com.xunmeng.pinduoduo.address.lbs;

import android.app.Activity;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.location_api.ILocationService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LocationServiceImpl implements ILocationService {
    private void getArea(com.xunmeng.pinduoduo.location_api.b bVar) {
        JSONObject a2;
        if (bVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Op", "0");
            return;
        }
        Logger.logI("Pdd.LocationServiceImpl", "getArea.payload:" + bVar.a(), "0");
        if (h.K() && ((a2 = bVar.a()) == null || TextUtils.isEmpty(a2.optString(BaseFragment.EXTRA_KEY_SCENE)))) {
            com.xunmeng.pinduoduo.address.lbs.b.c.n("getArea", com.xunmeng.pinduoduo.api_router.a.a.a().o());
            if (com.aimi.android.common.build.a.f883a) {
                throw new RuntimeException("must have scene");
            }
        }
        new f(bVar).b();
    }

    private void getEncodeLocation(com.xunmeng.pinduoduo.location_api.e eVar) {
        if (eVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ph", "0");
            return;
        }
        Logger.logI("Pdd.LocationServiceImpl", "getEncodeLocation.scene:" + eVar.a(), "0");
        new g(eVar).c();
    }

    private void getLocationId(com.xunmeng.pinduoduo.location_api.e eVar) {
        if (eVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Or", "0");
            return;
        }
        Logger.logI("Pdd.LocationServiceImpl", "getLocationId.scene:" + eVar.a(), "0");
        new g(eVar).b();
    }

    private void getPOIList(com.xunmeng.pinduoduo.location_api.h hVar) {
        if (hVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071NK", "0");
            return;
        }
        Logger.logI("Pdd.LocationServiceImpl", "getPOIList.scene:" + hVar.a(), "0");
        new m(hVar).b();
    }

    private void requestReport(com.xunmeng.pinduoduo.location_api.f fVar) {
        if (fVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071NI", "0");
            return;
        }
        Logger.logI("Pdd.LocationServiceImpl", "requestReport.url:" + fVar.b(), "0");
        Logger.logI("Pdd.LocationServiceImpl", "requestReport.payload:" + fVar.C(), "0");
        fVar.D();
        new i(fVar, "LocationServiceImpl#requestReport").d();
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void getArea(com.xunmeng.pinduoduo.location_api.b bVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("getArea", "(Lcom/xunmeng/pinduoduo/location_api/AreaRequestConfig;)V", str);
        if (check()) {
            getArea(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public String getAreaList(JSONObject jSONObject, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("getAreaList", "(Lorg/json/JSONObject;)Ljava/lang/String;", str);
        if (check()) {
            return getAreaList(jSONObject);
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void getAreaList(JSONObject jSONObject, CMTCallback<JSONObject> cMTCallback, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("getAreaList", "(Lorg/json/JSONObject;Lcom/aimi/android/common/cmt/CMTCallback;)V", str);
        if (check()) {
            getAreaList(jSONObject, cMTCallback);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void getEncodeLocation(com.xunmeng.pinduoduo.location_api.e eVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("getEncodeLocation", "(Lcom/xunmeng/pinduoduo/location_api/LIdRequestConfig;)V", str);
        if (check()) {
            getEncodeLocation(eVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void getLocationId(com.xunmeng.pinduoduo.location_api.e eVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("getLocationId", "(Lcom/xunmeng/pinduoduo/location_api/LIdRequestConfig;)V", str);
        if (check()) {
            getLocationId(eVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void getPOIList(com.xunmeng.pinduoduo.location_api.h hVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("getPOIList", "(Lcom/xunmeng/pinduoduo/location_api/PoiRequestConfig;)V", str);
        if (check()) {
            getPOIList(hVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void requestReport(com.xunmeng.pinduoduo.location_api.f fVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("requestReport", "(Lcom/xunmeng/pinduoduo/location_api/LocationConfig;)V", str);
        if (check()) {
            requestReport(fVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public String startNavigation(com.xunmeng.pinduoduo.location_api.k kVar, Activity activity, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("startNavigation", "(Ljava/lang/String;IILandroid/app/Activity;Lcom/xunmeng/pinduoduo/location_api/listener/NavigateListener;)V", str);
        if (check()) {
            return com.xunmeng.pinduoduo.address.lbs.d.f.a(kVar, activity);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public String startNavigation(String str, boolean z, int i, int i2, Activity activity, com.xunmeng.pinduoduo.location_api.a.a aVar, String str2) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("startNavigation", "(Ljava/lang/String;ZIILandroid/app/Activity;Lcom/xunmeng/pinduoduo/location_api/listener/NavigateListener;)V", str2);
        if (check()) {
            return com.xunmeng.pinduoduo.address.lbs.d.f.c(str, z, i, com.xunmeng.pinduoduo.aop_defensor.l.q(activity), i2, activity, aVar);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void startNavigation(String str, int i, int i2, Activity activity, com.xunmeng.pinduoduo.location_api.a.a aVar, String str2) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("startNavigation", "(Ljava/lang/String;IILandroid/app/Activity;Lcom/xunmeng/pinduoduo/location_api/listener/NavigateListener;)V", str2);
        if (check()) {
            com.xunmeng.pinduoduo.address.lbs.d.f.b(str, i, com.xunmeng.pinduoduo.aop_defensor.l.q(activity), i2, activity, aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void stopNavigation(Activity activity, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("stopNavigation", "(Landroid/app/Activity;)V", str);
        if (check()) {
            stopNavigation(activity);
        }
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void trigger() {
        Logger.logI("Pdd.LocationServiceImpl", "trigger LocationCacheStrategyV2.get(): " + com.xunmeng.pinduoduo.address.lbs.c.a.b(), "0");
    }

    @Override // com.xunmeng.pinduoduo.location_api.ILocationService
    public void triggerLocationService(String str, String str2) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.c("triggerLocationService", "(Ljava/lang/String;)V", str2);
        if (check()) {
            triggerLocationService(str);
        }
    }

    private String getAreaList(JSONObject jSONObject) {
        return f.d(jSONObject);
    }

    private void stopNavigation(Activity activity) {
        com.xunmeng.pinduoduo.address.lbs.d.f.e(com.xunmeng.pinduoduo.aop_defensor.l.q(activity));
    }

    private void triggerLocationService(String str) {
        com.xunmeng.pinduoduo.address.lbs.location.i.d().e(str);
    }

    private void getAreaList(JSONObject jSONObject, CMTCallback<JSONObject> cMTCallback) {
        f.c(jSONObject, cMTCallback);
    }

    private boolean check() {
        return true;
    }
}
