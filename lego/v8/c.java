package com.xunmeng.pinduoduo.lego.v8;

import android.content.Context;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.j;
import com.xunmeng.pinduoduo.lego.service.l;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.service.o;
import com.xunmeng.pinduoduo.lego.v8.utils.k;
import com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements l, InternalLegoView.a {
    public static com.android.efix.a n;
    private Context A;
    private InternalLegoView B;
    private Page C;
    private boolean D;
    private final d E;
    private long K;
    private boolean M;
    private o t;
    private j u;
    private com.xunmeng.pinduoduo.lego.v8.core.c v;
    private Map<Integer, com.xunmeng.pinduoduo.lego.service.a> w;
    private Map<Integer, com.xunmeng.pinduoduo.lego.v8.g.b> x;
    private n y;
    private String z;
    private float F = -1.0f;
    private float G = -1.0f;
    private float H = -1.0f;
    private float I = -1.0f;
    private float J = -1.0f;
    private boolean L = NewAppConfig.debuggable();
    private int N = 0;

    private void Q() {
        if (com.android.efix.d.c(new Object[0], this, n, false, 8695).f1422a) {
            return;
        }
        Map<Integer, com.xunmeng.pinduoduo.lego.service.a> map = this.w;
        if (map != null) {
            for (Integer num : map.keySet()) {
                this.B.k(p.b(num), (com.xunmeng.pinduoduo.lego.service.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, num));
            }
        }
        Map<Integer, com.xunmeng.pinduoduo.lego.v8.g.b> map2 = this.x;
        if (map2 != null) {
            for (Integer num2 : map2.keySet()) {
                this.B.z(p.b(num2), (com.xunmeng.pinduoduo.lego.v8.g.b) com.xunmeng.pinduoduo.aop_defensor.l.h(this.x, num2));
            }
        }
    }

    private void R(int i, String str, Exception exc) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, exc}, this, n, false, 8696).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.log.d.d("LegoV8.sdkEng", "callOnRenderError: " + i + ", msg: " + str, exc);
        o oVar = this.t;
        if (oVar != null) {
            oVar.c(i, str, exc);
        }
    }

    private void S(Object obj) {
        if (com.android.efix.d.c(new Object[]{obj}, this, n, false, 8698).f1422a) {
            return;
        }
        try {
            InternalLegoView internalLegoView = this.B;
            if (internalLegoView != null) {
                if (obj instanceof String) {
                    internalLegoView.B((String) obj);
                } else {
                    internalLegoView.m((JSONObject) obj);
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            R(1001, "loader data error", e);
        }
        T();
    }

    private void T() {
        j jVar;
        InternalLegoView internalLegoView;
        if (!com.android.efix.d.c(new Object[0], this, n, false, 8700).f1422a && (jVar = this.u) != null && (internalLegoView = this.B) != null) {
            jVar.b(internalLegoView.getTrackableList());
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void a(int i, com.xunmeng.pinduoduo.lego.service.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, n, false, 8685).f1422a) {
            return;
        }
        if (this.w == null) {
            this.w = new HashMap();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.w, Integer.valueOf(i), aVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void b(int i, com.xunmeng.pinduoduo.lego.v8.g.b bVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), bVar}, this, n, false, 8686).f1422a) {
            return;
        }
        if (this.x == null) {
            this.x = new HashMap();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.x, Integer.valueOf(i), bVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void c(n nVar) {
        if (com.android.efix.d.c(new Object[]{nVar}, this, n, false, 8687).f1422a) {
            return;
        }
        this.y = nVar;
        if (nVar != null) {
            this.E.g(nVar.f());
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void d(Page page) {
        if (com.android.efix.d.c(new Object[]{page}, this, n, false, 8688).f1422a) {
            return;
        }
        this.C = page;
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.sdkEng", "call setMeepoPage: " + page);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void e(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, n, false, 8689).f1422a) {
            return;
        }
        if (this.L) {
            if (this.z == null) {
                if (str == null) {
                    com.xunmeng.pinduoduo.lego.log.d.b("LegoV8.sdkEng", "setTemplate with null");
                    this.E.m(new RuntimeException("setTemplate with null"), k.a());
                    throw new IllegalArgumentException("setTemplate with null");
                }
            } else {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoV8.sdkEng", "cannot setTemplate more than once");
                this.E.m(new RuntimeException("cannot setTemplate more than once"), k.a());
                throw new IllegalStateException("cannot setTemplate more than once");
            }
        }
        this.z = str;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void g(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, n, false, 8691).f1422a) {
            return;
        }
        O(jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void h(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, n, false, 8692).f1422a) {
            return;
        }
        O(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void i(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, n, false, 8697).f1422a) {
            return;
        }
        S(jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void j(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, n, false, 8699).f1422a) {
            return;
        }
        S(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void l() {
        InternalLegoView internalLegoView;
        if (!com.android.efix.d.c(new Object[0], this, n, false, 8701).f1422a && (internalLegoView = this.B) != null) {
            internalLegoView.n();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void m(Object obj, JSONObject jSONObject) throws Exception {
        if (com.android.efix.d.c(new Object[]{obj, jSONObject}, this, n, false, 8702).f1422a) {
            return;
        }
        if (this.B != null) {
            com.xunmeng.pinduoduo.lego.log.d.g("LegoV8.sdkEng", "%s-%s callFunction", this.y.f(), this.y.d());
            this.B.getLegoContext().cf().k((Parser.Node) obj, jSONObject);
            return;
        }
        com.xunmeng.pinduoduo.lego.log.d.g("LegoV8.sdkEng", "%s-%s legoView=null, callFunction skipped", this.y.f(), this.y.d());
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void p(float f) {
        if (com.android.efix.d.c(new Object[]{new Float(f)}, this, n, false, 8690).f1422a) {
            return;
        }
        this.F = f;
        int i = this.N + 1;
        this.N = i;
        if (i > 1) {
            this.E.t();
        }
    }

    private void O(Object obj) {
        String obj2;
        String str;
        InternalLegoView internalLegoView;
        if (com.android.efix.d.c(new Object[]{obj}, this, n, false, 8693).f1422a) {
            return;
        }
        if (this.M && com.xunmeng.pinduoduo.m2.core.a.Q()) {
            d dVar = this.E;
            if (dVar != null) {
                dVar.n("cannot renderView more than once", this.v);
            }
            if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                R(1002, "cannot renderView more than once", new RuntimeException("LegoSdkEngine render more than once"));
                return;
            }
        }
        P();
        if (this.B == null) {
            R(1002, "render view error", new RuntimeException("LegoView create error"));
            return;
        }
        this.M = true;
        this.v.f16842a = 0;
        try {
            if (obj instanceof String) {
                this.B.B((String) obj);
            } else {
                this.B.m((JSONObject) obj);
            }
            if (com.xunmeng.pinduoduo.m2.core.a.p()) {
                if (this.v != null && com.xunmeng.pinduoduo.m2.core.a.o()) {
                    this.E.p(this.v);
                }
            } else {
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.v;
                if (cVar != null && cVar.db()) {
                    this.E.q(this.v.aq());
                }
            }
            this.E.r(this.G, this.H, this.I, this.J, this.v);
            o oVar = this.t;
            if (oVar != null) {
                oVar.b(this.B);
            }
            j jVar = this.u;
            if (jVar != null && (internalLegoView = this.B) != null) {
                jVar.b(internalLegoView.getTrackableList());
            }
        } catch (Exception e) {
            if (obj == null) {
                obj2 = "data is null";
            } else {
                obj2 = obj.toString();
            }
            String str2 = obj2;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.v;
            if (cVar2 != null && cVar2.cf() != null) {
                str = this.v.cf().c.w();
            } else {
                str = com.pushsdk.a.d;
            }
            this.E.s(this.v, 1002, "render view error", e, this.G, this.H, this.I, this.J, this.z, str2, str);
            ThrowableExtension.printStackTrace(e);
            R(1002, "render view error", e);
        }
    }

    private void P() {
        long j;
        if (com.android.efix.d.c(new Object[0], this, n, false, 8694).f1422a) {
            return;
        }
        o oVar = this.t;
        if (oVar != null) {
            oVar.d();
        }
        this.E.k();
        long a2 = k.a();
        if (this.v == null) {
            long a3 = k.a();
            this.v = com.xunmeng.pinduoduo.lego.util.a.c(this.A);
            long a4 = k.a();
            this.v.al();
            long a5 = k.a();
            this.v.cd();
            long a6 = k.a();
            this.v.bz().a(this.E.i());
            this.v.bz().b(this.E.j());
            this.v.bz().n(new com.xunmeng.pinduoduo.lego.v8.d.e());
            long a7 = k.a();
            n nVar = this.y;
            if (nVar != null) {
                nVar.f16755a = true;
                this.v.bt(this.y);
            }
            long a8 = k.a();
            j = a2;
            this.v.bg(this.E.j(), this.E.i(), this.E);
            Page page = this.C;
            if (page != null) {
                this.v.bs(page);
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.sdkEng", "bind meepo page: " + this.C);
            }
            long a9 = k.a();
            this.v.H = a4 - a3;
            this.v.I = a5 - a4;
            this.v.J = a6 - a5;
            this.v.K = a7 - a6;
            this.v.L = a8 - a7;
            this.v.M = a9 - a8;
            this.v.N = this.K;
            this.K = 0L;
        } else {
            j = a2;
        }
        long a10 = k.a();
        if (!this.D) {
            boolean a11 = com.xunmeng.pinduoduo.lego.v8.yoga.b.a();
            com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.sdkEng", "reload yoga: " + a11);
            if (!a11) {
                this.E.s(this.v, 1003, "Yoga load failed", new RuntimeException("Yoga load failed"), this.G, this.H, this.I, this.J, this.z, com.pushsdk.a.d, com.pushsdk.a.d);
                R(1003, "Yoga load failed", new RuntimeException("Yoga load failed"));
                return;
            }
        }
        long a12 = k.a();
        try {
            this.B = new InternalLegoView(this.A);
            long a13 = k.a();
            n nVar2 = this.y;
            if (nVar2 != null) {
                this.B.setTopMatchParent(nVar2.c());
            }
            this.B.setListener(this);
            this.E.l(a12);
            this.B.setLegoContext(this.v);
            Q();
            long a14 = k.a();
            this.v.C = a14 - j;
            this.v.D = a10 - j;
            this.v.E = a12 - a10;
            this.v.F = a13 - a12;
            this.v.G = a14 - a13;
            try {
                this.B.j(this.z);
                long a15 = k.a();
                k.r("LegoSdkEngine", this.E.i());
                this.E.o(a14, this.F, k.a() - a15, this.v);
                this.B.t();
            } catch (Exception e) {
                this.E.m(e, a14);
                R(1000, "template parse error", e);
            }
        } catch (Exception e2) {
            PLog.logE("LegoV8.sdkEng", "create legoView failed, " + com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void q(float f, float f2) {
        this.G = f;
        this.H = f2;
    }

    public c(Context context, ILegoModuleService.Biz biz, String str) {
        this.D = true;
        this.A = context;
        this.E = new d(context, biz, str);
        this.D = com.xunmeng.pinduoduo.lego.v8.yoga.b.a();
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.sdkEng", "loadYogaSo: " + this.D);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void f(j jVar) {
        this.u = jVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.l
    public void k(o oVar) {
        this.t = oVar;
    }

    public void o(long j) {
        this.K = j;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void r(float f) {
        this.I = f;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.a
    public void s(float f) {
        this.J = f;
    }

    static {
        com.xunmeng.pinduoduo.lego.util.a.b();
    }
}
