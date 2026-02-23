package com.xunmeng.pinduoduo.fastjs.utils;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class t {
    private final WeakReference<mecox.provider.b> e;
    private final com.aimi.android.common.g.a f;

    private void g(JSONObject jSONObject) {
        if (TextUtils.equals(jSONObject.optString("__pdd_method"), "getAppContext")) {
            String optString = jSONObject.optString("__pdd_callId");
            StringBuilder sb = new StringBuilder();
            sb.append("window._PDDPreCreateJSBridge&&window._PDDPreCreateJSBridge.invokeCallbackHandler(");
            sb.append(optString);
            sb.append(", 0, '', { \"is_app_show\":");
            sb.append(!com.aimi.android.common.g.c.f().g());
            sb.append("})");
            final String sb2 = sb.toString();
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("PreCreateBridgeInterface#handlePreCreateMessage", new Runnable(this, sb2) { // from class: com.xunmeng.pinduoduo.fastjs.utils.u

                /* renamed from: a  reason: collision with root package name */
                private final t f14946a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14946a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14946a = this;
                    this.b = sb2;
                }
            });
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073tr\u0005\u0007%s", "0", sb2);
        }
    }

    public void a() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073sL", "0");
        com.aimi.android.common.g.c.i(this.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str) {
        mecox.provider.b bVar;
        String str2 = "window._PDDPreCreateJSBridge&&window._PDDPreCreateJSBridge.subscribeHandler('" + str + "', {})";
        WeakReference<mecox.provider.b> weakReference = this.e;
        if (weakReference != null) {
            bVar = weakReference.get();
        } else {
            bVar = null;
        }
        if (bVar != null) {
            bVar.evaluateJavascript(str2, null);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073ts\u0005\u0007%s", "0", str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str) {
        mecox.provider.b bVar;
        WeakReference<mecox.provider.b> weakReference = this.e;
        if (weakReference != null) {
            bVar = weakReference.get();
        } else {
            bVar = null;
        }
        if (bVar != null) {
            bVar.evaluateJavascript(str, null);
        }
    }

    @JavascriptInterface
    public void postMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073t0", "0");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            PLog.logI("PreCreateBridgeInterface", "preCreateWebView receive Message : " + jSONObject, "0");
            g(jSONObject);
        } catch (Throwable th) {
            PLog.logI("PreCreateBridgeInterface", "preCreateWebView postMessage exception : %s" + Log.getStackTraceString(th), "0");
        }
    }

    public t(WeakReference<mecox.provider.b> weakReference) {
        this.e = weakReference;
        com.aimi.android.common.g.a aVar = new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.fastjs.utils.t.1
            @Override // com.aimi.android.common.g.a
            public void onAppBackground() {
                t.this.b("onAppHide");
            }

            @Override // com.aimi.android.common.g.a
            public void onAppFront() {
                t.this.b("onAppShow");
            }

            @Override // com.aimi.android.common.g.a
            public void onAppExit() {
            }

            @Override // com.aimi.android.common.g.a
            public void onAppStart() {
            }
        };
        this.f = aVar;
        com.aimi.android.common.g.c.h(aVar);
    }

    public void b(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("PreCreateBridgeInterface#sendNotifi", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.fastjs.utils.v

            /* renamed from: a  reason: collision with root package name */
            private final t f14947a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14947a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14947a = this;
                this.b = str;
            }
        });
    }
}
