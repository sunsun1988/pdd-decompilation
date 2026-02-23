package com.xunmeng.pinduoduo.util.page_time;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25208a;
    private int E;
    private WeakReference<Activity> F;
    private int G;
    private boolean H = false;

    private String I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18200);
        if (c.f1422a) {
            return (String) c.b;
        }
        WeakReference<Activity> weakReference = this.F;
        if (weakReference != null) {
            Activity activity = weakReference.get();
            if (activity instanceof com.aimi.android.common.interfaces.e) {
                return ((com.aimi.android.common.interfaces.e) activity).getPageName();
            }
            return null;
        }
        return null;
    }

    private String J() {
        Map<String, String> pageContext;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18205);
        if (c.f1422a) {
            return (String) c.b;
        }
        WeakReference<Activity> weakReference = this.F;
        if (weakReference != null) {
            Activity activity = weakReference.get();
            if ((activity instanceof com.aimi.android.common.interfaces.c) && (pageContext = ((com.aimi.android.common.interfaces.c) activity).getPageContext()) != null) {
                return (String) l.h(pageContext, "page_sn");
            }
            return null;
        }
        return null;
    }

    public d A(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f25208a, false, 18180);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E != 0 && !str.isEmpty()) {
            g.c().n(this.E, str);
        }
        return this;
    }

    public long B(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f25208a, false, 18191);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (this.E == 0) {
            return -1L;
        }
        return g.c().t(this.E, str);
    }

    public void C() {
        if (com.android.efix.d.c(new Object[0], this, f25208a, false, 18192).f1422a) {
            return;
        }
        if (this.G == 10003 && AbTest.instance().isFlowControl("ab_apm_page_report_duplicate_disable_61000", true)) {
            if (this.H) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075wr", "0");
                return;
            }
            this.H = true;
        }
        HashMap hashMap = null;
        String I = I();
        if (I != null) {
            g.c().l(this.E, "pageName", I);
        }
        String J = J();
        if (J != null) {
            hashMap = new HashMap();
            l.I(hashMap, "tag_page", J);
        }
        g.c().o(this.G, this.E, hashMap);
    }

    public void D(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25208a, false, 18196).f1422a) {
            return;
        }
        HashMap hashMap = null;
        String I = I();
        if (I != null) {
            g.c().l(this.E, "pageName", I);
        }
        String J = J();
        if (J != null) {
            hashMap = new HashMap();
            l.I(hashMap, "tag_page", J);
        }
        g.c().y(i, this.E, hashMap);
    }

    public d b() {
        Activity activity;
        Intent intent;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18095);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        WeakReference<Activity> weakReference = this.F;
        if (weakReference != null && (activity = weakReference.get()) != null && (intent = activity.getIntent()) != null) {
            long c2 = j.c(intent, "router_preload_timestamp", 0L);
            if (c2 > 0) {
                elapsedRealtime = c2;
            }
        }
        g.c().k(this.E, "start_request", elapsedRealtime);
        return this;
    }

    public d c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18099);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "end_request");
        return this;
    }

    public d d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18107);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "start_render");
        return this;
    }

    public d e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18117);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "start_on_create");
        return this;
    }

    public d f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18120);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "end_on_create");
        return this;
    }

    public d g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18122);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "start_init_view");
        return this;
    }

    public d h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18125);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "end_init_view");
        return this;
    }

    public d i(Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, f25208a, false, 18127);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            g.c().l(this.E, entry.getKey(), entry.getValue());
        }
        return this;
    }

    public d j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18130);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "start_on_start");
        return this;
    }

    public d k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18132);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "end_on_start");
        return this;
    }

    public d l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18135);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "start_on_resume");
        return this;
    }

    public d m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18136);
        if (c.f1422a) {
            return (d) c.b;
        }
        g c2 = g.c();
        int i = this.E;
        if (i != 0 && !c2.C(i)) {
            c2.j(this.E, "end_on_resume");
        }
        return this;
    }

    public d n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18139);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "end_parse_json");
        return this;
    }

    public d o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18147);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, "end_render");
        return this;
    }

    public d p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18151);
        if (c.f1422a) {
            return (d) c.b;
        }
        return y("no_pic");
    }

    public d q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25208a, false, 18152);
        if (c.f1422a) {
            return (d) c.b;
        }
        return y("has_pic");
    }

    public d r(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, f25208a, false, 18154);
        if (c.f1422a) {
            return (d) c.b;
        }
        g.c().m(this.E, "server_time", j);
        return this;
    }

    public d s(String str, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f25208a, false, 18156);
        if (c.f1422a) {
            return (d) c.b;
        }
        g.c().m(this.E, str, j);
        return this;
    }

    public d t(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, f25208a, false, 18159);
        if (c.f1422a) {
            return (d) c.b;
        }
        g.c().m(this.E, "thread_switch_time", j);
        return this;
    }

    public d u(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, f25208a, false, 18161);
        if (c.f1422a) {
            return (d) c.b;
        }
        g.c().m(this.E, "parse_time", j);
        return this;
    }

    public d v(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, f25208a, false, 18163);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().k(this.E, "start_response_success", j);
        return this;
    }

    public d w(Map<String, Long> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, f25208a, false, 18167);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        String[] strArr = {"start_request", "end_request", "end_parse_json", "start_response_success"};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            Long l = (Long) l.h(map, str);
            if (l != null) {
                g.c().k(this.E, str, p.c(l));
            }
        }
        return this;
    }

    public d x(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f25208a, false, 18170);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().i(this.E, str, SystemClock.elapsedRealtime());
        return this;
    }

    public d y(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f25208a, false, 18174);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().j(this.E, str);
        return this;
    }

    public d z(String str, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f25208a, false, 18178);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.E == 0) {
            return this;
        }
        g.c().k(this.E, str, j);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Activity activity) {
        if (activity != null) {
            this.E = l.q(activity);
            this.F = new WeakReference<>(activity);
        }
        this.G = 10003;
    }
}
