package com.xunmeng.pinduoduo.base_pinbridge;

import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.content.ContextWrapper;
import android.support.v4.app.FragmentActivity;
import android.view.Window;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.util.g;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSKeyboardListener extends com.aimi.android.hybrid.f.c implements android.arch.lifecycle.f, g.a {
    private FragmentActivity activity;
    private ICommonCallBack<JSONObject> keyboardCallback;
    private com.xunmeng.android_ui.util.g monitor;
    private final String TAG = "JSKeyboardListener";
    private boolean abReturnInputMode = AbTest.isTrue("ab_js_keyboard_return_input_mode_68900", true);
    private boolean abFixMonitor = AbTest.isTrue("ab_js_keyboard_fix_monitor_69100", false);

    @JsInterface(threadMode = JsThreadMode.UI)
    public void create(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
        } else if (bridgeRequest.getData() == null) {
            iCommonCallBack.invoke(60003, null);
        } else {
            ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("keyboardCallback");
            this.keyboardCallback = optBridgeCallback;
            if (optBridgeCallback == null) {
                iCommonCallBack.invoke(60003, null);
                return;
            }
            Activity parseContext = parseContext(bridgeRequest.getContext());
            if (parseContext instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) parseContext;
                this.activity = fragmentActivity;
                Window window = fragmentActivity.getWindow();
                int i = -1;
                if (window != null) {
                    if (this.abReturnInputMode) {
                        i = window.getAttributes().softInputMode;
                    }
                    if (!this.abFixMonitor) {
                        window.setSoftInputMode(48);
                    }
                }
                if (this.monitor == null) {
                    this.activity.getLifecycle().a(this);
                    if (this.abFixMonitor) {
                        com.xunmeng.android_ui.util.g gVar = new com.xunmeng.android_ui.util.g(this.activity, false);
                        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.android_ui.util.KeyboardMonitor");
                        this.monitor = gVar;
                    } else {
                        com.xunmeng.android_ui.util.g gVar2 = new com.xunmeng.android_ui.util.g(this.activity);
                        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.android_ui.util.KeyboardMonitor");
                        this.monitor = gVar2;
                    }
                    this.monitor.c();
                    this.monitor.f2281a = this;
                }
                if (this.abReturnInputMode) {
                    final JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("old_input_mode", i);
                    } catch (JSONException e) {
                        Logger.e("JSKeyboardListener", e);
                    }
                    HandlerBuilder.getMainHandler(ThreadBiz.HX).postDelayed("JSKeyboardListener#Create", new Runnable(iCommonCallBack, jSONObject) { // from class: com.xunmeng.pinduoduo.base_pinbridge.c

                        /* renamed from: a  reason: collision with root package name */
                        private final ICommonCallBack f8708a;
                        private final JSONObject b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f8708a.invoke(0, this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f8708a = iCommonCallBack;
                            this.b = jSONObject;
                        }
                    }, 200L);
                    return;
                }
                HandlerBuilder.getMainHandler(ThreadBiz.HX).postDelayed("JSKeyboardListener#Create", new Runnable(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.base_pinbridge.d

                    /* renamed from: a  reason: collision with root package name */
                    private final ICommonCallBack f8709a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8709a.invoke(0, null);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8709a = iCommonCallBack;
                    }
                }, 200L);
                return;
            }
            iCommonCallBack.invoke(60003, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void destroy(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        FragmentActivity fragmentActivity;
        JSONObject data;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (this.abReturnInputMode && (data = bridgeRequest.getData()) != null && data.has("old_input_mode")) {
            Activity parseContext = parseContext(bridgeRequest.getContext());
            if (parseContext instanceof FragmentActivity) {
                this.activity = (FragmentActivity) parseContext;
                try {
                    int i = data.getInt("old_input_mode");
                    Window window = this.activity.getWindow();
                    if (window != null) {
                        window.setSoftInputMode(i);
                    }
                } catch (JSONException e) {
                    Logger.e("JSKeyboardListener", e);
                }
            }
        }
        if (this.monitor != null) {
            if (AbTest.instance().isFlowControl("ab_new_jskeyboardlistener_destroy_6110", true) && (fragmentActivity = this.activity) != null) {
                fragmentActivity.getLifecycle().b(this);
            }
            this.monitor.dismiss();
            this.monitor = null;
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60001, null);
    }

    @Override // com.xunmeng.android_ui.util.g.a
    public void onKeyboardShowingStatusChanged(boolean z) {
        int i;
        if (this.keyboardCallback != null && this.monitor != null) {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            try {
                jSONObject.put("isShowing", i);
                jSONObject.put("keyboardHeight", this.monitor.b);
                this.keyboardCallback.invoke(0, jSONObject);
            } catch (JSONException e) {
                PLog.e("JSKeyboardListener", e);
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onPageDestroy() {
        com.xunmeng.android_ui.util.g gVar = this.monitor;
        if (gVar != null) {
            gVar.dismiss();
        }
    }

    public Activity parseContext(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return parseContext(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Override // com.aimi.android.hybrid.f.c
    public void onPageReload() {
        FragmentActivity fragmentActivity;
        super.onPageReload();
        if (AbTest.instance().isFlowControl("ab_jskeyboardlistener_page_reload_63600", true) && this.monitor != null && (fragmentActivity = this.activity) != null) {
            fragmentActivity.getLifecycle().b(this);
            this.monitor.dismiss();
            this.monitor = null;
        }
    }

    public void onKeyboardHeightChanged(int i) {
    }
}
