package com.xunmeng.pinduoduo.web.cdn;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.android.efix.d;
import com.android.efix.e;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ResourceReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web.WebFragment;
import com.xunmeng.pinduoduo.web_util.q;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import mecox.webkit.WebView;
import okhttp3.ai;
import okhttp3.v;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25944a;
    private static a m;
    private CdnDowngradeConfig n;
    private Map<String, Pattern> o = new HashMap();
    private List<String> p;

    private void A() {
        if (d.c(new Object[0], this, f25944a, false, 18592).f1422a) {
            return;
        }
        this.p = f.g(m.j().y("cross_error_msg_config", com.pushsdk.a.d), String.class);
    }

    private WebResourceResponse B(Map<String, String> map, String str, String str2, int i, InputStream inputStream) {
        e c = d.c(new Object[]{map, str, str2, new Integer(i), inputStream}, this, f25944a, false, 18603);
        if (c.f1422a) {
            return (WebResourceResponse) c.b;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(null, null, null);
        webResourceResponse.setResponseHeaders(map);
        webResourceResponse.setMimeType(str);
        webResourceResponse.setEncoding(str2);
        webResourceResponse.setStatusCodeAndReasonPhrase(i, "OK");
        webResourceResponse.setData(inputStream);
        return webResourceResponse;
    }

    private String C(v vVar, WebResourceRequest webResourceRequest) {
        e c = d.c(new Object[]{vVar, webResourceRequest}, this, f25944a, false, 18606);
        if (c.f1422a) {
            return (String) c.b;
        }
        String e = com.xunmeng.pinduoduo.web.web_network_tool.f.e(vVar);
        if (!TextUtils.isEmpty(e)) {
            PLog.logI("Web.CdnDowngradeManager", "mimeTypeFromResponse: " + e, "0");
            return e;
        }
        String str = FileTypeUtils.a(webResourceRequest.getUrl().getPath()).mimeType;
        PLog.logI("Web.CdnDowngradeManager", "mimeTypeFromUrl: " + str, "0");
        return str;
    }

    private void D(String str, String str2, Map<String, String> map, Map<String, Float> map2, Map<String, String> map3) {
        if (d.c(new Object[]{str, str2, map, map2, map3}, this, f25944a, false, 18610).f1422a) {
            return;
        }
        if (map != null) {
            l.I(map, "page_url", str);
            l.I(map, "cdn_url", str2);
        }
        if (map3 != null) {
            l.I(map3, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(str));
            l.I(map3, "cdn_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(str2));
        }
        ITracker.PMMReport().customReport(new c.a().q(10439L).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).l(map3).n(map).p(map2).v());
    }

    private void q() {
        if (d.c(new Object[0], this, f25944a, false, 18550).f1422a) {
            return;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("uno.cdn_downgrade_url_switch", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.o.clear();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pj\u0005\u0007%s", "0", y);
        try {
            CdnDowngradeConfig cdnDowngradeConfig = (CdnDowngradeConfig) JSONFormatUtils.fromJson(new JSONObject(y), CdnDowngradeConfig.class);
            this.n = cdnDowngradeConfig;
            r(cdnDowngradeConfig.getSwitchMap());
        } catch (Throwable th) {
            Logger.e("Web.CdnDowngradeManager", "CdnDowngradeManager exception", th);
        }
    }

    private void r(Map<String, String> map) {
        if (d.c(new Object[]{map}, this, f25944a, false, 18554).f1422a || map == null) {
            return;
        }
        for (String str : map.keySet()) {
            l.I(this.o, str, Pattern.compile(str));
        }
    }

    private boolean s(Page page) {
        e c = d.c(new Object[]{page}, this, f25944a, false, 18566);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String x = x(page.o());
        if (!TextUtils.isEmpty(x) && !TextUtils.equals(page.o(), x)) {
            page.w().a("IS_CDN_MAIN_FRAME_ERROR_RELOAD", true);
            page.w().a("ORIGIN_URL", page.o());
            if (w(page)) {
                t(page, x);
            } else {
                page.f(x);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qa\u0005\u0007%s", "0", x);
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Q9\u0005\u0007%s\u0005\u0007%s", "0", page.o(), x);
        return false;
    }

    private void t(Page page, String str) {
        FastJsWebView fastJsWebView;
        if (d.c(new Object[]{page, str}, this, f25944a, false, 18568).f1422a) {
            return;
        }
        View i = page.i();
        if (!(i instanceof FastJsWebView) || (fastJsWebView = (FastJsWebView) i) == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qn\u0005\u0007%s", "0", fastJsWebView.toString());
        fastJsWebView.k();
        u(page, str);
    }

    private void u(final Page page, String str) {
        FastJsWebView fastJsWebView;
        if (d.c(new Object[]{page, str}, this, f25944a, false, 18570).f1422a) {
            return;
        }
        View i = page.i();
        if (!(i instanceof FastJsWebView) || (fastJsWebView = (FastJsWebView) i) == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qo", "0");
        fastJsWebView.l(new Runnable(page) { // from class: com.xunmeng.pinduoduo.web.cdn.b

            /* renamed from: a  reason: collision with root package name */
            private final Page f25945a;

            @Override // java.lang.Runnable
            public void run() {
                a.l(this.f25945a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25945a = page;
            }
        });
        page.f(str);
    }

    private boolean v(Page page) {
        e c = d.c(new Object[]{page}, this, f25944a, false, 18573);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qp", "0");
            return false;
        } else if (page != null && page.o() != null) {
            if (page.w().k("IS_CDN_MAIN_FRAME_ERROR_RELOAD", false)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qr", "0");
                return false;
            } else if (com.xunmeng.pinduoduo.web.prerender.a.a(page.l())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qs", "0");
                return false;
            } else {
                return true;
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qq", "0");
            return false;
        }
    }

    private boolean w(Page page) {
        e c = d.c(new Object[]{page}, this, f25944a, false, 18575);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        View i = page.i();
        if (i == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qt", "0");
            return false;
        }
        Drawable background = i.getBackground();
        if (background instanceof ColorDrawable) {
            if (((ColorDrawable) background).getColor() == 0 && q.v(page) && FastJS.useSpecificSystemKernel() && RomOsUtil.u()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075QT", "0");
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QU", "0");
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075QV", "0");
        return false;
    }

    private String x(String str) {
        Pattern compile;
        e c = d.c(new Object[]{str}, this, f25944a, false, 18579);
        if (c.f1422a) {
            return (String) c.b;
        }
        String l = com.xunmeng.pinduoduo.web_url_handler.b.a.l(str);
        if (this.n.getSwitchMap() != null) {
            for (String str2 : this.n.getSwitchMap().keySet()) {
                if (this.o.containsKey(str2)) {
                    compile = (Pattern) l.h(this.o, str2);
                } else {
                    compile = Pattern.compile(str2);
                }
                if (compile.matcher(l).matches()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rb\u0005\u0007%s", "0", str);
                    return str.replaceFirst(l, (String) l.h(this.n.getSwitchMap(), str2));
                }
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rc", "0");
        return com.xunmeng.pinduoduo.web_url_handler.b.a.q(r.a(str), this.n.getCdnDomain()).toString();
    }

    private boolean y(int i) {
        e c = d.c(new Object[]{new Integer(i)}, this, f25944a, false, 18583);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<Integer> errCode = this.n.getErrCode();
        if (errCode != null && errCode.contains(Integer.valueOf(i))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075RG\u0005\u0007%s", "0", Integer.valueOf(i));
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075RH", "0");
        return false;
    }

    private boolean z(String str) {
        e c = d.c(new Object[]{str}, this, f25944a, false, 18586);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!AbTest.isTrue("enable_cross_for_webview_error", false)) {
            return false;
        }
        List<String> errMsg = this.n.getErrMsg();
        if (errMsg != null && errMsg.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075RU\u0005\u0007%s", "0", str);
            return true;
        }
        List<String> list = this.p;
        if (list != null && list.contains(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Si\u0005\u0007%s", "0", str);
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sj", "0");
        return false;
    }

    public boolean c(Page page, int i) {
        e c = d.c(new Object[]{page, new Integer(i)}, this, f25944a, false, 18559);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (v(page) && y(i)) {
            return s(page);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075PE", "0");
        return false;
    }

    public boolean d(Page page, String str) {
        e c = d.c(new Object[]{page, str}, this, f25944a, false, 18562);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (v(page) && z(str)) {
            return s(page);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075PF", "0");
        return false;
    }

    public boolean e() {
        e c = d.c(new Object[0], this, f25944a, false, 18590);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_enable_h5_cdn_downgrade_5340", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sk", "0");
            return false;
        }
        if (this.n == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sx", "0");
            q();
            com.xunmeng.pinduoduo.apollo.a.l().w("uno.cdn_downgrade_url_switch", new com.xunmeng.pinduoduo.apollo.g.f(this) { // from class: com.xunmeng.pinduoduo.web.cdn.c

                /* renamed from: a  reason: collision with root package name */
                private final a f25946a;

                @Override // com.xunmeng.pinduoduo.apollo.g.f
                public void onConfigChanged(String str, String str2, String str3) {
                    this.f25946a.k(str, str2, str3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25946a = this;
                }
            });
        }
        A();
        CdnDowngradeConfig cdnDowngradeConfig = this.n;
        if (cdnDowngradeConfig == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075SW", "0");
            return false;
        } else if (!TextUtils.isEmpty(cdnDowngradeConfig.getCdnDomain())) {
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075SX", "0");
            return false;
        }
    }

    public void g(int i, String str, String str2) {
        if (d.c(new Object[]{new Integer(i), str, str2}, this, f25944a, false, 18615).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "status", "http_hit");
        l.I(hashMap2, "err_code", String.valueOf(i));
        l.I(hashMap2, "err_msg", String.valueOf(str));
        D(str2, x(str2), hashMap, null, hashMap2);
    }

    public void h(int i, String str, String str2) {
        if (d.c(new Object[]{new Integer(i), str, str2}, this, f25944a, false, 18616).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "status", "web_view_hit");
        l.I(hashMap2, "err_code", String.valueOf(i));
        l.I(hashMap2, "err_msg", String.valueOf(str));
        D(str2, x(str2), hashMap, null, hashMap2);
    }

    public void i(int i, String str, String str2, String str3) {
        if (d.c(new Object[]{new Integer(i), str, str2, str3}, this, f25944a, false, 18617).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "status", "cdn_downgrade_failed");
        l.I(hashMap2, "err_code", String.valueOf(i));
        l.I(hashMap2, "err_msg", String.valueOf(str));
        D(str2, str3, hashMap, null, hashMap2);
    }

    public void j(String str, int i, long j) {
        if (d.c(new Object[]{str, new Integer(i), new Long(j)}, this, f25944a, false, 18620).f1422a) {
            return;
        }
        ResourceReportParams s = new ResourceReportParams.a().f(str).g(i).m(j).r(true).l(ResourceReportParams.ResourceType.FILE).s();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tz\u0005\u0007%s", "0", s.toString());
        ITracker.PMMReport().staticResourceReport(s);
    }

    public static synchronized a b() {
        synchronized (a.class) {
            e c = d.c(new Object[0], null, f25944a, true, 18556);
            if (c.f1422a) {
                return (a) c.b;
            }
            if (m == null) {
                synchronized (a.class) {
                    if (m == null) {
                        m = new a();
                    }
                }
            }
            return m;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(Page page) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075TA", "0");
        Fragment l = page.l();
        if (l instanceof WebFragment) {
            ((WebFragment) l).k((CustomWebView) page.u().i().findViewById(R.id.pdd_res_0x7f090582), true);
        }
    }

    public WebResourceResponse f(Page page, WebView webView, WebResourceRequest webResourceRequest) {
        InputStream i;
        e c = d.c(new Object[]{page, webView, webResourceRequest}, this, f25944a, false, 18594);
        if (c.f1422a) {
            return (WebResourceResponse) c.b;
        }
        WebResourceResponse webResourceResponse = null;
        if (!e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075T9", "0");
            return null;
        } else if (!page.w().k("IS_CDN_MAIN_FRAME_ERROR_RELOAD", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ta", "0");
            return null;
        } else if (webResourceRequest != null && !TextUtils.isEmpty(webResourceRequest.getUrl().toString())) {
            if (!l.S("GET", webResourceRequest.getMethod())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tc\u0005\u0007%s\u0005\u0007%s", "0", webResourceRequest.getMethod(), webResourceRequest.getUrl().toString());
                return null;
            } else if (!webResourceRequest.isForMainFrame()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Td", "0");
                return null;
            } else {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    com.xunmeng.pinduoduo.arch.quickcall.f v = QuickCall.o(webResourceRequest.getUrl().toString()).w(1).v(webResourceRequest.getMethod(), null).p(webResourceRequest.getRequestHeaders()).L().v(ai.class);
                    ai aiVar = (ai) v.h();
                    if (aiVar == null) {
                        i = null;
                    } else {
                        i = aiVar.i();
                    }
                    webResourceResponse = B(com.xunmeng.pinduoduo.web.web_network_tool.f.c(v.a().v()), C(v.a().v(), webResourceRequest), com.xunmeng.pinduoduo.web.web_network_tool.f.d(v.a().v()), v.b(), i);
                    String uri = webResourceRequest.getUrl().toString();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Te\u0005\u0007%s\u0005\u0007%s", "0", uri, Integer.valueOf(v.b()));
                    j(uri, v.b(), System.currentTimeMillis() - currentTimeMillis);
                    return webResourceResponse;
                } catch (Throwable th) {
                    Logger.i("Web.CdnDowngradeManager", "shouldInterceptRequest exception", th);
                    return webResourceResponse;
                }
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tb", "0");
            return null;
        }
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str, String str2, String str3) {
        q();
    }
}
