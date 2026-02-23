package com.xunmeng.pinduoduo.arch.config.b;

import android.app.PddActivityThread;
import com.xunmeng.basiccomponent.cdn.b;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.net_aop.NetAopImpl;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8134a;
    private static volatile d e;
    private static final Object f = new Object();
    private final com.xunmeng.basiccomponent.cdn.b g = new b.a().j(new com.xunmeng.pinduoduo.arch.config.logic.b()).h("config").g(PddActivityThread.getApplication()).m();

    public static d b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8134a, true, 20906);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (e == null) {
            synchronized (f) {
                if (e == null) {
                    e = new d();
                }
            }
        }
        return e;
    }

    private String h(Map<String, List<String>> map, String str) {
        List list;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, str}, this, f8134a, false, 20920);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (map == null || str == null || (list = (List) l.h(map, str)) == null || list.isEmpty()) {
            return com.pushsdk.a.d;
        }
        return (String) l.y(list, 0);
    }

    public e c(String str) throws Exception {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8134a, false, 20911);
        if (c.f1422a) {
            return (e) c.b;
        }
        ah a2 = this.g.j(str, null).a();
        return new e(a2.x().j(), a2.t("x-cos-meta-config-s"), a2.t("x-cos-meta-config-m"), a2.t("x-cos-meta-config-cvv"), a2.t("x-cos-meta-config-ms"));
    }

    public e d(String str) throws Exception {
        HttpURLConnection httpURLConnection;
        Object obj;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8134a, false, 20912);
        if (c.f1422a) {
            return (e) c.b;
        }
        HttpURLConnection httpURLConnection2 = null;
        e eVar = null;
        try {
            httpURLConnection = (HttpURLConnection) NetAopImpl.openConnection(new URL(str), "com.xunmeng.pinduoduo.arch.config.b.d_0");
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                String h = h(headerFields, "x-cos-meta-config-s");
                String h2 = h(headerFields, "x-cos-meta-config-m");
                String h3 = h(headerFields, "x-cos-meta-config-cvv");
                String h4 = h(headerFields, "x-cos-meta-config-ms");
                byte[] M = com.xunmeng.pinduoduo.arch.config.e.a.M(httpURLConnection.getInputStream());
                e eVar2 = new e(M, h, h2, h3, h4);
                Object[] objArr = new Object[1];
                if (M != null) {
                    obj = Integer.valueOf(M.length);
                } else {
                    obj = "null";
                }
                objArr[0] = obj;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072QM\u0005\u0007%s", "0", objArr);
                eVar = eVar2;
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Sx\u0005\u0007%s", "0", Integer.valueOf(responseCode));
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return eVar;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }
}
