package com.xunmeng.pinduoduo.popup.jsapi;

import android.app.Activity;
import android.graphics.Bitmap;
import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.gson.Gson;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent;
import com.xunmeng.pinduoduo.popup.PopupData;
import com.xunmeng.pinduoduo.popup.base.c;
import com.xunmeng.pinduoduo.popup.e.a;
import com.xunmeng.pinduoduo.popup.i;
import com.xunmeng.pinduoduo.popup.interfaces.IPopupManager;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.popup.network.PopupResponse;
import com.xunmeng.pinduoduo.popup.network.WhereCondition;
import com.xunmeng.pinduoduo.popup.s.e;
import com.xunmeng.pinduoduo.util.ac;
import com.xunmeng.router.Router;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDPopupManager extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnPageStartedEvent, com.xunmeng.pinduoduo.web.modules.listener.a {
    private BaseFragment fragment;
    private IPopupManager popupManager;

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showHighLayer(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074wp\u0005\u0007%s", "0", bridgeRequest.getData());
        FragmentActivity activity = this.fragment.getActivity();
        if (activity == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject optJSONObject = bridgeRequest.optJSONObject("model");
        if (optJSONObject == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String optString = optJSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d);
        String optString2 = optJSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, com.pushsdk.a.d);
        String optString3 = optJSONObject.optString("stat_data", com.pushsdk.a.d);
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setUrl(optString);
        highLayerData.setData(optString2);
        highLayerData.setStatData(optString3);
        if (j.C(activity, highLayerData) == null) {
            iCommonCallBack.invoke(60000, null);
        } else {
            iCommonCallBack.invoke(0, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showWebLayer(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074vV\u0005\u0007%s", "0", bridgeRequest.getData());
        JSONObject optJSONObject = bridgeRequest.optJSONObject("model");
        ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("complete");
        PopupData popupData = (PopupData) JSONFormatUtils.fromJson(optJSONObject, PopupData.class);
        if (popupData == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        i.a().f(this.fragment, popupData, optBridgeCallback);
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showWebLayerAndForward(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074wn\u0005\u0007%s", "0", bridgeRequest.getData());
        PopupData popupData = (PopupData) JSONFormatUtils.fromJson(bridgeRequest.optJSONObject("model"), PopupData.class);
        if (popupData == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        i.a().f(this.fragment, popupData, null);
        iCommonCallBack.invoke(0, null);
    }

    private IPopupManager checkPopupManager() {
        if (this.fragment == null) {
            return null;
        }
        if (this.popupManager == null) {
            IPopupManager iPopupManager = (IPopupManager) Router.build("PopupManager").getModuleService(IPopupManager.class);
            this.popupManager = iPopupManager;
            iPopupManager.init(this.fragment);
        }
        return this.popupManager;
    }

    private Map<String, Object> parseBusinessContext(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject == null) {
            return hashMap;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                hashMap.put(next, jSONObject.opt(next));
            } catch (Exception e) {
                Logger.e("Popup.PDDPopupManager", "error parse business context: %s", e);
            }
        }
        return hashMap;
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void checkPopupAndShow(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074vT", "0");
        if (checkPopupManager() == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        boolean checkPopupAndShow = this.popupManager.checkPopupAndShow(bridgeRequest.optInt("occasion"));
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.c("result", checkPopupAndShow ? 1 : 0);
        iCommonCallBack.invoke(0, aVar.f());
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void clearAllPopupData(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074vh", "0");
        if (checkPopupManager() == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.popupManager.clearAllPopup();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getGlobalPopupLayerInfo(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074u8", "0");
        List<c> showingFloatTemplates = com.xunmeng.pinduoduo.popup.c.a.h().getShowingFloatTemplates();
        if (ac.a(showingFloatTemplates)) {
            iCommonCallBack.invoke(0, null);
            return;
        }
        Collections.sort(showingFloatTemplates, new com.xunmeng.pinduoduo.popup.template.base.j());
        c cVar = (c) l.y(showingFloatTemplates, 0);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("popupInfo", new Gson().toJson(cVar.getPopupEntity()));
        } catch (JSONException unused) {
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    @Deprecated
    public void hasDetainPopup(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        int i;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074vk", "0");
        if (checkPopupManager() == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.popupManager.hasValidPopup(2)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("result", i);
            iCommonCallBack.invoke(0, jSONObject);
        } catch (JSONException e) {
            PLog.logE("PDDPopupManager", e.getMessage(), "0");
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void hasValidPopup(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074vi", "0");
        if (checkPopupManager() == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        boolean hasValidPopup = this.popupManager.hasValidPopup(bridgeRequest.optInt("occasion", 0));
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.c("result", hasValidPopup ? 1 : 0);
        iCommonCallBack.invoke(0, aVar.f());
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void hideGlobalPopupLayer(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074ua", "0");
        List<c> showingFloatTemplates = com.xunmeng.pinduoduo.popup.c.a.h().getShowingFloatTemplates();
        if (!ac.a(showingFloatTemplates)) {
            Collections.sort(showingFloatTemplates, new com.xunmeng.pinduoduo.popup.template.base.j());
            c cVar = (c) l.y(showingFloatTemplates, 0);
            if (cVar instanceof com.xunmeng.pinduoduo.popup.appfloat.b.a) {
                com.xunmeng.pinduoduo.popup.appfloat.b.a aVar = (com.xunmeng.pinduoduo.popup.appfloat.b.a) cVar;
                aVar.e((Activity) bridgeRequest.getContext());
                aVar.b(false, (Activity) bridgeRequest.getContext());
            }
        }
        iCommonCallBack.invoke(0, null);
    }

    @Override // com.xunmeng.pinduoduo.web.modules.listener.a
    public boolean onBackPressed() {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            return iPopupManager.checkPopupAndShow(2);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent
    public void onPageStarted(String str, Bitmap bitmap) {
        IPopupManager iPopupManager = this.popupManager;
        if (iPopupManager != null) {
            iPopupManager.destroy();
            this.popupManager = null;
        }
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void requestPopupAndShow(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074uI", "0");
        if (checkPopupManager() == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        final IPopupManager iPopupManager = this.popupManager;
        com.xunmeng.pinduoduo.popup.p.b bVar = new com.xunmeng.pinduoduo.popup.p.b();
        iPopupManager.requestPopup(null, parseBusinessContext(bridgeRequest.optJSONObject("businessContext")), new a.AbstractC0786a() { // from class: com.xunmeng.pinduoduo.popup.jsapi.PDDPopupManager.1
            @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
            public void b(com.xunmeng.pinduoduo.popup.network.b bVar2, PopupResponse popupResponse) {
                IPopupManager iPopupManager2 = iPopupManager;
                if (!(iPopupManager2 instanceof com.xunmeng.pinduoduo.popup.s.c)) {
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
                e.a((com.xunmeng.pinduoduo.popup.s.c) iPopupManager2, bVar2, popupResponse);
                ((com.xunmeng.pinduoduo.popup.s.c) iPopupManager).refreshWaitingPool(e.b((com.xunmeng.pinduoduo.popup.s.c) iPopupManager, bVar2, popupResponse));
                boolean checkPopupAndShow = iPopupManager.checkPopupAndShow(1);
                com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
                aVar.c("result", checkPopupAndShow ? 1 : 0);
                iCommonCallBack.invoke(0, aVar.f());
            }

            @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
            public void c(com.xunmeng.pinduoduo.popup.network.b bVar2, String str) {
            }
        }, (WhereCondition) JSONFormatUtils.fromJson(bridgeRequest.optJSONObject("where"), WhereCondition.class), bVar);
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void requestPopupData(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074vg", "0");
        if (checkPopupManager() == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Map<String, Object> parseBusinessContext = parseBusinessContext(bridgeRequest.optJSONObject("businessContext"));
        final IPopupManager iPopupManager = this.popupManager;
        iPopupManager.requestPopup(null, parseBusinessContext, new a.AbstractC0786a() { // from class: com.xunmeng.pinduoduo.popup.jsapi.PDDPopupManager.2
            @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
            public void b(com.xunmeng.pinduoduo.popup.network.b bVar, PopupResponse popupResponse) {
                IPopupManager iPopupManager2 = iPopupManager;
                if (!(iPopupManager2 instanceof com.xunmeng.pinduoduo.popup.s.c)) {
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
                e.a((com.xunmeng.pinduoduo.popup.s.c) iPopupManager2, bVar, popupResponse);
                ((com.xunmeng.pinduoduo.popup.s.c) iPopupManager).refreshWaitingPool(e.b((com.xunmeng.pinduoduo.popup.s.c) iPopupManager, bVar, popupResponse));
                iCommonCallBack.invoke(0, null);
            }

            @Override // com.xunmeng.pinduoduo.popup.e.a.AbstractC0786a
            public void c(com.xunmeng.pinduoduo.popup.network.b bVar, String str) {
            }
        }, null, new com.xunmeng.pinduoduo.popup.p.b());
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void setPopupBlacklist(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074tB", "0");
        FragmentActivity activity = this.fragment.getActivity();
        if (checkPopupManager() != null && activity != null) {
            com.xunmeng.pinduoduo.popup.appfloat.a.a().b(String.valueOf(l.q(activity)), bridgeRequest.optString("popup_blacklist"));
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showGlobalPopupLayer(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074uG", "0");
        List<c> showingFloatTemplates = com.xunmeng.pinduoduo.popup.c.a.h().getShowingFloatTemplates();
        if (!ac.a(showingFloatTemplates)) {
            Collections.sort(showingFloatTemplates, new com.xunmeng.pinduoduo.popup.template.base.j());
            c cVar = (c) l.y(showingFloatTemplates, 0);
            if (cVar instanceof com.xunmeng.pinduoduo.popup.appfloat.b.a) {
                com.xunmeng.pinduoduo.popup.appfloat.b.a aVar = (com.xunmeng.pinduoduo.popup.appfloat.b.a) cVar;
                aVar.d((Activity) bridgeRequest.getContext());
                aVar.f((Activity) bridgeRequest.getContext());
            }
        }
        iCommonCallBack.invoke(0, null);
    }

    public PDDPopupManager(Page page) {
        this.fragment = (BaseFragment) page.l();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
