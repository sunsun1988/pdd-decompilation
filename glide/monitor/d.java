package com.xunmeng.pinduoduo.glide.monitor;

import android.text.TextUtils;
import com.bumptech.glide.load.b.b;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.ResourceReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.core.track.api.pmm.params.value.IPType;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public static void c(int i, int i2, Map<String, String> map) {
        d(i, i2, map, null);
    }

    public static void e(com.bumptech.glide.load.b.b bVar) {
        try {
            if (bVar.bf != null && !TextUtils.isEmpty(bVar.aC)) {
                String[] split = bVar.aC.split(",");
                if (split.length != bVar.bf.size()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073yf\u0005\u0007%s\u0005\u0007%s", "0", bVar.aC, bVar.bf);
                    return;
                }
                for (int i = 0; i < bVar.bf.size(); i++) {
                    b.a aVar = bVar.bf.get(i);
                    int parseInt = Integer.parseInt(split[i]);
                    if ((!bVar.be || parseInt == 200) && aVar != null && com.xunmeng.basiccomponent.cdn.h.c.e(parseInt)) {
                        ITracker.PMMReport().staticResourceReport(new ResourceReportParams.a().f(aVar.f1518a).g(parseInt).n(aVar.f).o(aVar.b).p(aVar.c).q(aVar.d).m(aVar.e).i(f(aVar.g)).h(bVar.ad).j(g(aVar.h)).k(aVar.h).s());
                    }
                }
            }
        } catch (Throwable th) {
            Logger.logE("Image.ReportUtil", "pmmStaticResReport throw:" + com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
        }
    }

    public static IPType g(String str) {
        if (str == null) {
            return IPType.UNKNOWN;
        }
        if (com.xunmeng.pinduoduo.net_base.hera.a.d.c(str)) {
            return IPType.IPV4;
        }
        return IPType.IPV6;
    }

    private static boolean h(int i) {
        if (i > 0) {
            return true;
        }
        return false;
    }

    public static boolean a(int i, boolean z) {
        if (com.xunmeng.pinduoduo.glide.config.d.c().a()) {
            return true;
        }
        if (z) {
            return com.xunmeng.basiccomponent.cdn.j.e.c(i);
        }
        return com.xunmeng.basiccomponent.cdn.j.e.a(i);
    }

    public static void b(int i, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        if (h(i)) {
            c.a q = new c.a().q(i);
            if (map != null) {
                q.l(map);
            }
            if (map2 != null) {
                q.n(map2);
            }
            if (map3 != null) {
                q.o(map3);
            }
            ITracker.PMMReport().customReport(q.v());
        }
    }

    public static void d(int i, int i2, Map<String, String> map, String str) {
        if (h(i)) {
            ErrorReportParams.a B = new ErrorReportParams.a().q(i).o(i2).B(map);
            if (str != null) {
                B.u(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str));
            }
            ITracker.PMMReport().errorReport(B.F());
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("http/1.1", str)) {
            return "http1.1";
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("h2", str)) {
            return "http2";
        }
        return str;
    }
}
