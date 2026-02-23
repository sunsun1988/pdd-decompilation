package com.xunmeng.pinduoduo.web.web_network_tool;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web_network_tool.rule.WebNetToolRuleControl;
import java.io.InputStream;
import java.util.Map;
import okhttp3.v;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private volatile boolean d = false;
    private Page e;

    private WebResourceResponse f(Map<String, String> map, String str, String str2, int i, InputStream inputStream) {
        WebResourceResponse webResourceResponse = new WebResourceResponse(null, null, null);
        webResourceResponse.setResponseHeaders(map);
        webResourceResponse.setMimeType(str);
        webResourceResponse.setEncoding(str2);
        webResourceResponse.setStatusCodeAndReasonPhrase(i, "OK");
        webResourceResponse.setData(inputStream);
        return webResourceResponse;
    }

    public boolean a() {
        if (this.d) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000765u", "0");
            return false;
        }
        WebNetToolRuleControl h = com.xunmeng.pinduoduo.web_network_tool.e.f26160a.h();
        if (h != null && h.shouldReload(new a(this.e))) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000765v", "0");
            this.d = true;
            return true;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000765w", "0");
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:18|19|20|(3:187|188|(7:192|193|194|(2:217|218)(8:203|204|205|206|207|208|209|(5:89|(1:91)(1:104)|92|(2:94|(4:96|(1:98)(1:102)|99|(1:101)))|103)(3:105|106|(5:108|(1:110)(1:125)|111|(2:113|(4:115|(1:117)(1:(1:122)(1:123))|118|(1:120)))|124)(7:126|(1:128)(1:145)|129|(2:131|(4:133|(1:135)(1:(1:142)(1:143))|136|(3:138|139|140)))|144|139|140)))|213|209|(0)(0)))|22|23|24|(1:184)|27|(2:182|183)|29|(3:31|32|(2:34|35))|36|(6:38|39|40|41|43|44)(1:180)|45|(2:60|(7:66|67|68|69|70|(2:72|(4:74|(1:76)(1:81)|77|(2:79|80)))|82))|171|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x043c, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x043d, code lost:
        r10 = "1";
        r24 = "4";
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.webkit.WebResourceResponse b(mecox.webkit.WebView r33, android.webkit.WebResourceRequest r34) {
        /*
            Method dump skipped, instructions count: 1549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.web.web_network_tool.b.b(mecox.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str, String str2) {
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000769y\u0005\u0007%s", "0", str);
            ((FastJsWebView) this.e.i()).u(str, str2, "text/html", "utf-8", null);
        } catch (Exception e) {
            PLog.e("Uno.WebNetToolResourceProvider", "loadDataWithBaseURL exception", e);
        }
    }

    public b(Page page) {
        this.e = page;
    }

    private String g(v vVar, WebResourceRequest webResourceRequest) {
        String e = f.e(vVar);
        if (!TextUtils.isEmpty(e)) {
            PLog.logI("Uno.WebNetToolResourceProvider", "mimeTypeFromResponse: " + e, "0");
            return e;
        }
        String str = FileTypeUtils.a(webResourceRequest.getUrl().getPath()).mimeType;
        PLog.logI("Uno.WebNetToolResourceProvider", "mimeTypeFromUrl: " + str, "0");
        return str;
    }
}
