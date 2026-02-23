package com.xunmeng.pinduoduo.web.modules;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.g;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnWebMountedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent;
import com.xunmeng.pinduoduo.web_entity.ErrorInfoEntity;
import com.xunmeng.pinduoduo.web_util.q;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class WebScene extends com.xunmeng.pinduoduo.meepo.core.base.a implements DefaultLifecycleObserver, OnLoadUrlEvent, ShouldOverrideUrlLoadingEvent {
    private Map<String, ICommonCallBack> bridgeCallbackMap = new HashMap();
    private int currentRedirectCount;
    private JSONObject extra;
    private BaseFragment hostFragment;
    private Page page;
    private g pageController;
    private int webViewLoadCount;

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    private void checkWebVisibility(boolean z) {
        if (this.hostFragment.getParentFragment() instanceof PDDTabChildFragment) {
            if (((PDDTabChildFragment) this.hostFragment.getParentFragment()).hasBecomeVisible()) {
                this.page.w().a("PAGE_VISIBILE", Boolean.valueOf(z));
            }
        } else if (!(this.hostFragment.getParentFragment() instanceof PDDTabFragment) && this.hostFragment.getParentFragment() == null) {
            this.page.w().a("PAGE_VISIBILE", Boolean.valueOf(z));
        }
    }

    private boolean isIPv6OnlyHost() {
        Page page = this.page;
        if (page == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.web_url_handler.a.a.a().b(r.a(page.o()).getHost());
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void checkVisibleArea(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            l.I(this.bridgeCallbackMap, "web_scene_visible_area", iCommonCallBack);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void forbidNativeHideLoading(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        Page page = this.page;
        if (page != null && page.w() != null) {
            this.page.w().e(true);
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface
    public void getExtra(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        JSONObject jSONObject = this.extra;
        if (jSONObject != null) {
            iCommonCallBack.invoke(0, jSONObject);
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getPageShownType(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        int i;
        if (!check(this.hostFragment) && this.hostFragment.getView() != null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        boolean v = q.v(this.page);
        boolean u = q.u(this.page);
        if (v && !u) {
            i = 1;
        } else {
            i = 0;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075Z6\u0005\u0007%s", "0", Integer.valueOf(i));
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.c("shown_type", i);
        iCommonCallBack.invoke(0, aVar.f());
    }

    @JsInterface
    public void getPageVisibility(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!q.v(this.page)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_message", "只允许内嵌页使用");
            } catch (JSONException unused) {
            }
            iCommonCallBack.invoke(60000, jSONObject);
        } else if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (q.o(this.page) && q.p(this.page)) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075Zo", "0");
            iCommonCallBack.invoke(0, null);
        } else {
            l.I(this.bridgeCallbackMap, "web_scene_page_visibility", iCommonCallBack);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0232  */
    @com.xunmeng.pinduoduo.fastjs.annotation.JsInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getTiming(com.aimi.android.hybrid.bridge.BridgeRequest r20, com.aimi.android.common.callback.ICommonCallBack r21) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.web.modules.WebScene.getTiming(com.aimi.android.hybrid.bridge.BridgeRequest, com.aimi.android.common.callback.ICommonCallBack):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a4  */
    @com.xunmeng.pinduoduo.fastjs.annotation.JsInterface(threadMode = com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode.UI)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getUnoContext(com.aimi.android.hybrid.bridge.BridgeRequest r13, com.aimi.android.common.callback.ICommonCallBack r14) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.web.modules.WebScene.getUnoContext(com.aimi.android.hybrid.bridge.BridgeRequest, com.aimi.android.common.callback.ICommonCallBack):void");
    }

    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void getUnoExperimentList(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : f.b().a().entrySet()) {
                jSONObject.put("string_mc_" + entry.getKey(), entry.getValue());
            }
            iCommonCallBack.invoke(0, jSONObject);
        } catch (Exception e) {
            Logger.i("WebScene", "getUnoExperimentList: exception ", e);
            iCommonCallBack.invoke(60000, null);
        }
    }

    public void notifyWebVisibilityChange() {
        ICommonCallBack iCommonCallBack;
        if (q.p(this.page) && (iCommonCallBack = (ICommonCallBack) l.h(this.bridgeCallbackMap, "web_scene_page_visibility")) != null) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075ZC", "0");
            iCommonCallBack.invoke(0, null);
            this.bridgeCallbackMap.remove("web_scene_page_visibility");
        }
    }

    public void onFragmentCreate() {
        ForwardProps forwardProps;
        Bundle arguments = this.hostFragment.getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                this.extra = k.a(forwardProps.getProps()).optJSONObject("extra");
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public void onFragmentResume() {
        if (q.p(this.page)) {
            notifyWebVisibilityChange();
        }
        checkWebVisibility(true);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(String str) {
        this.webViewLoadCount++;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void onWebMounted(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String str;
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.page.j(true);
        boolean onWebMounted = ((OnWebMountedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnWebMountedEvent.class).c(this.page).e()).onWebMounted();
        JSONObject jSONObject = new JSONObject();
        if (onWebMounted) {
            str = "1";
        } else {
            str = "0";
        }
        iCommonCallBack.invoke(0, jSONObject.put("success", str));
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void reload(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        if (TextUtils.isEmpty(optString)) {
            this.pageController.f(this.page.o());
        } else {
            String a2 = com.xunmeng.pinduoduo.web.j.c.a(optString);
            this.page.g(a2);
            this.pageController.f(a2);
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void replaceURL(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        if (!TextUtils.isEmpty(optString)) {
            this.page.g(com.xunmeng.pinduoduo.web.j.c.a(optString));
        }
        iCommonCallBack.invoke(0, null);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(WebResourceRequest webResourceRequest) {
        if (!com.xunmeng.pinduoduo.web.j.c.i(webResourceRequest, this.page.o())) {
            this.currentRedirectCount++;
            return false;
        }
        return false;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showRetryPage(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.pageController.o(((ErrorInfoEntity) JSONFormatUtils.fromJson(bridgeRequest.toString(), ErrorInfoEntity.class)).getParams());
        iCommonCallBack.invoke(0, null);
    }

    public WebScene(Page page) {
        this.hostFragment = (BaseFragment) page.l();
        this.page = page;
        this.pageController = page.u();
        this.hostFragment.getLifecycle().a(this);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void closeHardwareAccelerate(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        try {
            if (this.page.i() instanceof FastJsWebView) {
                ((FastJsWebView) this.page.i()).P();
                iCommonCallBack.invoke(0, null);
            } else {
                iCommonCallBack.invoke(60000, null);
            }
        } catch (Exception e) {
            iCommonCallBack.invoke(60000, null);
            PLog.logE("WebScene", l.s(e), "0");
        }
    }

    public ICommonCallBack getCallbackFromKey(String str) {
        Map<String, ICommonCallBack> map;
        if (!TextUtils.isEmpty(str) && (map = this.bridgeCallbackMap) != null) {
            return (ICommonCallBack) l.h(map, str);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        onFragmentCreate();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.f(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.d(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        onFragmentResume();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.b(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.e(this, lifecycleOwner);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(String str) {
        return false;
    }
}
