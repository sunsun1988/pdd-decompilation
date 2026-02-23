package com.xunmeng.pinduoduo.web.web_auto_refresh;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.basiccomponent.hera.struct.HeraRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.web.parallelrequesthtml.ParallelRequestHtmlUtil;
import java.util.Map;
import okhttp3.v;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26129a;

    public static WebResourceResponse b(WebResourceRequest webResourceRequest, String str, String str2) {
        StringBuilder sb;
        com.xunmeng.basiccomponent.hera.struct.a b;
        String str3 = com.pushsdk.a.d;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{webResourceRequest, str, str2}, null, f26129a, true, 24005);
        if (c.f1422a) {
            return (WebResourceResponse) c.b;
        }
        try {
            try {
                b = com.xunmeng.basiccomponent.hera.a.a.b(new HeraRequest.a().f(webResourceRequest.getUrl().toString()).h(HeraRequest.HeraMethod.GET).g(webResourceRequest.getRequestHeaders()).i(), null);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        if (b != null) {
            v.a aVar = new v.a();
            Map<String, String> b2 = b.b();
            if (b2 != null) {
                for (Map.Entry<String, String> entry : b2.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        aVar.c(entry.getKey(), entry.getValue());
                    }
                }
            }
            try {
                v i = aVar.i();
                WebResourceResponse webResource = ParallelRequestHtmlUtil.getWebResource(com.xunmeng.pinduoduo.web.web_network_tool.f.c(i), ParallelRequestHtmlUtil.getMimeType(i, webResourceRequest), com.xunmeng.pinduoduo.web.web_network_tool.f.d(i), b.a(), b.c());
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                if (requestHeaders != null) {
                    str3 = (String) l.h(requestHeaders, "Meco-Replaced-Host");
                }
                if (str3 == null) {
                    str3 = webResourceRequest.getUrl().getHost();
                }
                Logger.logI("Uno.WebResourceRequestByHera", " HeraWebService finished  " + str2 + " , true", "0");
                c.b(str, true, str3, str2);
                return webResource;
            } catch (Exception e2) {
                e = e2;
                z = true;
                Logger.logE("Uno.WebResourceRequestByHera", "HeraWebService shouldInterceptRequest Exception " + l.s(e), "0");
                Map<String, String> requestHeaders2 = webResourceRequest.getRequestHeaders();
                if (requestHeaders2 != null) {
                    str3 = (String) l.h(requestHeaders2, "Meco-Replaced-Host");
                }
                if (str3 == null) {
                    str3 = webResourceRequest.getUrl().getHost();
                }
                sb = new StringBuilder();
                sb.append(" HeraWebService finished  ");
                sb.append(str2);
                sb.append(" , ");
                sb.append(z);
                Logger.logI("Uno.WebResourceRequestByHera", sb.toString(), "0");
                c.b(str, z, str3, str2);
                return null;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                Map<String, String> requestHeaders3 = webResourceRequest.getRequestHeaders();
                if (requestHeaders3 != null) {
                    str3 = (String) l.h(requestHeaders3, "Meco-Replaced-Host");
                }
                if (str3 == null) {
                    str3 = webResourceRequest.getUrl().getHost();
                }
                Logger.logI("Uno.WebResourceRequestByHera", " HeraWebService finished  " + str2 + " , " + z, "0");
                c.b(str, z, str3, str2);
                throw th;
            }
        }
        Map<String, String> requestHeaders4 = webResourceRequest.getRequestHeaders();
        if (requestHeaders4 != null) {
            str3 = (String) l.h(requestHeaders4, "Meco-Replaced-Host");
        }
        if (str3 == null) {
            str3 = webResourceRequest.getUrl().getHost();
        }
        sb = new StringBuilder();
        sb.append(" HeraWebService finished  ");
        sb.append(str2);
        sb.append(" , ");
        sb.append(z);
        Logger.logI("Uno.WebResourceRequestByHera", sb.toString(), "0");
        c.b(str, z, str3, str2);
        return null;
    }
}
