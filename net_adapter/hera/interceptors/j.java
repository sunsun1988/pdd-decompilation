package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.Gson;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.net_adapter.hera.report.RequestTimeCostMonitor;
import com.xunmeng.pinduoduo.net_base.hera.model.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j implements z {

    /* renamed from: a  reason: collision with root package name */
    private static final Gson f18256a = new Gson();
    private static final List<Integer> c = new ArrayList<Integer>() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.interceptors.WrapperInterceptor$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            add(1000000);
        }
    };

    private void e(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.d dVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        String str;
        String str2;
        if (dVar != null) {
            try {
                dVar.be = Process.myTid();
            } catch (Throwable unused) {
            }
            dVar.r = SystemClock.elapsedRealtime();
            dVar.bq = System.currentTimeMillis();
            dVar.ak = RequestTimeCostMonitor.t();
            if (!RequestTimeCostMonitor.s()) {
                str = "0";
            } else {
                str = "1";
            }
            dVar.at = str;
            dVar.av = RequestTimeCostMonitor.v();
            dVar.l = afVar.l();
            if (afVar.j() != null) {
                dVar.k = afVar.j().toString();
            }
            if (cVar != null) {
                dVar.n = cVar.n("apiPlatform");
                dVar.m = cVar.n("srcPageId");
            }
            if (TextUtils.isEmpty(dVar.n)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000748o", "0");
                dVar.n = "android";
            }
            try {
                if (com.xunmeng.pinduoduo.net_adapter.hera.netcapture.a.c()) {
                    ag p = afVar.p();
                    if (p != null) {
                        okio.c cVar2 = new okio.c();
                        p.c(cVar2);
                        long c2 = cVar2.c();
                        byte[] bArr = new byte[(int) c2];
                        if (c2 > 0) {
                            cVar2.N(bArr);
                            str2 = new String(bArr, okhttp3.internal.c.f);
                        } else {
                            str2 = com.pushsdk.a.d;
                        }
                        dVar.bn = str2;
                    }
                    dVar.bo = com.xunmeng.pinduoduo.net_adapter.hera.netcapture.a.e(afVar.m());
                }
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000748z\u0005\u0007%s", "0", l.r(th));
            }
        }
    }

    private void f(ah ahVar, com.xunmeng.pinduoduo.net_base.hera.model.d dVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        String str;
        boolean z;
        d.a bt;
        String str2;
        String[] split;
        if (dVar != null) {
            dVar.i = com.xunmeng.pinduoduo.net_interface.hera.a.a().b("client_ip");
            String str3 = com.pushsdk.a.d;
            if (ahVar != null && ahVar.v() != null) {
                int p = ahVar.p();
                String u = ahVar.u("cip", "-");
                str = ahVar.u(TitanApiRequest.CONTENT_TYPE, com.pushsdk.a.d);
                dVar.g = u;
                String t = ahVar.t("titan-version");
                dVar.j = ahVar.u("chiru-org", com.pushsdk.a.d);
                if (TextUtils.equals("1", t)) {
                    dVar.h = "1";
                } else {
                    dVar.h = "0";
                }
                try {
                    if (AbTest.isTrue("ab_enable_use_x_b3_trace_headers_67900", true) && ahVar.t("x-b3-trace") != null && (split = TextUtils.split(ahVar.t("x-b3-trace"), "\\|")) != null && split.length > 0) {
                        dVar.o = Boolean.parseBoolean(split[0]);
                    }
                } catch (Throwable th) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u000748W\u0005\u0007%s", "0", l.r(th));
                }
                if (!str.contains(TitanApiRequest.OCTET_STREAM) && !str.contains("video/") && !str.contains("image/")) {
                    z = true;
                } else {
                    z = false;
                }
                HttpError httpError = null;
                if (cVar != null && cVar.b && z) {
                    try {
                        str2 = new String(ahVar.w(Long.MAX_VALUE).j(), okhttp3.internal.c.f);
                    } catch (Throwable th2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u0007495\u0005\u0007%s", "0", l.r(th2));
                        str2 = null;
                    }
                    if (str2 != null) {
                        HttpError g = g(str2);
                        if (dVar != null && g != null) {
                            dVar.aj = g.getError_code();
                        }
                        httpError = g;
                    }
                    try {
                        if (com.xunmeng.pinduoduo.net_adapter.hera.netcapture.a.c()) {
                            if (str2 == null) {
                                str2 = com.pushsdk.a.d;
                            }
                            dVar.bm = str2;
                            dVar.bp = com.xunmeng.pinduoduo.net_adapter.hera.netcapture.a.e(ahVar.v());
                            af n = ahVar.n();
                            if (n != null) {
                                dVar.bo = com.xunmeng.pinduoduo.net_adapter.hera.netcapture.a.e(n.m());
                            }
                        }
                    } catch (Throwable th3) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u0007496\u0005\u0007%s", "0", l.r(th3));
                    }
                }
                if (dVar != null && httpError != null && ((p < 200 || p >= 300) && (bt = dVar.bt()) != null)) {
                    bt.I = httpError.getError_code();
                }
                str3 = u;
            } else {
                str = com.pushsdk.a.d;
            }
            l.I(dVar.bg, "real_cip", str3);
            l.I(dVar.bg, "f_content_type", str);
        }
    }

    private static void d(af.a aVar, af afVar) {
        Pair<String, String> a2 = com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol.d.a(afVar.j().toString());
        if (a2 != null && !TextUtils.isEmpty((CharSequence) a2.first) && a2.second != null) {
            aVar.n((String) a2.first, (String) a2.second);
        }
    }

    private final HttpError g(String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(str) && str.contains(Consts.ERRPR_CODE) && str.contains(Consts.ERROR_MSG)) {
            try {
                HttpError httpError = (HttpError) f18256a.fromJson(str, (Class<Object>) HttpError.class);
                if (httpError == null || httpError.getError_code() == 0 || c.contains(Integer.valueOf(httpError.getError_code()))) {
                    return null;
                }
                Logger.logD(com.pushsdk.a.d, "\u0005\u000749w\u0005\u0007%s", "0", httpError.toString());
                return httpError;
            } catch (Throwable unused) {
            }
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u000749J\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        return null;
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        boolean z;
        af a2 = aVar.a();
        com.xunmeng.pinduoduo.net_base.hera.model.d a3 = com.xunmeng.pinduoduo.arch.quickcall.a.b.a(aVar.d());
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) a2.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class);
        if (cVar != null && cVar.f18290a) {
            z = true;
        } else {
            z = false;
        }
        af.a t = a2.t();
        if (!z && com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol.b.a().useVerifyAuthTokenFeature()) {
            d(t, a2);
        }
        af y = t.y();
        e(y, a3, cVar);
        ah b = aVar.b(y);
        f(b, a3, cVar);
        return b;
    }
}
