package com.xunmeng.pinduoduo.web.interceptor.impl;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import mecox.webkit.WebView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c implements com.xunmeng.pinduoduo.web.interceptor.a {
    private static final HashSet<String> g = new HashSet<>(Arrays.asList(".pddpic.com", ".pinduoduo.net", ".yangkeduo.com", ".pinduoduo.com", ".pddcdn.com", ".moremorepin.com", ".pddugc.com"));
    private Set<String> f;
    private HashSet<String> h;
    private HashSet<String> i;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f25977a = new c();
    }

    private boolean k(HashSet<String> hashSet, String str) {
        return (hashSet == null || TextUtils.isEmpty(str) || !hashSet.contains(com.xunmeng.pinduoduo.web.thirdparty.c.b(str, 2))) ? false : true;
    }

    private WebResourceResponse l(WebView webView, String str, String str2, String str3) {
        if (str2 == null) {
            return null;
        }
        if (k(g, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075TM\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, str, str3);
            return null;
        } else if (k(this.h, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075TN\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, str, str3);
            return null;
        } else if (k(this.i, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075U4\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, str, str3);
            o("black_host", str2, str, str3);
            return n(r.a(str).getPath());
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Uk\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, str, str3);
            this.f.add(str2);
            o("no_register", str2, str, str3);
            return null;
        }
    }

    private HashSet<String> j(JSONArray jSONArray) {
        HashSet<String> hashSet = new HashSet<>();
        if (jSONArray == null) {
            return hashSet;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.optString(i));
        }
        return hashSet;
    }

    private WebResourceResponse n(String str) {
        WebResourceResponse webResourceResponse = new WebResourceResponse(null, null, null);
        webResourceResponse.setResponseHeaders(new HashMap());
        webResourceResponse.setMimeType(FileTypeUtils.a(str).mimeType);
        webResourceResponse.setEncoding(com.xunmeng.pinduoduo.web.web_network_tool.f.f26132a);
        webResourceResponse.setStatusCodeAndReasonPhrase(480, "OK");
        webResourceResponse.setData(null);
        return webResourceResponse;
    }

    private void o(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", str);
        l.I(hashMap, "host", str2);
        l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(str4));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, BaseFragment.EXTRA_KEY_PUSH_URL, str3);
        l.I(hashMap2, "page_url", str4);
        ITracker.PMMReport().customReport(new c.a().q(70180L).l(hashMap).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str4)).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str4)).n(hashMap2).o(null).v());
    }

    public void c(String str) {
        m(this.f, str);
    }

    private c() {
        this.f = new HashSet();
        com.xunmeng.pinduoduo.apollo.a.l().w("web.resource_host_interceptor", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.web.interceptor.impl.c.1
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                if (!TextUtils.equals("web.resource_host_interceptor", str)) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075TW\u0005\u0007%s", "0", str3);
                c.this.e();
            }
        });
        e();
    }

    private void m(Set<String> set, String str) {
        Iterator<String> it;
        if ((!NewAppConfig.c() && !NewAppConfig.d()) || set.size() == 0) {
            return;
        }
        String string = ImString.getString((int) R.string.illegal_host_toast_on_test_building_content);
        while (set.iterator().hasNext()) {
            string = string + it.next() + "\n";
        }
        ToastUtil.showCustomToast(ImString.getString((int) R.string.illegal_host_toast_on_test_building_title), string + (ImString.getString((int) R.string.illegal_host_toast_on_test_building_path_msg) + r.a(str).getPath()));
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse a(WebView webView, WebResourceRequest webResourceRequest, String str) {
        return l(webView, webResourceRequest.getUrl().toString(), webResourceRequest.getUrl().getHost(), str);
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse b(WebView webView, String str, String str2) {
        return l(webView, str, r.a(str).getHost(), str2);
    }

    public void e() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.resource_host_interceptor", com.pushsdk.a.d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tx\u0005\u0007%s", "0", y);
        if (!TextUtils.isEmpty(y)) {
            try {
                JSONObject a2 = k.a(y);
                this.h = j(a2.optJSONArray("whiteList"));
                this.i = j(a2.getJSONArray("blackList"));
            } catch (JSONException e) {
                Logger.i("Uno.IllegalHostWebResourceHostRequestInterceptor", "initConfig: ", e);
            }
        }
    }

    public static com.xunmeng.pinduoduo.web.interceptor.a d() {
        return a.f25977a;
    }
}
