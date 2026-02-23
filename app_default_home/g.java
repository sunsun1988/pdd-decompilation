package com.xunmeng.pinduoduo.app_default_home;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyExt;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7224a;
    private static g aC;
    private static int ar;
    private boolean aB;
    private HomeBodyExt aD;
    private String al;
    private String am;
    private String an;
    private String aq;
    private Integer as;
    private Integer at;
    private String au;
    private boolean av;
    private com.xunmeng.pinduoduo.app_default_home.entity.f aw;
    private String ax;
    private boolean ad = false;
    private boolean ae = false;
    private boolean af = false;
    private boolean ag = false;
    private long ah = Long.MAX_VALUE;
    private long ai = Long.MAX_VALUE;
    private long aj = 0;
    private boolean ak = false;
    private long ao = 0;
    private int ap = 0;
    private boolean ay = false;
    private boolean az = false;
    private boolean aA = false;

    public static g b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7224a, true, 20553);
        if (c.f1422a) {
            return (g) c.b;
        }
        if (aC == null) {
            aC = new g();
        }
        return aC;
    }

    public static void c() {
        aC = null;
    }

    public Integer E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7224a, false, 20567);
        if (c.f1422a) {
            return (Integer) c.b;
        }
        if (this.as == null) {
            com.xunmeng.pinduoduo.home.base.util.b.b("home_req_action_type_is_null", "reqActionType is null");
            this.as = 5;
        }
        return this.as;
    }

    public void F(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7224a, false, 20570).f1422a) {
            return;
        }
        this.at = Integer.valueOf(i);
    }

    public Integer G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7224a, false, 20571);
        if (c.f1422a) {
            return (Integer) c.b;
        }
        if (this.at == null) {
            com.xunmeng.pinduoduo.home.base.util.b.b("home_req_action_type_is_null", "headReqActionType is null");
            this.at = 10;
        }
        return this.at;
    }

    public void N() {
        PageStack q;
        if (!com.android.efix.d.c(new Object[0], this, f7224a, false, 20574).f1422a && (q = com.xunmeng.pinduoduo.api_router.a.a.a().q()) != null) {
            com.xunmeng.pinduoduo.app_default_home.request.h.a().setLaunchLink(q.page_url);
            PLog.logI("PddHome.HomeStateManager", "onCreate(), getLaunchLink = " + q.page_url, "0");
        }
    }

    public void O(boolean z) {
        String str;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7224a, false, 20582).f1422a && z) {
            PageStack p = com.xunmeng.pinduoduo.api_router.a.a.a().p();
            if (p != null && !TextUtils.isEmpty(p.page_url) && !l.R("index.html", p.page_url)) {
                if (com.xunmeng.pinduoduo.e.e.c("ab_home_fix_refer_url_6510", false)) {
                    str = Uri.encode(r.a(com.xunmeng.pinduoduo.api_router.interfaces.c.b(p.page_url)).getPath());
                } else {
                    str = Uri.encode(r.a(p.page_url).getPath());
                }
            } else {
                str = com.pushsdk.a.d;
            }
            PLog.logI("PddHome.HomeStateManager", "getReferPageUrl() = " + str, "0");
            com.xunmeng.pinduoduo.app_default_home.request.h.a().setReferPageUrl(str);
        }
    }

    public void V() {
        this.az = false;
        this.ay = false;
    }

    public boolean k(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7224a, false, 20564);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!AbTest.isTrue("ab_home_limit_request_at_second_6950", false) || System.currentTimeMillis() - this.ah >= 1000) {
            return this.ag;
        }
        return true;
    }

    public static void d() {
        ar++;
    }

    public void m(boolean z) {
        this.ag = z;
        if (!z) {
            this.ad = false;
        }
    }

    private g() {
    }

    public void A(long j) {
        this.ao = j;
    }

    public void C(int i) {
        this.ap = i;
    }

    public void D(Integer num) {
        this.as = num;
    }

    public void H(String str) {
        this.au = str;
    }

    public void K(com.xunmeng.pinduoduo.app_default_home.entity.f fVar) {
        this.aw = fVar;
    }

    public void M(boolean z) {
        this.av = z;
    }

    public void Q(String str) {
        this.ax = str;
    }

    public void S(boolean z) {
        this.ay = z;
    }

    public void U(boolean z) {
        this.az = z;
    }

    public void W(HomeBodyExt homeBodyExt) {
        this.aD = homeBodyExt;
    }

    public void Y(boolean z) {
        this.aA = z;
    }

    public void aa(long j) {
        this.ai = j;
    }

    public void ab(boolean z) {
        this.aB = z;
    }

    public void f(String str) {
        this.aq = str;
    }

    public void h(boolean z) {
        this.ae = z;
    }

    public void j(boolean z) {
        this.af = z;
    }

    public void l(boolean z) {
        this.ad = z;
    }

    public void o(long j) {
        this.ah = j;
    }

    public void q(long j) {
        this.aj = j;
    }

    public void s(boolean z) {
        this.ak = z;
    }

    public void u(String str) {
        this.al = str;
    }

    public void w(String str) {
        this.am = str;
    }

    public void y(String str) {
        this.an = str;
    }

    public int B() {
        return this.ap;
    }

    public String I() {
        return this.au;
    }

    public com.xunmeng.pinduoduo.app_default_home.entity.f J() {
        return this.aw;
    }

    public boolean L() {
        return this.av;
    }

    public String P() {
        return this.ax;
    }

    public boolean R() {
        return this.ay;
    }

    public boolean T() {
        return this.az;
    }

    public boolean X() {
        return this.aA;
    }

    public long Z() {
        return this.ai;
    }

    public boolean ac() {
        return this.aB;
    }

    public String e() {
        return this.aq;
    }

    public boolean g() {
        return this.ae;
    }

    public boolean i() {
        return this.af;
    }

    public long n() {
        return this.ah;
    }

    public long p() {
        return this.aj;
    }

    public boolean r() {
        return this.ak;
    }

    public String t() {
        return this.al;
    }

    public String v() {
        return this.am;
    }

    public String x() {
        return this.an;
    }

    public long z() {
        return this.ao;
    }
}
