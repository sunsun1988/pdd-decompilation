package com.xunmeng.pinduoduo.web.k;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.meepo.core.message.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.web_url_handler.a.b;
import com.xunmeng.pinduoduo.web_util.k;
import com.xunmeng.pinduoduo.web_util.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26000a;
    private static volatile a d;
    private static final List<String> f = new ArrayList();
    private Map<String, String> e;

    public static a b() {
        e c = d.c(new Object[0], null, f26000a, true, 18654);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    private void g(Map<String, String> map, String str) {
        if (!d.c(new Object[]{map, str}, this, f26000a, false, 18658).f1422a && NewAppConfig.d() && com.xunmeng.pinduoduo.apollo.a.l().s("ab_request_header_add_stag_header", com.xunmeng.pinduoduo.operation.a.a.f18618a) && TextUtils.equals("mms.pinduoduo.com", com.xunmeng.pinduoduo.web_url_handler.b.a.u(str))) {
            l.I(map, "x-canary-staging", "staging");
        }
    }

    private void h(Map<String, String> map, String str) {
        Map<String, String> A;
        if (!d.c(new Object[]{map, str}, this, f26000a, false, 18659).f1422a && (A = com.xunmeng.pinduoduo.secure_interface.d.a().A(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str))) != null && l.M(A) > 0) {
            map.putAll(A);
        }
    }

    private void i(Map<String, String> map, c cVar, String str) {
        int i;
        int i2;
        int i3;
        if (d.c(new Object[]{map, cVar, str}, this, f26000a, false, 18661).f1422a) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_request_header_not_support_fs_5930", false)) {
                if (m(str)) {
                    jSONObject.put("immerse", 1);
                    if (cVar.k() != -1.0d) {
                        jSONObject.put("nh", cVar.k());
                    }
                    if (cVar.l() != -1.0d) {
                        jSONObject.put("sh", cVar.l());
                    }
                }
            } else if (q.a(str)) {
                if (new com.xunmeng.pinduoduo.web.n.a(str).b()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("immerse", i);
                if (cVar.k() != -1.0d) {
                    jSONObject.put("nh", cVar.k());
                }
                if (cVar.l() != -1.0d) {
                    jSONObject.put("sh", cVar.l());
                }
            }
            JSONObject j = cVar.j();
            if (j != null) {
                jSONObject.put("bp", j);
            }
            if (cVar.h()) {
                jSONObject.put("ls", 1);
                cVar.f18136a = 1;
            } else {
                jSONObject.put("ls", 0);
                cVar.f18136a = 0;
            }
            cVar.c = false;
            if (q.y()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("is-low-end", i2);
            if (b.a()) {
                if (com.xunmeng.pinduoduo.web_url_handler.a.a.a().b(Uri.parse(str).getHost())) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject.put("ipv6-only", i3);
            }
            if (jSONObject.length() > 0) {
                String jSONObject2 = jSONObject.toString();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075Tt\u0005\u0007%s", "0", jSONObject2);
                map.put("p-uno-context", jSONObject2);
            }
        } catch (Throwable th) {
            PLog.e("Uno.RequestHeaderProvider", "addUnoHeader exception", th);
        }
    }

    private void j(Map<String, String> map) {
        if (!d.c(new Object[]{map}, this, f26000a, false, 18663).f1422a && com.aimi.android.common.auth.b.S()) {
            l.I(map, "elder-flag", "1");
        }
    }

    private void k(Map<String, String> map, String str) {
        Resources resources;
        Configuration configuration;
        if (d.c(new Object[]{map, str}, this, f26000a, false, 18664).f1422a) {
            return;
        }
        String k = com.xunmeng.pinduoduo.web_url_handler.b.a.k(str);
        if (TextUtils.isEmpty(k) || !l(k) || (resources = NewBaseApplication.getContext().getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return;
        }
        l.I(map, "font-scale", String.valueOf(configuration.fontScale));
    }

    private boolean l(String str) {
        e c = d.c(new Object[]{str}, this, f26000a, false, 18665);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator V = l.V(f);
        while (V.hasNext()) {
            if (str.startsWith((String) V.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean m(String str) {
        e c = d.c(new Object[]{str}, this, f26000a, false, 18666);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075TR", "0");
            return false;
        } else if (Build.VERSION.SDK_INT < 23 || !com.xunmeng.pinduoduo.web.n.a.f26073a) {
            return false;
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075TS", "0");
            return str.contains("_pdd_fs=1");
        }
    }

    public void c(Map<String, String> map, c cVar, String str) {
        if (d.c(new Object[]{map, cVar, str}, this, f26000a, false, 18656).f1422a) {
            return;
        }
        map.putAll(this.e);
        l.I(map, "p-mode", "1");
        l.I(map, "X-PDD-QUERIES", com.xunmeng.pinduoduo.aj.c.d());
        i(map, cVar, str);
        k.a(str, map);
        j(map);
        k(map, str);
        h(map, str);
        g(map, str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tk\u0005\u0007%s", "0", map);
    }

    private a() {
        HashMap hashMap = new HashMap();
        this.e = hashMap;
        com.xunmeng.pinduoduo.web.config.b.b(hashMap);
        this.e = com.xunmeng.pinduoduo.web.config.b.c(this.e);
        String y = m.j().y("config_add_font_scale_to_header", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(y)) {
            f.addAll(f.g(y, String.class));
        }
    }
}
