package com.xunmeng.pinduoduo.web.a;

import android.view.View;
import android.webkit.JavascriptInterface;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.b;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private Page b;

    private static String c(b bVar) {
        List<b.a> p;
        JSONObject jSONObject = new JSONObject();
        if (bVar != null && (p = bVar.p()) != null) {
            Iterator V = l.V(p);
            while (V.hasNext()) {
                b.a aVar = (b.a) V.next();
                String c = aVar.c();
                List<String> b = aVar.b();
                if (b != null) {
                    Iterator V2 = l.V(b);
                    while (V2.hasNext()) {
                        String str = (String) V2.next();
                        try {
                            jSONObject.put(c + "_" + str, d(c + "." + str));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getConfig() {
        return c(this.b.u().u());
    }

    public a(Page page) {
        this.b = page;
    }

    public static void a(Page page) {
        b u = page.u().u();
        if (u != null && u.p() != null) {
            View i = page.i();
            if (i instanceof FastJsWebView) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075Oo", "0");
                FastJsWebView fastJsWebView = (FastJsWebView) i;
                fastJsWebView.r("__uno_config");
                fastJsWebView.a(new a(page), "__uno_config");
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075Op", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075OZ", "0");
    }

    private static String d(String str) {
        return com.xunmeng.pinduoduo.apollo.a.l().y(str, com.pushsdk.a.d);
    }
}
