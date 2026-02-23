package com.xunmeng.pinduoduo.almighty.unojsapi;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.c.b;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.bean.c;
import com.xunmeng.almighty.bean.h;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.almighty.eventbus.event.AlmightyEvent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnStartEvent;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class UnoJsapiAlmighty extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, OnStartEvent {
    private static final Map<String, Set<UnoJsapiAlmighty>> pluginIdUsedMap = new HashMap();
    public final Page page;
    private AlmightyClientService service;
    private final Map<String, com.xunmeng.almighty.eventbus.a.a> listenerMap = new ConcurrentHashMap();
    private final Map<String, WeakReference<com.xunmeng.almighty.eventbus.a.a>> listenerRefMap = new ConcurrentHashMap();
    public final Set<String> openedPluginIds = Collections.synchronizedSet(new HashSet());
    private final Set<c<ContainerCode>> enablePluginListeners = Collections.synchronizedSet(new HashSet());
    private final Set<AlmightyCallback<Boolean>> stopPluginListeners = Collections.synchronizedSet(new HashSet());

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements com.xunmeng.almighty.eventbus.a.a {
        private final b b;

        @Override // com.xunmeng.almighty.eventbus.a.a
        public void a(AlmightyEvent almightyEvent) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event", almightyEvent.a());
                jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, almightyEvent.b());
                this.b.r(0, jSONObject, false);
            } catch (Exception e) {
                this.b.r(60000, null, false);
                Logger.w("Almighty.UnoJsapiAlmighty", "JsAlmightyEventListener, onNotify", e);
            }
        }

        public a(b bVar) {
            this.b = bVar;
        }
    }

    private static synchronized void clearCache(UnoJsapiAlmighty unoJsapiAlmighty) {
        synchronized (UnoJsapiAlmighty.class) {
            for (String str : pluginIdUsedMap.keySet()) {
                Set set = (Set) l.h(pluginIdUsedMap, str);
                if (set != null && set.remove(unoJsapiAlmighty)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ti\u0005\u0007%s\u0005\u0007%s", "0", str, unoJsapiAlmighty.page.o());
                }
            }
        }
    }

    private AlmightyClientService getAlmightyService() {
        if (this.service == null) {
            this.service = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);
        }
        return this.service;
    }

    private static synchronized int getPluginUsedCount(String str) {
        synchronized (UnoJsapiAlmighty.class) {
            Set set = (Set) l.h(pluginIdUsedMap, str);
            if (set == null) {
                return 0;
            }
            return set.size();
        }
    }

    public static synchronized void updateCache(String str, UnoJsapiAlmighty unoJsapiAlmighty, boolean z) {
        synchronized (UnoJsapiAlmighty.class) {
            Map<String, Set<UnoJsapiAlmighty>> map = pluginIdUsedMap;
            Set set = (Set) l.h(map, str);
            if (set == null) {
                set = new HashSet();
                l.I(map, str, set);
            }
            if (z) {
                set.add(unoJsapiAlmighty);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071SP\u0005\u0007%s\u0005\u0007%s", "0", str, unoJsapiAlmighty.page.o());
            } else {
                set.remove(unoJsapiAlmighty);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ti\u0005\u0007%s\u0005\u0007%s", "0", str, unoJsapiAlmighty.page.o());
                if (set.isEmpty()) {
                    map.remove(str);
                }
            }
        }
    }

    @JsInterface
    public void enablePlugin(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        boolean optBoolean = bridgeRequest.optBoolean("enable");
        final String optString = bridgeRequest.optString("pluginId");
        final boolean optBoolean2 = bridgeRequest.optBoolean("autoDisable");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tp\u0005\u0007%s\u0005\u0007%b", "0", optString, Boolean.valueOf(optBoolean));
        if (TextUtils.isEmpty(optString)) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        AlmightyClientService almightyService = getAlmightyService();
        if (almightyService == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (optBoolean) {
            if (optBoolean2 && this.openedPluginIds.contains(optString)) {
                iCommonCallBack.invoke(0, null);
                return;
            }
            if (optBoolean2) {
                synchronized (UnoJsapiAlmighty.class) {
                    if (getPluginUsedCount(optString) > 0) {
                        updateCache(optString, this, true);
                        this.openedPluginIds.add(optString);
                        iCommonCallBack.invoke(0, null);
                        return;
                    }
                }
            }
            c<ContainerCode> cVar = new c<ContainerCode>() { // from class: com.xunmeng.pinduoduo.almighty.unojsapi.UnoJsapiAlmighty.1
                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                /* renamed from: f */
                public void callback(ContainerCode containerCode) {
                    if (containerCode == ContainerCode.SUCCESS) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tl\u0005\u0007%s\u0005\u0007%s", "0", optString, UnoJsapiAlmighty.this.page.o());
                        if (optBoolean2) {
                            UnoJsapiAlmighty.this.openedPluginIds.add(optString);
                            UnoJsapiAlmighty.updateCache(optString, UnoJsapiAlmighty.this, true);
                        }
                        iCommonCallBack.invoke(0, null);
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071TR\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", optString, containerCode, UnoJsapiAlmighty.this.page.o());
                    iCommonCallBack.invoke(60000, null);
                }

                @Override // com.xunmeng.almighty.bean.c
                public void a() {
                }
            };
            this.enablePluginListeners.add(cVar);
            almightyService.startOptionalPlugin(optString, new WeakReference<>(cVar));
        } else if (optBoolean2 && !this.openedPluginIds.contains(optString)) {
            iCommonCallBack.invoke(0, null);
        } else {
            if (optBoolean2) {
                synchronized (UnoJsapiAlmighty.class) {
                    if (getPluginUsedCount(optString) > 1) {
                        updateCache(optString, this, false);
                        this.openedPluginIds.remove(optString);
                        iCommonCallBack.invoke(0, null);
                        return;
                    }
                }
            }
            AlmightyCallback<Boolean> almightyCallback = new AlmightyCallback<Boolean>() { // from class: com.xunmeng.pinduoduo.almighty.unojsapi.UnoJsapiAlmighty.2
                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                /* renamed from: d */
                public void callback(Boolean bool) {
                    if (bool != null && p.g(bool)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071T8\u0005\u0007%s\u0005\u0007%s", "0", optString, UnoJsapiAlmighty.this.page.o());
                        UnoJsapiAlmighty.this.openedPluginIds.remove(optString);
                        iCommonCallBack.invoke(0, null);
                        UnoJsapiAlmighty.updateCache(optString, UnoJsapiAlmighty.this, false);
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tx\u0005\u0007%s\u0005\u0007%s", "0", optString, UnoJsapiAlmighty.this.page.o());
                    iCommonCallBack.invoke(60000, null);
                }
            };
            this.stopPluginListeners.add(almightyCallback);
            almightyService.stopOptionalPlugin(optString, new WeakReference<>(almightyCallback));
        }
    }

    @JsInterface
    public void getPluginState(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        String optString = bridgeRequest.optString("pluginId");
        if (TextUtils.isEmpty(optString)) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        AlmightyClientService almightyService = getAlmightyService();
        if (almightyService == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        h pluginState = almightyService.getPluginState(optString);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", pluginState.f1814a);
            jSONObject.put("version", pluginState.b);
            iCommonCallBack.invoke(0, jSONObject);
        } catch (Exception e) {
            iCommonCallBack.invoke(60000, null);
            Logger.w("Almighty.UnoJsapiAlmighty", "getPluginState", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        this.listenerMap.clear();
        this.listenerRefMap.clear();
        this.enablePluginListeners.clear();
        this.stopPluginListeners.clear();
        AlmightyClientService almightyService = getAlmightyService();
        if (almightyService == null) {
            return;
        }
        for (final String str : this.openedPluginIds) {
            synchronized (UnoJsapiAlmighty.class) {
                if (getPluginUsedCount(str) > 1) {
                    updateCache(str, this, false);
                } else {
                    AlmightyCallback<Boolean> almightyCallback = new AlmightyCallback<Boolean>() { // from class: com.xunmeng.pinduoduo.almighty.unojsapi.UnoJsapiAlmighty.3
                        @Override // com.xunmeng.almighty.bean.AlmightyCallback
                        /* renamed from: c */
                        public void callback(Boolean bool) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00071T7\u0005\u0007%s\u0005\u0007%b", "0", str, bool);
                        }
                    };
                    this.stopPluginListeners.add(almightyCallback);
                    almightyService.stopOptionalPlugin(str, new WeakReference<>(almightyCallback));
                }
            }
        }
        clearCache(this);
        this.openedPluginIds.clear();
        this.stopPluginListeners.clear();
    }

    @JsInterface
    public void registerEventListener(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        String optString = bridgeRequest.optString("event");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071TM\u0005\u0007%s", "0", optString);
        if (TextUtils.isEmpty(optString)) {
            iCommonCallBack.invoke(60003, null);
        } else if (this.listenerMap.containsKey(optString)) {
            iCommonCallBack.invoke(60003, null);
        } else if (!(iCommonCallBack instanceof b)) {
            Logger.logW("Almighty.UnoJsapiAlmighty", "callback is not BridgeCallbackImpl, actual:" + iCommonCallBack, "0");
            iCommonCallBack.invoke(60003, null);
        } else {
            a aVar = new a((b) iCommonCallBack);
            WeakReference weakReference = new WeakReference(aVar);
            l.I(this.listenerMap, optString, aVar);
            l.I(this.listenerRefMap, optString, weakReference);
            com.xunmeng.almighty.client.a.s(optString, null, weakReference);
        }
    }

    @JsInterface
    public void unregisterEventListener(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        String optString = bridgeRequest.optString("event");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071TN\u0005\u0007%s", "0", optString);
        if (TextUtils.isEmpty(optString)) {
            iCommonCallBack.invoke(60003, null);
        } else if (((com.xunmeng.almighty.eventbus.a.a) l.h(this.listenerMap, optString)) == null) {
            iCommonCallBack.invoke(60003, null);
        } else {
            WeakReference weakReference = (WeakReference) l.h(this.listenerRefMap, optString);
            if (weakReference != null) {
                com.xunmeng.almighty.client.a.t(optString, weakReference);
            }
            this.listenerMap.remove(optString);
            this.listenerRefMap.remove(optString);
            iCommonCallBack.invoke(0, null);
        }
    }

    public UnoJsapiAlmighty(Page page) {
        this.page = page;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnStartEvent
    public void onStart() {
    }
}
