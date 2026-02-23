package com.xunmeng.pinduoduo.meepo.core.base;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public long f18126a;
    private long ab;
    private long ac;
    private long ad;
    private long ag;
    private long ah;
    private long ai;
    private List<String> aj;
    public long b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public String h;
    public boolean i;
    public boolean j;
    public boolean k;
    public String l;
    public String m;
    public int n;
    public int o;
    public long p;
    public boolean q;
    public int r;
    public boolean s;
    public long t = -1;
    private Map<String, Object> aa = new ConcurrentHashMap();
    private Map<String, Long> ae = new ConcurrentHashMap();
    private Map<String, String> af = new ConcurrentHashMap();

    public void B(long j) {
        this.ab = j;
        this.ag = System.currentTimeMillis();
    }

    public void N(long j) {
        this.ac = j;
        this.ah = System.currentTimeMillis();
    }

    public void P(long j) {
        this.ad = j;
        this.ai = System.currentTimeMillis();
    }

    public String Y() {
        List<String> list = this.aj;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            String str = new String();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.aj); i++) {
                str = str.concat((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aj, i)).concat(",");
            }
            return str;
        }
        return "null";
    }

    public String toString() {
        return "PageRecord{extraMap=" + this.aa + ", pageCreate=" + this.b + ", setUrl=" + this.ab + ", startLoad=" + this.ac + ", finishLoad=" + this.ad + ", loadingHide=" + this.c + ", isComponent=" + this.d + ", apiPreload=" + this.f + ", componentPreload=" + this.e + ", componentHitCount=" + this.g + ", webViewType='" + this.h + "', webPreCreate=" + this.i + ", webPreDownload=" + this.j + ", webInterceptor=" + this.k + ", loadScene='" + this.l + "', pageUrl='" + this.m + "', x5KernelVersion=" + this.n + ", x5SdkVersion=" + this.o + '}';
    }

    public void X(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.aj == null) {
            this.aj = new ArrayList();
        }
        this.aj.add(str);
    }

    public long A() {
        return this.ab;
    }

    public long C() {
        return this.c;
    }

    public boolean D() {
        return this.e;
    }

    public int E() {
        return this.g;
    }

    public String F() {
        return this.h;
    }

    public boolean G() {
        return this.i;
    }

    public boolean H() {
        return this.j;
    }

    public boolean I() {
        return this.k;
    }

    public String J() {
        return this.l;
    }

    public String K() {
        return this.m;
    }

    public boolean L() {
        return this.f;
    }

    public long M() {
        return this.ac;
    }

    public long O() {
        return this.ad;
    }

    public int Q() {
        return this.n;
    }

    public int R() {
        return this.o;
    }

    public long S() {
        return this.f18126a;
    }

    public long T() {
        return this.ag;
    }

    public long U() {
        return this.ah;
    }

    public long V() {
        return this.ai;
    }

    public long W() {
        return this.p;
    }

    public boolean Z() {
        return this.q;
    }

    public int u() {
        return this.r;
    }

    public boolean v() {
        return this.s;
    }

    public long w() {
        return this.t;
    }

    public Map<String, String> x() {
        return this.af;
    }

    public Map<String, Long> y() {
        return this.ae;
    }

    public Map<String, Object> z() {
        return this.aa;
    }
}
