package com.xunmeng.pinduoduo.address.lbs;

import android.app.Activity;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.address.lbs.a.b;
import com.xunmeng.pinduoduo.address.lbs.c.b;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.a;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.location_api.ILocationService;
import com.xunmeng.pinduoduo.location_api.f;
import com.xunmeng.pinduoduo.location_api.k;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMLocation extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, com.xunmeng.pinduoduo.web.o.a {
    private BaseFragment mFragment;
    public Page mPage;
    private Map<ICommonCallBack, Boolean> notifyJsLocation = new HashMap();

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getEncodeLocation(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        getLocationInternal(bridgeRequest, iCommonCallBack, false);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getLocationId(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        getLocationInternal(bridgeRequest, iCommonCallBack, true);
    }

    public void sendPositionToJS(ICommonCallBack iCommonCallBack, double d, double d2, double d3) {
        synchronized (iCommonCallBack) {
            if (this.notifyJsLocation.containsKey(iCommonCallBack) && p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(this.notifyJsLocation, iCommonCallBack))) {
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.notifyJsLocation, iCommonCallBack, true);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", d);
                jSONObject.put("longitude", d2);
                jSONObject.put("horizontal_accuracy", d3);
                iCommonCallBack.invoke(0, jSONObject);
            } catch (JSONException e) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071Ox\u0005\u0007%s", "0", Log.getStackTraceString(e));
                iCommonCallBack.invoke(60000, null);
            }
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void startNavigation(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        long d;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
        int optInt = bridgeRequest.optInt("type", 3);
        Page page = this.mPage;
        if (page == null) {
            d = -999;
        } else {
            d = page.d();
        }
        long j = d;
        final boolean z = true;
        int optInt2 = bridgeRequest.optInt("coordinate_type", 1);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pd\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", optString, Integer.valueOf(optInt), Long.valueOf(j));
        final ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("callback");
        FragmentActivity activity = this.mFragment.getActivity();
        if (optBridgeCallback != null && (optInt & 1) != 0 && activity != null) {
            z = (bridgeRequest.optInt("need_report", 0) != 1 || TextUtils.isEmpty(optString)) ? false : false;
            boolean optBoolean = bridgeRequest.optBoolean("ask_fine_location", false);
            com.xunmeng.pinduoduo.location_api.a.a aVar = new com.xunmeng.pinduoduo.location_api.a.a() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.8
                private String h = null;

                @Override // com.xunmeng.pinduoduo.location_api.a.a
                public void c(int i, JSONObject jSONObject) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", i);
                        jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject);
                        jSONObject2.put("is_cache", jSONObject.optInt("is_cache", 0));
                        optBridgeCallback.invoke(0, jSONObject2);
                    } catch (Exception unused) {
                    }
                }

                @Override // com.xunmeng.pinduoduo.location_api.a.a
                public void d(boolean z2) {
                    if (z2) {
                        JSONObject jSONObject = new JSONObject();
                        if (z) {
                            try {
                                jSONObject.put("navigation_id", this.h);
                            } catch (Exception unused) {
                            }
                        }
                        iCommonCallBack.invoke(0, jSONObject);
                        return;
                    }
                    iCommonCallBack.invoke(60010, null);
                }

                @Override // com.xunmeng.pinduoduo.location_api.a.a
                public void e(String str) {
                    this.h = str;
                }
            };
            if (h.W()) {
                com.xunmeng.pinduoduo.address.lbs.d.f.a(k.a.g().o(optBoolean).n(aVar).m(z).l(optInt).k(optInt2).j(j).i(optString).h(), activity);
                return;
            } else if (z) {
                com.xunmeng.pinduoduo.address.lbs.d.f.c(optString, true, optInt, j, optInt2, activity, aVar);
                return;
            } else {
                com.xunmeng.pinduoduo.address.lbs.d.f.b(optString, optInt, j, optInt2, activity, aVar);
                return;
            }
        }
        iCommonCallBack.invoke(60003, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void stopNavigation(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        long d;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
        Page page = this.mPage;
        if (page == null) {
            d = -999;
        } else {
            d = page.d();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pq\u0005\u0007%s\u0005\u0007%s", "0", optString, Long.valueOf(d));
        com.xunmeng.pinduoduo.address.lbs.d.f.e(d);
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void triggerLocationService(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        com.xunmeng.pinduoduo.address.lbs.location.i.d().e(bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE));
        iCommonCallBack.invoke(0, null);
    }

    private void getLocationInternal(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack, boolean z) {
        String str;
        String str2;
        boolean z2;
        String str3 = "getEncodeLocation";
        if (!z) {
            str = "/api/muse/location/encode";
            str2 = "getEncodeLocation";
        } else {
            str = "/api/ptolemeaus/location/report";
            str2 = "getLocationId";
        }
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Logger.logI("Pdd.LocationJSLocation", str2 + ".request:" + bridgeRequest.toString(), "0");
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
        if (z) {
            str3 = "getLocationId";
        }
        e.a(str3, optString);
        if (bridgeRequest.optInt("auto_request_auth", 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int optInt = bridgeRequest.optInt("settings_permission_type");
        int optInt2 = bridgeRequest.optInt("settings_service_type");
        long optLong = bridgeRequest.optLong("location_timeout");
        String optString2 = bridgeRequest.optString("ask_per_title");
        String optString3 = bridgeRequest.optString("per_failed_toast");
        String optString4 = bridgeRequest.optString("per_dialog_confirm_text");
        String optString5 = bridgeRequest.optString("per_dialog_cancel_text");
        final String str4 = str2;
        String optString6 = bridgeRequest.optString("ask_ser_title");
        String optString7 = bridgeRequest.optString("ser_dialog_confirm_text");
        String optString8 = bridgeRequest.optString("ser_dialog_cancel_text");
        double optDouble = bridgeRequest.optDouble("location_accuracy", 0.0d);
        boolean optBoolean = bridgeRequest.optBoolean("ask_fine_location", false);
        JSONObject optJSONObject = bridgeRequest.optJSONObject("extra_info");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BaseFragment.EXTRA_KEY_SCENE, optString);
            jSONObject.put("payload", jSONObject2);
            if (optJSONObject != null && AbTest.instance().isFlowControl("ab_location_extra_info_6130", true)) {
                jSONObject.putOpt("extra_info", optJSONObject);
            }
        } catch (JSONException e) {
            Logger.e("Pdd.LocationJSLocation", e);
        }
        com.xunmeng.pinduoduo.location_api.f E = f.a.e().n(str).o(jSONObject).g(optInt).h(true).j(optInt2).i(true).k(z2).l(optLong).D(optBoolean).x(optString3).w(optString2).y(optString4).z(optString5).A(optString6).B(optString7).C(optString8).m(optDouble).p(false).q(new com.xunmeng.pinduoduo.location_api.j<JSONObject>() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.6
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject3) {
                if (jSONObject3 != null) {
                    Logger.logI("Pdd.LocationJSLocation", str4 + ".onResponseSuccess." + jSONObject3.toString(), "0");
                    JSONObject optJSONObject2 = jSONObject3.optJSONObject("result");
                    if (h.R() && com.xunmeng.pinduoduo.address.lbs.location_net_service.b.f(jSONObject3)) {
                        com.xunmeng.pinduoduo.address.lbs.c.a.b().h();
                    }
                    iCommonCallBack.invoke(0, optJSONObject2);
                    return;
                }
                iCommonCallBack.invoke(0, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void e() {
                Logger.logE("Pdd.LocationJSLocation", str4 + ".onPermissionDeny", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void f(int i) {
                Logger.logE("Pdd.LocationJSLocation", str4 + ".onPermissionForbid", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void g() {
                Logger.logE("Pdd.LocationJSLocation", str4 + ".onLocationEmpty", "0");
                iCommonCallBack.invoke(60050, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void h(int i) {
                Logger.logE("Pdd.LocationJSLocation", str4 + ".onServiceDisable", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void i() {
                Logger.logE("Pdd.LocationJSLocation", str4 + ".onUrlError", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logE("Pdd.LocationJSLocation", str4 + ".onFailure", "0");
                super.onFailure(exc);
                iCommonCallBack.invoke(60009, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int error_code;
                Logger.logE("Pdd.LocationJSLocation", str4 + ".onResponseError", "0");
                super.onResponseError(i, httpError);
                ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                if (httpError == null) {
                    error_code = 0;
                } else {
                    error_code = httpError.getError_code();
                }
                iCommonCallBack2.invoke(error_code, null);
            }
        }).E();
        new i(E, "bridge#getLocationInternal#" + optString).e();
        monitor(str4, bridgeRequest.getData());
    }

    private void goToAppSetting() {
        FragmentActivity activity = this.mFragment.getActivity();
        if (activity != null) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
            this.mFragment.startActivity(intent);
        }
    }

    private void goToLocationServiceSetting() {
        Intent intent = new Intent();
        intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
        this.mFragment.startActivityForResult(intent, 8101);
    }

    private boolean isBlackDevice() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (Build.VERSION.SDK_INT >= 26 || !com.xunmeng.pinduoduo.aop_defensor.l.S("vivo", Build.MANUFACTURER)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$enable$0$AMLocation(JSONObject jSONObject, ICommonCallBack iCommonCallBack, boolean z) {
        if (z) {
            try {
                jSONObject.put("is_enabled", true);
                jSONObject.put("service_enabled", true);
                jSONObject.put("permission_enabled", true);
            } catch (JSONException e) {
                Logger.i("Pdd.LocationJSLocation", e);
            }
            iCommonCallBack.invoke(0, jSONObject);
            return;
        }
        try {
            jSONObject.put("is_enabled", false);
            jSONObject.put("service_enabled", true);
            jSONObject.put("permission_enabled", false);
        } catch (JSONException e2) {
            Logger.i("Pdd.LocationJSLocation", e2);
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    private void newGet(boolean z, final long j, final ICommonCallBack iCommonCallBack, final String str) {
        if (!z) {
            boolean z2 = true;
            if (!h.P() ? d.d(this.mFragment.getContext()) != 0 : d.c(this.mFragment.getContext(), str) != 0) {
                z2 = false;
            }
            if (z2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071N9", "0");
                locate(j, iCommonCallBack, str);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071NA", "0");
                sendPositionToJS(iCommonCallBack, 0.0d, 0.0d, 0.0d);
                com.xunmeng.pinduoduo.address.lbs.b.c.g(4, "newGet.permissionCheck=false, no permission", this.mPage.o());
            }
        }
        FragmentActivity activity = this.mFragment.getActivity();
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071NV", "0");
            sendPositionToJS(iCommonCallBack, 0.0d, 0.0d, 0.0d);
            com.xunmeng.pinduoduo.address.lbs.b.c.g(6, com.pushsdk.a.d, this.mPage.o());
            return;
        }
        new com.xunmeng.pinduoduo.address.lbs.a.b().A(new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.1
            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void e(boolean z3, boolean z4, boolean z5, int i) {
                if (z4) {
                    AMLocation.this.locate(j, iCommonCallBack, str);
                    return;
                }
                AMLocation.this.sendPositionToJS(iCommonCallBack, 0.0d, 0.0d, 0.0d);
                com.xunmeng.pinduoduo.address.lbs.b.c.g(i, com.pushsdk.a.d, AMLocation.this.mPage.o());
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void f() {
                AMLocation.this.sendPositionToJS(iCommonCallBack, 0.0d, 0.0d, 0.0d);
                com.xunmeng.pinduoduo.address.lbs.b.c.g(3, com.pushsdk.a.d, AMLocation.this.mPage.o());
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void g() {
                AMLocation.this.sendPositionToJS(iCommonCallBack, 0.0d, 0.0d, 0.0d);
                com.xunmeng.pinduoduo.address.lbs.b.c.g(4, com.pushsdk.a.d, AMLocation.this.mPage.o());
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void h() {
                AMLocation.this.sendPositionToJS(iCommonCallBack, 0.0d, 0.0d, 0.0d);
                com.xunmeng.pinduoduo.address.lbs.b.c.g(5, com.pushsdk.a.d, AMLocation.this.mPage.o());
            }
        }).o(str).D(activity);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void check(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        boolean optBoolean = bridgeRequest.optBoolean("justLocationService", false);
        boolean b = d.b(this.mFragment.getActivity());
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
        e.a("H5#check", optString);
        boolean k = com.xunmeng.pinduoduo.address.lbs.location.a.k(optString);
        if (optBoolean) {
            z = b;
        } else if (b && k) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("is_enabled", z);
        jSONObject.put("service_enabled", b);
        jSONObject.put("permission_enabled", k);
        if (isBlackDevice()) {
            jSONObject.put("need_reconfirm", true);
        } else {
            jSONObject.put("need_reconfirm", false);
        }
        if (h.W()) {
            jSONObject.put("has_fine_location", e.c(optString, 1));
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void enable(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) throws JSONException {
        BaseFragment baseFragment = this.mFragment;
        if (baseFragment != null && baseFragment.isAdded()) {
            FragmentActivity activity = this.mFragment.getActivity();
            if (activity == null) {
                iCommonCallBack.invoke(60000, null);
                return;
            }
            boolean b = d.b(activity);
            String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
            final JSONObject jSONObject = new JSONObject();
            if (b) {
                if (isBlackDevice()) {
                    goToAppSetting();
                } else if (h.P()) {
                    if (!e.b(optString)) {
                        optString = "common_h5";
                    }
                    com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().scene(optString).permissions("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").refuseMode(j.a.f19061a).callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(jSONObject, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.address.lbs.a
                        private final JSONObject c;
                        private final ICommonCallBack d;

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void a(boolean z) {
                            AMLocation.lambda$enable$0$AMLocation(this.c, this.d, z);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.c = jSONObject;
                            this.d = iCommonCallBack;
                        }

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                            com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                        }
                    }));
                    return;
                } else {
                    PermissionManager.CallBack callBack = new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.7
                        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                        public void onFailedCallBack() {
                            try {
                                jSONObject.put("is_enabled", false);
                                jSONObject.put("service_enabled", true);
                                jSONObject.put("permission_enabled", false);
                            } catch (JSONException e) {
                                Logger.i("Pdd.LocationJSLocation", e);
                            }
                            iCommonCallBack.invoke(0, jSONObject);
                        }

                        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                        public void onSuccessCallBack() {
                            try {
                                jSONObject.put("is_enabled", true);
                                jSONObject.put("service_enabled", true);
                                jSONObject.put("permission_enabled", true);
                            } catch (JSONException e) {
                                Logger.i("Pdd.LocationJSLocation", e);
                            }
                            iCommonCallBack.invoke(0, jSONObject);
                        }
                    };
                    if (AbTest.instance().isFlowControl("ab_am_location_permission_6020", true)) {
                        PmmRequestPermission.requestPermissionsWithScenePmm(callBack, 6, (Activity) bridgeRequest.getContext(), null, "com.xunmeng.pinduoduo.address.lbs.AMLocation", "enable", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
                        return;
                    } else {
                        PmmRequestPermission.requestPermissionsPmm(callBack, 6, true, "com.xunmeng.pinduoduo.address.lbs.AMLocation", "enable", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
                        return;
                    }
                }
            } else {
                goToLocationServiceSetting();
            }
            jSONObject.put("is_enabled", false);
            jSONObject.put("service_enabled", b);
            jSONObject.put("permission_enabled", false);
            iCommonCallBack.invoke(0, jSONObject);
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void get(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        boolean optBoolean = bridgeRequest.optBoolean("permission_check", false);
        long optLong = bridgeRequest.optLong("timeout", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
        e.a("get", optString);
        com.xunmeng.pinduoduo.address.lbs.b.c.g(0, com.pushsdk.a.d, this.mPage.o());
        newGet(optBoolean, optLong, iCommonCallBack, optString);
        com.xunmeng.pinduoduo.address.lbs.b.c.q();
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getArea(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        boolean z;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Logger.logI("Pdd.LocationJSLocation", "getArea.request:" + bridgeRequest.toString(), "0");
        JSONObject optJSONObject = bridgeRequest.optJSONObject("payload");
        if (bridgeRequest.optInt("auto_request_auth", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        int optInt = bridgeRequest.optInt("settings_permission_type");
        int optInt2 = bridgeRequest.optInt("settings_service_type");
        long optLong = bridgeRequest.optLong("location_timeout");
        double optDouble = bridgeRequest.optDouble("location_accuracy", 0.0d);
        boolean optBoolean = bridgeRequest.optBoolean("ask_fine_location", false);
        JSONObject jSONObject = new JSONObject();
        if (optJSONObject != null) {
            try {
                jSONObject.put("payload", optJSONObject);
            } catch (JSONException e) {
                Logger.e("Pdd.LocationJSLocation", e);
            }
        }
        if (h.K() && (optJSONObject == null || TextUtils.isEmpty(optJSONObject.optString(BaseFragment.EXTRA_KEY_SCENE)))) {
            com.xunmeng.pinduoduo.address.lbs.b.c.n("getArea", com.xunmeng.pinduoduo.api_router.a.a.a().o());
            if (com.aimi.android.common.build.a.f883a) {
                throw new RuntimeException("must have scene");
            }
        }
        new i(f.a.e().n("/api/galen/huygens/location/sdk/decode/reduced").o(jSONObject).g(optInt).h(true).j(optInt2).i(true).k(z).l(optLong).m(optDouble).p(false).D(optBoolean).q(new com.xunmeng.pinduoduo.location_api.j<JSONObject>() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (jSONObject2 != null) {
                    Logger.logE("Pdd.LocationJSLocation", "getArea.onResponseSuccess." + jSONObject2.toString(), "0");
                    iCommonCallBack.invoke(0, jSONObject2.optJSONObject("result"));
                    return;
                }
                iCommonCallBack.invoke(0, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void e() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071NQ", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void f(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071NR", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void g() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071ND", "0");
                iCommonCallBack.invoke(60050, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void h(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071NT", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void i() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071NS", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071NC", "0");
                super.onFailure(exc);
                iCommonCallBack.invoke(60009, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int error_code;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071N8", "0");
                super.onResponseError(i, httpError);
                ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                if (httpError == null) {
                    error_code = 0;
                } else {
                    error_code = httpError.getError_code();
                }
                iCommonCallBack2.invoke(error_code, null);
            }
        }).E(), "bridge#getArea").e();
        monitor("getArea", bridgeRequest.getData());
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getPOI(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        boolean z;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Logger.logI("Pdd.LocationJSLocation", "getPOI.request:" + bridgeRequest.toString(), "0");
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
        JSONObject optJSONObject = bridgeRequest.optJSONObject("extra_info");
        if (bridgeRequest.optInt("auto_request_auth", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        int optInt = bridgeRequest.optInt("settings_permission_type");
        int optInt2 = bridgeRequest.optInt("settings_service_type");
        long optLong = bridgeRequest.optLong("location_timeout");
        double optDouble = bridgeRequest.optDouble("location_accuracy", 0.0d);
        int optInt3 = bridgeRequest.optInt("prefetch_only", 0);
        boolean optBoolean = bridgeRequest.optBoolean("ask_fine_location", false);
        JSONObject jSONObject = new JSONObject();
        if (optJSONObject != null) {
            try {
                jSONObject.put("extra_info", optJSONObject);
            } catch (JSONException e) {
                Logger.e("Pdd.LocationJSLocation", e);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(BaseFragment.EXTRA_KEY_SCENE, optString);
        jSONObject.put("payload", jSONObject2);
        com.xunmeng.pinduoduo.location_api.f E = f.a.e().n("/api/ptolemeaus/poi/nearby/poi_list").o(jSONObject).g(optInt).h(true).j(optInt2).i(true).k(z).l(optLong).m(optDouble).p(false).D(optBoolean).f(optInt3).q(new com.xunmeng.pinduoduo.location_api.j<JSONObject>() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject3) {
                if (jSONObject3 != null) {
                    Logger.logE("Pdd.LocationJSLocation", "getPoiList.onResponseSuccess." + jSONObject3.toString(), "0");
                    JSONObject optJSONObject2 = jSONObject3.optJSONObject("result");
                    if (optJSONObject2 == null) {
                        iCommonCallBack.invoke(0, null);
                        return;
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put("poi_list", optJSONObject2.optJSONArray(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
                    } catch (JSONException e2) {
                        Logger.e("Pdd.LocationJSLocation", e2);
                    }
                    iCommonCallBack.invoke(0, jSONObject4);
                    return;
                }
                iCommonCallBack.invoke(0, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void e() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nv", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void f(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nw", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void g() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ne", "0");
                iCommonCallBack.invoke(60050, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void h(int i) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ny", "0");
                iCommonCallBack.invoke(60010, null);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void i() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nx", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nd", "0");
                super.onFailure(exc);
                iCommonCallBack.invoke(60009, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int error_code;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nc", "0");
                super.onResponseError(i, httpError);
                ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                if (httpError == null) {
                    error_code = 0;
                } else {
                    error_code = httpError.getError_code();
                }
                iCommonCallBack2.invoke(error_code, null);
            }
        }).E();
        new i(E, "bridge#getPOI#" + optString).e();
        monitor("getPOI", bridgeRequest.getData());
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        long d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pr", "0");
        Page page = this.mPage;
        if (page == null) {
            d = -999;
        } else {
            d = page.d();
        }
        com.xunmeng.pinduoduo.address.lbs.d.f.e(d);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void uploadLocation(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        final boolean z;
        boolean z2;
        boolean z3;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Logger.logI("Pdd.LocationJSLocation", "uploadLocation.request:" + bridgeRequest.toString(), "0");
        boolean z4 = true;
        if (bridgeRequest.optInt("location_required") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (bridgeRequest.optInt("auto_request_auth", 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int optInt = bridgeRequest.optInt("settings_permission_type");
        int optInt2 = bridgeRequest.optInt("settings_service_type");
        long optLong = bridgeRequest.optLong("location_timeout");
        double optDouble = bridgeRequest.optDouble("location_accuracy", 0.0d);
        if (bridgeRequest.optInt("force_refresh", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (bridgeRequest.optInt("fallback_forbid_cache", 0) != 1) {
            z4 = false;
        }
        long optLong2 = bridgeRequest.optLong("cache_time_limit", 0L);
        long optLong3 = bridgeRequest.optLong("net_location_delay", -1L);
        int optInt3 = bridgeRequest.optInt("prefetch_only", 0);
        long optLong4 = bridgeRequest.optLong("api_timeout", -1L);
        ((ILocationService) Router.build("ILocationService").getModuleService(ILocationService.class)).requestReport(f.a.e().n(bridgeRequest.optString("uri")).h(z).k(z2).g(optInt).j(optInt2).i(z).l(optLong).m(optDouble).p(false).r(z3).s(optLong2).t(z4).u(optLong3).v(optLong4).f(optInt3).o(bridgeRequest.optJSONObject("body")).D(bridgeRequest.optBoolean("ask_fine_location", false)).q(new com.xunmeng.pinduoduo.location_api.j<JSONObject>() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                iCommonCallBack.invoke(0, jSONObject);
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void e() {
                if (z) {
                    iCommonCallBack.invoke(60010, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void f(int i) {
                if (z) {
                    iCommonCallBack.invoke(60010, null);
                } else {
                    iCommonCallBack.invoke(60000, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void g() {
                if (z) {
                    iCommonCallBack.invoke(60050, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void h(int i) {
                if (z) {
                    iCommonCallBack.invoke(60010, null);
                } else {
                    iCommonCallBack.invoke(60000, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.location_api.j
            public void i() {
                iCommonCallBack.invoke(60003, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                iCommonCallBack.invoke(60009, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int error_code;
                super.onResponseError(i, httpError);
                ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                if (httpError == null) {
                    error_code = 60000;
                } else {
                    error_code = httpError.getError_code();
                }
                iCommonCallBack2.invoke(error_code, null);
            }
        }).E(), "com.xunmeng.pinduoduo.address.lbs.AMLocation");
        monitor("uploadLocation", bridgeRequest.getData());
    }

    public AMLocation(Page page) {
        this.mPage = page;
        this.mFragment = (BaseFragment) page.l();
    }

    private void monitor(String str, JSONObject jSONObject) {
        String jSONObject2;
        if (h.i()) {
            Logger.logE("Pdd.LocationJSLocation", "monitor js api:" + str, "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "call_api", str);
            if (jSONObject == null) {
                jSONObject2 = com.pushsdk.a.d;
            } else {
                jSONObject2 = jSONObject.toString();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "request_data", jSONObject2);
            a.C0599a g = com.xunmeng.pinduoduo.common.track.a.a().e(30119).b(true).d(3).f("h5 call JsLocation").g(hashMap);
            if (g != null) {
                g.l();
            }
        }
    }

    public void locate(long j, final ICommonCallBack iCommonCallBack, String str) {
        long b = h.b();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Oe\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(b));
        final long c = p.c(TimeStamp.getRealLocalTime());
        com.xunmeng.pinduoduo.location_api.f E = f.a.e().l(j).m(b).p(false).E();
        String o = this.mPage.o();
        new com.xunmeng.pinduoduo.address.lbs.c.b(E, o, new com.xunmeng.pinduoduo.address.lbs.location.e("bridge#locate#" + this.mPage.o(), str), new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.AMLocation.2
            @Override // com.xunmeng.pinduoduo.address.lbs.c.b.a
            public void d(Location location, boolean z, boolean z2, int i) {
                com.xunmeng.pinduoduo.address.lbs.b.c.l(100, p.c(TimeStamp.getRealLocalTime()) - c, location, AMLocation.this.mPage.o());
                if (location != null) {
                    AMLocation.this.sendPositionToJS(iCommonCallBack, location.getLatitude(), location.getLongitude(), location.getAccuracy());
                } else {
                    AMLocation.this.sendPositionToJS(iCommonCallBack, 0.0d, 0.0d, 0.0d);
                }
            }
        }).f();
    }

    @Override // com.xunmeng.pinduoduo.web.o.a
    public void onResult(int i, int i2, Intent intent) {
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getAssistedArea(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        uploadLocation(bridgeRequest, iCommonCallBack);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
