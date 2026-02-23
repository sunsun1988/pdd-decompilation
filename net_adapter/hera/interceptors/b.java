package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.cookie.ModuleType;
import com.xunmeng.pinduoduo.net_adapter.AbstractMultiActiveAdapter;
import java.io.IOException;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements z {

    /* renamed from: a  reason: collision with root package name */
    private AbstractMultiActiveAdapter f18252a;

    public b(AbstractMultiActiveAdapter abstractMultiActiveAdapter) {
        this.f18252a = abstractMultiActiveAdapter;
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        String str;
        String str2;
        Pair<String, String> h;
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar;
        com.xunmeng.pinduoduo.net_base.hera.model.b bVar;
        com.xunmeng.pinduoduo.net_base.hera.model.d a2 = com.xunmeng.pinduoduo.arch.quickcall.a.b.a(aVar.d());
        af a3 = aVar.a();
        com.xunmeng.pinduoduo.net_base.hera.model.a c = com.xunmeng.pinduoduo.arch.quickcall.a.a.c(a3);
        af.a t = aVar.a().t();
        if (a2 == null) {
            a2 = new com.xunmeng.pinduoduo.net_base.hera.model.d();
            a2.e = "auto_fill_trace";
            t.v(com.xunmeng.pinduoduo.net_base.hera.model.d.class, a2);
            Logger.logD(com.pushsdk.a.d, "\u0005\u000747C", "0");
        }
        if (c == null) {
            t.v(com.xunmeng.pinduoduo.net_base.hera.model.a.class, new com.xunmeng.pinduoduo.net_base.hera.model.a());
            Logger.logD(com.pushsdk.a.d, "\u0005\u000747D", "0");
        }
        if (a3 != null && (cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) a3.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class)) != null && TextUtils.equals(cVar.n("extension_module_type"), ModuleType.WEB.toString())) {
            if (a2.b.isWebMultiActive) {
                if (TextUtils.equals(cVar.n("extension_web_multi_active_status"), QuickCall.WebMultiActiveStatus.WEB_MULTI_ACTIVE_TRUE.getStatus())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000748a\u0005\u0007%s", "0", a3.j().toString());
                    if (TextUtils.equals(cVar.n("extension_fast_web_status"), QuickCall.FastWebStatus.FAST_WEB_TRUE.getStatus()) && (bVar = (com.xunmeng.pinduoduo.net_base.hera.model.b) a3.r(com.xunmeng.pinduoduo.net_base.hera.model.b.class)) != null) {
                        bVar.I = true;
                        bVar.M = SystemClock.elapsedRealtime();
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000748c\u0005\u0007%s", "0", a3.j().toString());
                    if (a2 != null) {
                        a2.s = SystemClock.elapsedRealtime();
                    }
                    return aVar.b(t.y());
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000748d\u0005\u0007%s", "0", a3.j().toString());
                if (a2 != null) {
                    a2.s = SystemClock.elapsedRealtime();
                }
                return aVar.b(t.y());
            }
        }
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar2 = null;
        if (a3 != null) {
            cVar2 = (com.xunmeng.pinduoduo.net_base.hera.model.c) a3.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class);
        }
        if (cVar2 != null && (h = cVar2.h()) != null) {
            str2 = (String) h.first;
            str = (String) h.second;
        } else {
            str = com.pushsdk.a.d;
            str2 = str;
        }
        if (this.f18252a != null) {
            String httpUrl = a3.j().toString();
            com.xunmeng.pinduoduo.net_base.hera.model.a.a q = this.f18252a.q(com.xunmeng.pinduoduo.net_base.hera.a.f.a(httpUrl), com.xunmeng.pinduoduo.net_base.hera.a.f.b(httpUrl), str2, str);
            if (q != null) {
                a2.c = q;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(q.f18287a) && TextUtils.equals(q.f18287a, str2) && !TextUtils.isEmpty(str)) {
                    t.n("x-hebo-shard", str2 + "=" + str);
                }
                a2.bu("AssembleInfoInterceptor", "fill url:" + httpUrl + ",multiActiveInfo:" + q);
            }
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000748L", "0");
        }
        if (a2 != null) {
            a2.s = SystemClock.elapsedRealtime();
        }
        return aVar.b(t.y());
    }
}
