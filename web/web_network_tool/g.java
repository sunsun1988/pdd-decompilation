package com.xunmeng.pinduoduo.web.web_network_tool;

import android.content.Context;
import android.os.Looper;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web_util.n;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.web.web_network_tool.g$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.web_network_tool.d {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f26133a;

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public String b() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26133a, false, 18886);
            if (c.f1422a) {
                return (String) c.b;
            }
            return com.xunmeng.pinduoduo.apollo.a.l().y("web_network_tool.rule_control", com.pushsdk.a.d);
        }

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public boolean c() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26133a, false, 18889);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            return com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_network_tool_rule_5300", false);
        }

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public boolean d() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26133a, false, 18893);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            return !com.xunmeng.pinduoduo.fastjs.utils.a.a();
        }

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public boolean e(com.xunmeng.pinduoduo.web_network_tool.c cVar, String str) {
            boolean z;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar, str}, this, f26133a, false, 18897);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            Page b = g.b(cVar);
            if (b != null) {
                if (n.a(b.l(), "close_when_error", false)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000767b", "0");
                    return false;
                }
                int l = b.w().l("PAGE_STYLE", 0);
                if ((l == 1 || l == -10) && (b.n() instanceof com.xunmeng.pinduoduo.web.i)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000767z", "0");
                    return false;
                } else if (!com.xunmeng.pinduoduo.web.prerender.a.a(b.l())) {
                    return true;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000767A", "0");
                    return false;
                }
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u000767B", "0");
            return false;
        }

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public void f(int i, int i2, String str, String str2, Map<String, String> map, Map<String, Float> map2, Map<String, String> map3) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), str, str2, map, map2, map3}, this, f26133a, false, 18905).f1422a) {
                return;
            }
            if (map != null) {
                l.I(map, "err_code", String.valueOf(i2));
                l.I(map, "page_url", str);
                l.I(map, "failing_url", str2);
                l.I(map, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.f(str));
            }
            com.aimi.android.common.cmt.a.a().A(i, map3, map, map2);
        }

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public void g(com.xunmeng.pinduoduo.web_network_tool.c cVar) {
            if (com.android.efix.d.c(new Object[]{cVar}, this, f26133a, false, 18908).f1422a) {
                return;
            }
            Page b = g.b(cVar);
            if (b != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767M\u0005\u0007%s\u0005\u0007%s", "0", b, b.o());
                b.f(b.o());
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u000768e", "0");
        }

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public boolean h(com.xunmeng.pinduoduo.web_network_tool.c cVar) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, f26133a, false, 18912);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            final Page b = g.b(cVar);
            if (b == null || !(b.i() instanceof FastJsWebView)) {
                return false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768f", "0");
            if (Looper.getMainLooper() != Looper.myLooper()) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("WebNetToolDelegate#clearCache", new Runnable(b) { // from class: com.xunmeng.pinduoduo.web.web_network_tool.i

                    /* renamed from: a  reason: collision with root package name */
                    private final Page f26135a;

                    @Override // java.lang.Runnable
                    public void run() {
                        ((FastJsWebView) this.f26135a.i()).J(true);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f26135a = b;
                    }
                });
            } else {
                ((FastJsWebView) b.i()).J(true);
            }
            return true;
        }

        @Override // com.xunmeng.pinduoduo.web_network_tool.d
        public boolean i() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26133a, false, 18916);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            return com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_network_tool_enable_check_net_for_intercepted_res_5140", true);
        }

        AnonymousClass1() {
        }
    }

    public static Page b(com.xunmeng.pinduoduo.web_network_tool.c cVar) {
        if (!(cVar instanceof a)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000767l\u0005\u0007%s", "0", q.d(cVar));
            return null;
        }
        return ((a) cVar).b();
    }

    public static void a(Context context) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_network_tool_5300", false)) {
            com.xunmeng.pinduoduo.web_network_tool.e.f26160a.b(new AnonymousClass1());
            com.xunmeng.pinduoduo.apollo.a.l().w("web_network_tool.rule_control", h.f26134a);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000766O", "0");
    }
}
