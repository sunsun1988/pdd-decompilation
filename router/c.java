package com.xunmeng.pinduoduo.router;

import android.app.Activity;
import android.app.PddActivityThread;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import cc.suitalk.ipcinvoker.IPCTask;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.translink.response.TransLinkResponse;
import com.xunmeng.router.RouteRequest;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.api_router.interfaces.b {
    public static volatile String c;
    public static volatile String d;
    public volatile String b;
    private com.xunmeng.pinduoduo.router.proxy.b f;
    private volatile String i;
    private com.xunmeng.pinduoduo.router.intercept.c l;
    private com.xunmeng.pinduoduo.router.proxy.c g = new com.xunmeng.pinduoduo.router.proxy.c();
    private com.xunmeng.pinduoduo.router.proxy.e h = new com.xunmeng.pinduoduo.router.proxy.e();

    /* renamed from: a  reason: collision with root package name */
    public LoadingViewHolder f20005a = new LoadingViewHolder();
    private final com.aimi.android.common.g.a j = new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.router.c.1
        @Override // com.aimi.android.common.g.a
        public void onAppBackground() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074GZ", "0");
            c.this.b = null;
        }

        @Override // com.aimi.android.common.g.a
        public void onAppExit() {
            com.aimi.android.common.g.b.c(this);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppFront() {
            com.aimi.android.common.g.b.d(this);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppStart() {
            com.aimi.android.common.g.b.a(this);
        }
    };
    private Map<String, com.xunmeng.pinduoduo.router.e.a> k = new HashMap();

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public String getLastDeeplink(int i) {
        if (i == 1) {
            String str = this.i;
            this.i = null;
            return str;
        }
        return this.i;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void url2ForwardPropsWithUrlTrans(String str, String str2, com.xunmeng.pinduoduo.router.e.a aVar) {
        url2ForwardPropsWithUrlTrans(str, str2, aVar, null);
    }

    private void m() {
        this.f20005a.hideLoading();
        ThreadPool.getInstance().uiTask(ThreadBiz.Router, "RouterServiceImpl#showLoadingView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.router.d

            /* renamed from: a  reason: collision with root package name */
            private final c f20010a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20010a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20010a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public Fragment createFragment(Context context, ForwardProps forwardProps) {
        return this.g.c(context, forwardProps);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public Fragment createRouterFragment(Context context, ForwardProps forwardProps) {
        return this.g.b(context, forwardProps);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public Fragment getFragment(Context context, String str, JSONObject jSONObject) {
        return this.g.a(context, str, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public boolean go(Context context, String str, Map<String, String> map) {
        Logger.logI("RouterServiceImpl", "go: " + str, "0");
        return this.h.b(context, str, map);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public boolean go(com.xunmeng.pinduoduo.api_router.interfaces.d dVar) {
        String str;
        if (("go:  " + dVar) != null) {
            str = dVar.a();
        } else {
            str = null;
        }
        Logger.logI("RouterServiceImpl", str, "0");
        return this.h.a(dVar);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public boolean rewrite(Context context, boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Iz", "0");
        RouteRequest routeRequest = new RouteRequest(r.a("NewPageCS"));
        Intent intent = ((Activity) context).getIntent();
        Bundle n = j.n(intent);
        if (n == null) {
            return false;
        }
        if (z) {
            n.putBoolean("is_recreate", true);
        }
        routeRequest.setExtras(n);
        if (this.l == null) {
            this.l = new com.xunmeng.pinduoduo.router.intercept.c();
        }
        boolean intercept = this.l.intercept(context, routeRequest);
        intent.putExtras(n);
        return intercept;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void setLastBootUrl(String str) {
        c = str;
        Logger.logI("RouterServiceImpl", "setLastBootUrl: " + str, "0");
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void setLastDeeplinkInterceptId() {
        this.b = com.xunmeng.pinduoduo.basekit.a.b.b().e() + "_" + System.currentTimeMillis();
        com.xunmeng.pinduoduo.app_status.c.c(this.j);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void url2ForwardPropsWithUrlTrans(final String str, final String str2, final com.xunmeng.pinduoduo.router.e.a aVar, final com.xunmeng.pinduoduo.router.e.b bVar) {
        Logger.logI("RouterServiceImpl", "url2ForwardPropsWithUrlTrans bizOriginUrl : " + str + "  urlWithScheme: " + str2, "0");
        if (!com.xunmeng.pinduoduo.router.utils.a.W()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074H8", "0");
            aVar.a(url2ForwardProps(str));
            return;
        }
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("router.trans_link_time", "3000"));
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "source_app", getSourceApplication());
        com.xunmeng.pinduoduo.translink.c.a aVar2 = new com.xunmeng.pinduoduo.translink.c.a("router", str2);
        aVar2.d(hashMap);
        aVar2.f(a2);
        if (!com.xunmeng.pinduoduo.translink.a.a().b(aVar2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hv", "0");
            aVar.a(url2ForwardProps(str));
            return;
        }
        com.xunmeng.pinduoduo.router.h.a.e(str2);
        l.I(this.k, str2, aVar);
        com.xunmeng.pinduoduo.translink.a.a().d(aVar2, new com.xunmeng.pinduoduo.translink.b.a() { // from class: com.xunmeng.pinduoduo.router.c.2
            @Override // com.xunmeng.pinduoduo.translink.b.a
            public void c(TransLinkResponse transLinkResponse) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074GW", "0");
                c.this.f20005a.hideLoading();
                String url = transLinkResponse.getUrl();
                String k = com.xunmeng.pinduoduo.web_url_handler.b.a.k(url);
                int indexOf = url.indexOf(k);
                if (indexOf < 0) {
                    com.xunmeng.pinduoduo.router.e.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.c();
                    } else {
                        aVar.a(c.this.url2ForwardProps(str));
                    }
                    Logger.logI("RouterServiceImpl", "TransLinkCallback onSuccess but dele scheme and host error longUrl: " + url + " urlPath " + k + " i :" + indexOf, "0");
                    return;
                }
                String a3 = i.a(url, indexOf);
                Logger.logI("RouterServiceImpl", "TransLinkManager success callback biz url: " + a3, "0");
                aVar.a(c.this.url2ForwardProps(a3));
                com.xunmeng.pinduoduo.router.e.b bVar3 = bVar;
                if (bVar3 != null) {
                    bVar3.b();
                }
            }

            @Override // com.xunmeng.pinduoduo.translink.b.a
            public void d(String str3) {
                Logger.logI("RouterServiceImpl", "TransLinkManager onFailure " + str3, "0");
                com.xunmeng.pinduoduo.router.b.a.a(str3, str2);
                com.xunmeng.pinduoduo.router.e.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.c();
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("originUrl", str2);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hd", "0");
                    Router.build("TranslinkErrorActivity").with(bundle).go(NewBaseApplication.getContext());
                }
                c.this.f20005a.hideLoading();
                aVar.a(null);
            }
        });
        m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        if (g != null && g.getWindow() != null) {
            this.f20005a.showLoading(g.getWindow().getDecorView(), com.pushsdk.a.d, LoadingType.BLACK, true);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public ForwardProps getForwardProps(String str, Map<String, Object> map) {
        JSONObject a2;
        ForwardProps url2ForwardProps = url2ForwardProps(str);
        if (map != null && url2ForwardProps != null) {
            try {
                if (TextUtils.isEmpty(url2ForwardProps.getProps())) {
                    a2 = new JSONObject();
                } else {
                    a2 = k.a(url2ForwardProps.getProps());
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    a2.put(entry.getKey(), entry.getValue());
                }
                url2ForwardProps.setProps(a2.toString());
            } catch (JSONException e) {
                Logger.e("RouterServiceImpl", e);
            }
        }
        return url2ForwardProps;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public ForwardProps getForwardProps(String str, JSONObject jSONObject) {
        JSONObject a2;
        ForwardProps url2ForwardProps = url2ForwardProps(str);
        if (jSONObject != null && url2ForwardProps != null) {
            try {
                if (TextUtils.isEmpty(url2ForwardProps.getProps())) {
                    a2 = new JSONObject();
                } else {
                    a2 = k.a(url2ForwardProps.getProps());
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    a2.put(next, jSONObject.opt(next));
                }
                url2ForwardProps.setProps(a2.toString());
            } catch (JSONException e) {
                Logger.e("RouterServiceImpl", e);
            }
        }
        return url2ForwardProps;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public String getLastBootUrl() {
        if (com.xunmeng.pinduoduo.router.utils.a.n()) {
            if (!com.aimi.android.common.build.b.i()) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074HB", "0");
                    return null;
                }
                String str = (String) IPCTask.h("com.xunmeng.pinduoduo").j(IPCTask.ExecTaskStrategy.REMOTE_AND_NOT_LAUNCH_PROCESS).l(com.xunmeng.pinduoduo.router.i.a.class).b("boot_url").c();
                Logger.logI("RouterServiceImpl", "getLastBootUrl " + str, "0");
                return str;
            }
            return c;
        } else if (!l.R("com.xunmeng.pinduoduo", PddActivityThread.currentProcessName())) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074HB", "0");
                return null;
            }
            String str2 = (String) IPCTask.h("com.xunmeng.pinduoduo").l(com.xunmeng.pinduoduo.router.i.a.class).b("boot_url").c();
            Logger.logI("RouterServiceImpl", "getLastBootUrl " + str2, "0");
            return str2;
        } else {
            return c;
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public String getSourceApplication() {
        if (com.xunmeng.pinduoduo.router.utils.a.n()) {
            if (!com.aimi.android.common.build.b.i()) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074I6", "0");
                    return null;
                }
                String str = (String) IPCTask.h("com.xunmeng.pinduoduo").j(IPCTask.ExecTaskStrategy.REMOTE_AND_NOT_LAUNCH_PROCESS).l(com.xunmeng.pinduoduo.router.i.a.class).b("source_application").c();
                Logger.logI("RouterServiceImpl", "getSourceApplication " + str, "0");
                return str;
            }
            return d;
        } else if (!l.R("com.xunmeng.pinduoduo", PddActivityThread.currentProcessName())) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074I6", "0");
                return null;
            }
            String str2 = (String) IPCTask.h("com.xunmeng.pinduoduo").l(com.xunmeng.pinduoduo.router.i.a.class).b("source_application").c();
            Logger.logI("RouterServiceImpl", "getSourceApplication " + str2, "0");
            return str2;
        } else {
            return d;
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void reportDeepLink(String str, String str2, String str3) {
        if (!AbTest.instance().isFlowControl("ab_router_dp_report_4820", true)) {
            return;
        }
        if (str3 == null) {
            str3 = com.pushsdk.a.d;
        }
        CMTCallback<String> cMTCallback = new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.router.c.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, String str4) {
                Logger.logI("RouterServiceImpl", "report deeplink result " + str4, "0");
            }
        };
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "open_url", str);
        l.K(hashMap, "install_token", DeviceUtil.getUUID(PddActivityThread.getApplication()));
        l.K(hashMap, "arouse_app", str3);
        l.K(hashMap, "open_type", str2);
        Logger.logI("RouterServiceImpl", "report deeplink params " + hashMap.toString(), "0");
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.aj.b.a(PddActivityThread.getApplication()) + "/api/aquarius/hungary/arouse/callback").params(hashMap).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public ForwardProps url2ForwardProps(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f == null) {
            this.f = new com.xunmeng.pinduoduo.router.proxy.b();
        }
        ForwardProps b = this.f.b(str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074H0\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return b;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void url2ForwardPropsWithUrlTrans(String str, com.xunmeng.pinduoduo.router.e.a aVar) {
        url2ForwardPropsWithUrlTrans(str, str, aVar);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public Map<String, com.xunmeng.pinduoduo.router.e.a> getCurUrlTranLinkCallbackMap() {
        return this.k;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public String getLastDeeplinkInterceptId() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void setLastDeeplink(String str) {
        this.i = str;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.b
    public void setSourceApplication(String str) {
        d = str;
    }
}
