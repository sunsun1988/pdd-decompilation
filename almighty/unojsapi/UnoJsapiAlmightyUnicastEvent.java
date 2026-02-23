package com.xunmeng.pinduoduo.almighty.unojsapi;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.bean.AlmightyResponse;
import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class UnoJsapiAlmightyUnicastEvent extends c {
    private final Set<AlmightyCallback<AlmightyEvent>> enableUnicastEventListeners = Collections.synchronizedSet(new HashSet());

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements AlmightyCallback<AlmightyEvent> {
        private final com.aimi.android.hybrid.c.a b;

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: a */
        public void callback(AlmightyEvent almightyEvent) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event", almightyEvent.a());
                jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, almightyEvent.b());
                jSONObject.put("listenerId", almightyEvent.c());
                this.b.invoke(0, jSONObject);
            } catch (Exception e) {
                this.b.invoke(60000, null);
                Logger.w("Almighty.UnoJsapiAlmightyUnicastEvent", "JsAlmightyEventListener, onNotify", e);
            }
        }

        public a(com.aimi.android.hybrid.c.a aVar) {
            this.b = aVar;
        }
    }

    private void registerUnicastEventListenerInner(String str, String str2, AlmightyCallback<AlmightyEvent> almightyCallback, JSONObject jSONObject, final ICommonCallBack<JSONObject> iCommonCallBack) {
        com.xunmeng.almighty.ctnmgr.unicast.a.a(str, str2, new WeakReference(almightyCallback), jSONObject, new AlmightyCallback<AlmightyResponse<String>>() { // from class: com.xunmeng.pinduoduo.almighty.unojsapi.UnoJsapiAlmightyUnicastEvent.1
            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            /* renamed from: c */
            public void callback(AlmightyResponse<String> almightyResponse) {
                if (!almightyResponse.isSuccess()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ty\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(almightyResponse.getCode()), almightyResponse.getMsg());
                    iCommonCallBack.invoke(almightyResponse.getCode(), null);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tz\u0005\u0007%s", "0", almightyResponse.getData());
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("listenerId", almightyResponse.getData());
                    iCommonCallBack.invoke(0, jSONObject2);
                } catch (Exception e) {
                    Logger.w("Almighty.UnoJsapiAlmightyUnicastEvent", "registerUnicastEventListenerInner, addUnicastEventListener, create json response failed", e);
                    iCommonCallBack.invoke(60000, null);
                }
            }
        });
    }

    @Override // com.aimi.android.hybrid.f.c, com.aimi.android.hybrid.f.a
    public void onDestroy() {
        this.enableUnicastEventListeners.clear();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00071VL", "0");
    }

    @JsInterface
    public void registerUnicastEventListener(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        String optString = bridgeRequest.optString("event");
        String optString2 = bridgeRequest.optString("pluginId");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071TA\u0005\u0007%s\u0005\u0007%s", "0", optString, optString2);
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("listener");
            if (!(optBridgeCallback instanceof com.aimi.android.hybrid.c.a)) {
                Logger.logW("Almighty.UnoJsapiAlmightyUnicastEvent", "registerUnicastEventListener, listener is not BaseBridgeCallback, actual:" + optBridgeCallback, "0");
                iCommonCallBack.invoke(60003, null);
                return;
            }
            JSONObject optJSONObject = bridgeRequest.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            AlmightyClientService almightyClientService = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);
            if (almightyClientService == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071U8", "0");
                iCommonCallBack.invoke(60000, null);
                return;
            } else if (almightyClientService.getPluginState(optString2).f1814a == 0) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071UM\u0005\u0007%s", "0", optString2);
                iCommonCallBack.invoke(60000, null);
                return;
            } else {
                a aVar = new a((com.aimi.android.hybrid.c.a) optBridgeCallback);
                this.enableUnicastEventListeners.add(aVar);
                Fragment fragment = getFragment();
                if (!(fragment instanceof BaseFragment)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071UN", "0");
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
                String str = (String) l.h(((BaseFragment) fragment).getPageContext(), "page_sn");
                if (TextUtils.isEmpty(str)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Vd", "0");
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
                try {
                    optJSONObject.put("listenerPageSn", str);
                } catch (Exception unused) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Ve", "0");
                    iCommonCallBack.invoke(60000, null);
                }
                registerUnicastEventListenerInner(optString, optString2, aVar, optJSONObject, iCommonCallBack);
                return;
            }
        }
        iCommonCallBack.invoke(60003, null);
    }

    @JsInterface
    public void unregisterUnicastEventListener(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        String optString = bridgeRequest.optString("pluginId");
        String optString2 = bridgeRequest.optString("event");
        String optString3 = bridgeRequest.optString("listenerId");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071VK\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", optString, optString2, optString3);
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
            com.xunmeng.almighty.ctnmgr.unicast.a.b(optString, optString2, optString3);
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60003, null);
    }
}
