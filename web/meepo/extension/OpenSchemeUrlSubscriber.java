package com.xunmeng.pinduoduo.web.meepo.extension;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.meepo.event.OnShowErrorViewEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class OpenSchemeUrlSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements ShouldOverrideUrlLoadingEvent {
    public static com.android.efix.a efixTag;
    private List<String> loadUrlWhiteHosts;
    private List<String> loadUrlWhiteSchemes;

    private boolean interceptLoadUrl(String str) {
        List<String> list;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 18670);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_intercept_load_url_4860", false)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075UR\u0005\u0007%s", "0", str);
            return false;
        }
        Uri c2 = com.xunmeng.pinduoduo.web_url_handler.b.a.c(str);
        if (c2 != null && !TextUtils.isEmpty(c2.getScheme())) {
            String scheme = c2.getScheme();
            List<String> list2 = this.loadUrlWhiteSchemes;
            if (list2 != null && !list2.contains(scheme)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075UT\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", scheme, this.loadUrlWhiteSchemes, str);
                trackInterceptLoadUrl(c2, "scheme");
                return true;
            }
            if (TextUtils.equals(scheme, "http") || TextUtils.equals(scheme, "https")) {
                String host = c2.getHost();
                if (!com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.y("network_test.allow_load_3rd_url", false)) && !TextUtils.isEmpty(host) && (list = this.loadUrlWhiteHosts) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.loadUrlWhiteHosts);
                    boolean z = true;
                    while (V.hasNext()) {
                        String str2 = (String) V.next();
                        if (!TextUtils.isEmpty(str2) && host.endsWith(str2)) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075Vj\u0005\u0007%s", "0", str);
                            z = false;
                        }
                    }
                    if (z) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075Vk\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", host, this.loadUrlWhiteHosts, str);
                        trackInterceptLoadUrl(c2, "host");
                        return true;
                    }
                }
                if (needSwitchUrlHost(str)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075VD\u0005\u0007%s", "0", str);
                    return true;
                }
            }
            return false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075US\u0005\u0007%s", "0", str);
        return false;
    }

    private boolean needSwitchUrlHost(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 18671);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.web_url_handler.a.a().c()) {
            return false;
        }
        final String e = com.xunmeng.pinduoduo.web_url_handler.a.a().e(str);
        if (TextUtils.equals(e, str)) {
            return false;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("OpenSchemeUrlSubscriber#needSwitchUrlHost", new Runnable(this, e) { // from class: com.xunmeng.pinduoduo.web.meepo.extension.i

            /* renamed from: a  reason: collision with root package name */
            private final OpenSchemeUrlSubscriber f26022a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f26022a.lambda$needSwitchUrlHost$0$OpenSchemeUrlSubscriber(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26022a = this;
                this.b = e;
            }
        });
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075VW\u0005\u0007%s\u0005\u0007%s", "0", str, e);
        return true;
    }

    private boolean shouldShowNotFoundPage(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 18669);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_not_found_error_add_rec_list_page_5180", true) && com.xunmeng.pinduoduo.web_url_handler.b.a.n(str) && !com.xunmeng.pinduoduo.web_util.q.v(this.page);
    }

    private void trackInterceptLoadUrl(Uri uri, String str) {
        if (com.android.efix.d.c(new Object[]{uri, str}, this, efixTag, false, 18672).f1422a || this.page == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url", this.page.o());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.page.o()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "intercept_url_scheme", uri.getScheme());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "intercept_load_url", uri.toString());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str);
        com.xunmeng.pinduoduo.uno.web.track.a.d(this.page, 11, "intercept load url", hashMap);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 18667).f1422a) {
            return;
        }
        this.loadUrlWhiteSchemes = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apollo.a.l().y("web.load_url_white_scheme_list", "[\"amcomponent\",\"http\",\"https\",\"pinduoduo\",\"tel\",\"mailto\",\"smsto\"]"), String.class);
        this.loadUrlWhiteHosts = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apollo.a.l().y("web.load_url_white_host", "[\".yangkeduo.com\",\".pinduoduo.com\",\".hutaojie.com\",\".pinduoduo.net\"]"), String.class);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(WebResourceRequest webResourceRequest) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{webResourceRequest}, this, efixTag, false, 18673);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return shouldOverrideUrlLoading(webResourceRequest.getUrl().toString());
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 18668);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.web.prerender.a.a(this.page.l())) {
            Message0 message0 = new Message0("msg_pre_render_temp_redirect");
            message0.put("key_pre_render_redirect_temp_hash", Integer.toHexString(System.identityHashCode(this.page.l())));
            MessageCenter.getInstance().send(message0);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Uz", "0");
        }
        if (shouldShowNotFoundPage(str)) {
            this.page.u().p();
            ((OnShowErrorViewEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnShowErrorViewEvent.class).c(this.page).e()).onShowErrorView(false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075UA", "0");
            return true;
        } else if (interceptLoadUrl(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075UB", "0");
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075UC", "0");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$needSwitchUrlHost$0$OpenSchemeUrlSubscriber(String str) {
        if (this.page != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075Wd\u0005\u0007%s", "0", str);
            this.page.f(str);
        }
    }
}
