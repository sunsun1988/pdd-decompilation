package com.xunmeng.pinduoduo.app_lego.v8;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoPreloadListenerV8;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM;
import com.xunmeng.pinduoduo.app_lego.v8.preload.bg;
import com.xunmeng.pinduoduo.app_lego.v8.preload.bh;
import com.xunmeng.pinduoduo.app_lego.v8.preload.bq;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import com.xunmeng.pinduoduo.lego.service.ILegoPageService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.core.ai;
import com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l implements LegoV8LoadFSM.a, com.xunmeng.pinduoduo.lego.service.e {
    private com.xunmeng.pinduoduo.lego.v8.utils.d A;
    private String B;
    private String E;
    private boolean H;
    private SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> I;
    private com.xunmeng.pinduoduo.lego.service.b J;
    private String K;
    private String L;
    private long M;
    private com.xunmeng.pinduoduo.lego.service.h N;
    private com.xunmeng.pinduoduo.lego.service.g O;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.lego.v8.core.c f7531a;
    private final Context u;
    private final String v;
    private final ForwardProps w;
    private final ai x;
    private final com.xunmeng.pinduoduo.app_lego.a y;
    private final InternalLegoView z;
    private String C = com.pushsdk.a.d;
    private String D = com.pushsdk.a.d;
    private boolean F = true;
    private boolean G = false;

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public com.xunmeng.pinduoduo.lego.service.d j(int i, Object obj, Integer num, int i2, int i3) {
        if (this.f7531a == null) {
            d().a("LegoViewContainer", 111205, "getLegoComponent with width/height legoContext null");
            return null;
        }
        return new LegoComponent(this.f7531a, d(), f(), i, obj, num, true, i2, i3);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public com.xunmeng.pinduoduo.lego.service.d k(String str, int i, Object obj, Integer num, int i2, int i3, com.xunmeng.pinduoduo.lego.service.d dVar) {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
        if (cVar == null) {
            d().a("LegoViewContainer", 111205, "componentForKey legoContext null");
            return null;
        }
        return LegoComponent.m(cVar, d(), f(), i, obj, num, true, i2, i3, str, dVar);
    }

    private void U(int i) {
        com.xunmeng.pinduoduo.app_lego.a aVar = this.y;
        aVar.B("le_v8_boot_source", i + com.pushsdk.a.d);
        if (i == 1) {
            this.y.C(this.v);
        }
    }

    private void X() {
        com.xunmeng.pinduoduo.lego.service.h hVar = this.N;
        if (hVar != null) {
            hVar.h();
        }
    }

    private void Y() {
        com.xunmeng.pinduoduo.lego.service.h hVar = this.N;
        if (hVar != null) {
            hVar.i();
        }
    }

    private void Z(int i, String str) {
        com.xunmeng.pinduoduo.lego.service.h hVar = this.N;
        if (hVar != null) {
            hVar.j(i, str);
        }
    }

    private void aa() {
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar;
        if (!TextUtils.isEmpty(this.B) && (dVar = this.A) != null) {
            dVar.g(this.B);
        }
    }

    private void ad(Parser.Node node) {
        this.z.x(node);
    }

    private void ag() {
        if (this.I != null) {
            for (int i = 0; i < this.I.size(); i++) {
                int keyAt = this.I.keyAt(i);
                com.xunmeng.pinduoduo.lego.v8.g.b bVar = this.I.get(keyAt);
                if (bVar != null) {
                    this.z.z(keyAt, bVar);
                }
            }
        }
    }

    private void ah() {
        this.y.H("le_v8_oncreate_duration", (float) this.M);
        this.y.ag();
        this.y.am(0, null, null);
    }

    private void ai() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (this.J != null) {
            HashMap hashMap = new HashMap();
            this.J.a(hashMap);
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getKey() != null && !((String) entry.getKey()).isEmpty() && entry.getValue() != null && (cVar = this.f7531a) != null && cVar.bn() != null) {
                    ((com.aimi.android.hybrid.b.a) this.f7531a.bn()).m(entry.getValue(), (String) entry.getKey());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public void V(String str, Object obj) {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
        if (cVar != null) {
            cVar.cz(str, obj);
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d d = d();
        d.a("LegoViewContainer", 111105, "sendExprEvent " + str + ": legoContext is null");
    }

    public com.xunmeng.pinduoduo.lego.v8.utils.d d() {
        if (this.A == null) {
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
            if (cVar != null) {
                this.A = cVar.bw();
            } else {
                if (TextUtils.isEmpty(this.L)) {
                    this.L = com.xunmeng.pinduoduo.lego.v8.utils.k.h();
                }
                this.A = new com.xunmeng.pinduoduo.lego.v8.utils.j(this.L);
            }
            aa();
        }
        return this.A;
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void g(bh bhVar, JSONObject jSONObject, boolean z) {
        String str;
        com.xunmeng.pinduoduo.app_lego.a aVar = this.y;
        if (aVar != null) {
            aVar.as(z);
        }
        if (!this.H) {
            d().a("LegoViewContainer", 111102, "yoga load failed, call onPageLoadError && return");
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
            if (cVar != null) {
                cVar.bz().f(this.f7531a, f(), 111102, "yoga load failed, call onPageLoadError && return");
            }
            Z(1002, "yoga load failed");
            return;
        }
        try {
            d().i("lego_load_process", "start renderDom");
            com.xunmeng.pinduoduo.lego.v8.utils.d d = d();
            StringBuilder sb = new StringBuilder();
            sb.append("LoadFSM, renderDOM, version=");
            if (bhVar == null) {
                str = "null";
            } else {
                str = bhVar.c.f;
            }
            sb.append(str);
            d.c("LegoViewContainer", 111107, sb.toString());
            ac(bhVar, jSONObject);
            d().i("lego_load_process", "end renderDom");
            com.xunmeng.pinduoduo.lego.service.h hVar = this.N;
            if (hVar != null) {
                hVar.e();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            ai aiVar = this.x;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.f7531a;
            Context context = NewBaseApplication.getContext();
            aiVar.f(cVar2, context, 111115, "LegoViewContainer renderDOM exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public void h(final com.xunmeng.pinduoduo.lego.service.h hVar, SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> sparseArray, com.xunmeng.pinduoduo.lego.service.b bVar, boolean z) {
        if (hVar != null) {
            this.N = hVar;
            this.O = new com.xunmeng.pinduoduo.lego.service.g() { // from class: com.xunmeng.pinduoduo.app_lego.v8.l.1
                @Override // com.xunmeng.pinduoduo.lego.service.g
                public com.xunmeng.pinduoduo.lego.service.d d(int i, Object obj, Integer num, int i2, int i3) {
                    if (l.this.f7531a == null) {
                        l.this.d().a("LegoViewContainer", 111204, "componentContainerFactory getLegoComponent with width/height legoContext null");
                        return null;
                    }
                    return new LegoComponent(l.this.f7531a, l.this.d(), l.this.f(), i, obj, num, true, i2, i3);
                }

                @Override // com.xunmeng.pinduoduo.lego.service.g
                public View e(int i) {
                    return hVar.g(i);
                }
            };
        }
        this.I = sparseArray;
        this.J = bVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public com.xunmeng.pinduoduo.lego.service.d i(int i, Object obj, Integer num) {
        if (this.f7531a == null) {
            d().a("LegoViewContainer", 111205, "getLegoComponent legoContext null");
            return null;
        }
        return new LegoComponent(this.f7531a, d(), f(), i, obj, num);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public List<com.xunmeng.pinduoduo.lego.service.d> l(ViewGroup viewGroup) {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (viewGroup != null && (cVar = this.f7531a) != null) {
            return LegoComponent.p(cVar, d(), f(), viewGroup);
        }
        return new ArrayList();
    }

    public l(Context context, String str, ForwardProps forwardProps, String str2) {
        this.H = true;
        this.M = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentTimeMillis = System.currentTimeMillis();
        this.L = str2;
        this.v = str;
        this.w = forwardProps;
        this.u = context;
        this.z = new InternalLegoView(context);
        ai aiVar = new ai();
        this.x = aiVar;
        aiVar.b(str);
        com.xunmeng.pinduoduo.app_lego.a m = com.xunmeng.pinduoduo.app_lego.a.m(f(), null, elapsedRealtime, currentTimeMillis);
        this.y = m;
        m.n(true);
        m.t(elapsedRealtime);
        m.G();
        b(str);
        this.H = com.xunmeng.pinduoduo.lego.v8.yoga.b.a();
        this.M = SystemClock.elapsedRealtime() - elapsedRealtime;
        m.ax(null, null, 0);
    }

    private void P() {
        ILegoPageService.a d = f.d(this);
        if (d != null) {
            d().c("LegoViewContainer", 111102, "has dataModel");
            try {
                String a2 = d.a();
                this.K = a2;
                if (!TextUtils.isEmpty(a2)) {
                    d().c("LegoViewContainer", 111103, "has bundleString");
                }
            } catch (Exception e) {
                d().b("LegoViewContainer", 111101, "parse LegoDataModel error", e);
            }
        }
        f.f(this);
    }

    private void Q(String str) {
        d().c("LegoViewContainer", 111104, "requestLegoBundleByUrlWithData");
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, this.w);
        LegoPreloadListenerV8.handleLegoUrlWithData(bundle, str, null, null, this.v, true, d());
        R(bundle.getString("lego_preload_key"));
    }

    private void R(String str) {
        d().c("LegoViewContainer", 111105, "loadLegoBundleByUrlWithData");
        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(str) != null) {
            bq d = com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(str);
            com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().c(str);
            d.j(W());
            U(d.F());
            return;
        }
        String str2 = "loadLegoBundleByUrlWithData, 未找到Lego资源，请检查路由，非独立页面请检查Fragment声明周期， url=" + this.v;
        this.x.f(this.f7531a, f(), 111111, str2);
        Z(1002, "renderViewError " + str2);
    }

    private void S() {
        d().c("LegoViewContainer", 111106, "requestLegoBundleByPreload");
        if (com.xunmeng.pinduoduo.lego.v8.utils.k.j(this.B)) {
            d().a("LegoViewContainer", 111302, "ssrApi multi encode");
            com.xunmeng.pinduoduo.lego.v8.utils.k.k(111302, this.v, this.B);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("lego_v8_preload_in_view_container", 1);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, this.w);
        LegoPreloadListenerV8.invokeSSRPreload(bundle, jSONObject, d());
        T(bundle.getString("lego_preload_key"));
    }

    private void T(String str) {
        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(str) != null) {
            bq d = com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(str);
            com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().c(str);
            d.j(W());
            U(d.F());
            return;
        }
        String str2 = "lds加载模式, 容器未找到Lego资源，lds加载流程未执行或失败，1.请检查路由 url=" + this.v;
        this.x.f(this.f7531a, this.u, 111114, str2);
        Z(1002, "renderViewError " + str2);
    }

    private void ac(bh bhVar, JSONObject jSONObject) {
        com.xunmeng.pinduoduo.lego.v8.utils.d d = d();
        d.c("LegoViewContainer", 111108, "injectLoadResultB: " + toString());
        if (bhVar != null && f() != null) {
            com.xunmeng.pinduoduo.app_lego.v8.preload.g gVar = bhVar.c;
            ae(bhVar.f7546a);
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
            if (cVar != null) {
                cVar.bz().e(gVar.i, gVar.j, gVar.f, gVar.o);
            }
            this.y.z("le_v8_lib_load_start", gVar.l);
            this.y.H("le_v8_lib_load_duration", (float) gVar.m);
            this.y.z("le_v8_vm_initial_start", bhVar.f7546a.U);
            this.y.K(bhVar.f7546a.V);
            this.y.H("le_v8_resload_duration", (float) bhVar.f7546a.W);
            this.y.L(bhVar.f7546a.aa);
            this.y.M(bhVar.f7546a.ab);
            this.y.H("le_v8_vita_read_cost", (float) bhVar.f7546a.ac);
            this.y.z("le_v8_cache_read_start", bhVar.f7546a.af.m);
            this.y.H("le_v8_cache_read_cost", (float) (bhVar.f7546a.af.o - bhVar.f7546a.af.n));
            this.y.H("le_v8_vita_cache_read_cost", (float) (bhVar.f7546a.af.s - bhVar.f7546a.af.r));
            this.y.H("le_v8_file_cache_read_cost", (float) (bhVar.f7546a.af.q - bhVar.f7546a.af.p));
            this.y.H("le_v8_get_config_cost", (float) (bhVar.f7546a.af.K - bhVar.f7546a.af.J));
            this.y.H("le_v8_lds_cost", (float) (bhVar.f7546a.af.l - bhVar.f7546a.af.k));
            ad(bhVar.b);
            e(jSONObject);
            this.y.ak(gVar.i, gVar.j, gVar.k);
            this.y.F(bhVar.f7546a.Z);
        }
        if (bhVar != null) {
            com.xunmeng.pinduoduo.lego.v8.utils.d d2 = d();
            d2.c("LegoViewContainer", 111109, " executed context setData:" + bhVar.f7546a.toString() + ", " + toString());
        }
    }

    private void ae(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar.bI() != f()) {
            cVar.cr(f());
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.f7531a;
        if (cVar2 != null) {
            cVar.cs(cVar2);
        }
        this.f7531a = cVar;
        af();
    }

    private void af() {
        com.xunmeng.pinduoduo.lego.v8.utils.d d = d();
        d.c("LegoViewContainer", 111113, "decorateLegoContext, " + this);
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
        if (cVar != null) {
            cVar.bx(this.y);
        }
        this.z.setLegoContext(this.f7531a);
        ag();
        ai();
        this.z.F();
        this.f7531a.cn("routerUrl", this.v);
        this.f7531a.bA(this.x);
        this.f7531a.bz().a(this.y.r());
        this.f7531a.bB(this.y.r());
        com.xunmeng.pinduoduo.lego.v8.core.a bz = this.f7531a.bz();
        if (bz instanceof ai) {
            ai aiVar = (ai) bz;
            aiVar.n(new com.xunmeng.pinduoduo.lego.v8.d.e());
            aiVar.w(true);
        }
        n nVar = new n();
        nVar.i(this.F);
        this.f7531a.bt(nVar);
        this.f7531a.bu(d());
        this.y.o(this.f7531a.az(), this.v);
        if (!TextUtils.isEmpty(this.B)) {
            this.f7531a.bv(this.B);
        }
        com.xunmeng.pinduoduo.lego.service.g gVar = this.O;
        if (gVar != null) {
            this.f7531a.cV(gVar);
        }
    }

    public void b(String str) {
        com.xunmeng.pinduoduo.lego.v8.utils.d d = d();
        d.c("LegoViewContainer", 111101, "setupParams, routerUrl: " + str);
        if (!TextUtils.isEmpty(str)) {
            Uri a2 = r.a(str);
            String a3 = q.a(a2, "lego_url");
            this.B = q.a(a2, "lego_ssr_api");
            aa();
            this.y.p(this.B);
            if (!TextUtils.isEmpty(a3)) {
                a3 = com.xunmeng.pinduoduo.aop_defensor.l.l(Uri.decode(a3));
            }
            this.y.s(str, a3);
            this.F = a2.getBooleanQueryParameter("rp", true);
            this.E = q.a(a2, "lego_ssr_local");
            String a4 = q.a(a2, "page_sn");
            if (!TextUtils.isEmpty(a4)) {
                this.D = a4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        P();
        X();
        if (!TextUtils.isEmpty(this.K)) {
            Q(this.K);
        } else {
            S();
        }
    }

    public void e(JSONObject jSONObject) {
        d().c("LegoViewContainer", 111112, "call setDataInternal");
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
        if (cVar != null) {
            cVar.af.f = System.currentTimeMillis();
        }
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.z.m(jSONObject);
            if (!this.G) {
                this.y.ah();
                this.y.N(this.f7531a.X);
                this.y.V();
                this.y.O(elapsedRealtime);
                this.y.R(this.f7531a.X - elapsedRealtime);
                this.y.P(com.xunmeng.pinduoduo.lego.v8.utils.k.b(this.f7531a.af.G - this.f7531a.af.F));
                this.y.Q(com.xunmeng.pinduoduo.lego.v8.utils.k.b(this.f7531a.af.I - this.f7531a.af.H));
                this.G = true;
                Y();
            }
        } catch (Exception e) {
            d().b("LegoViewContainer", 111103, "render failed", e);
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.f7531a.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.f7531a;
            Context f = f();
            bz.f(cVar2, f, 111103, "render failed: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            this.y.af(false);
            if (!TextUtils.isEmpty(this.B)) {
                com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().h(this.B);
            }
            Z(1002, "renderViewError");
        }
        this.f7531a.af.h = System.currentTimeMillis();
        this.f7531a.af.g = System.currentTimeMillis();
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void m() {
        try {
            d().c("LegoViewContainer", 111115, "LoadFSM, resetDOM");
            this.z.w();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
            if (cVar != null) {
                cVar.cv(16);
            }
            com.xunmeng.pinduoduo.lego.service.h hVar = this.N;
            if (hVar != null) {
                hVar.f();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            ai aiVar = this.x;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.f7531a;
            Context context = NewBaseApplication.getContext();
            aiVar.f(cVar2, context, 111117, "LegoViewContainer resetDOM exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void n(bg bgVar) {
        try {
            d().c("LegoViewContainer", 111114, "LoadFSM, reportBundleInfo");
            if (bgVar != null) {
                this.y.ar(this.B, bgVar.e, bgVar.f7545a, bgVar.b, bgVar.c, bgVar.d, bgVar.k, bgVar.l);
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
                if (cVar != null) {
                    cVar.af.c = bgVar.j;
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            ai aiVar = this.x;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.f7531a;
            Context context = NewBaseApplication.getContext();
            aiVar.f(cVar2, context, 111116, "LegoViewContainer reportBundleInfo exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void o() {
        try {
            d().a("LegoViewContainer", 111104, "LoadFSM, bundleError");
            this.y.A("bundle_error", 1.0f);
            this.y.af(false);
            if (!TextUtils.isEmpty(this.B)) {
                com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().h(this.B);
            }
            Z(1002, "bundleError");
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            ai aiVar = this.x;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
            Context context = NewBaseApplication.getContext();
            aiVar.f(cVar, context, 111104, "LegoViewContainer bundleError exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    public void s() {
        ILegoDebugServiceCore c;
        com.xunmeng.pinduoduo.lego.v8.utils.d d = d();
        d.c("LegoViewContainer", 111116, "dismiss: " + this);
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f7531a;
        if (cVar != null) {
            cVar.cv(7);
            if (this.f7531a.cf() != null && this.f7531a.cf().c != null && (c = com.xunmeng.pinduoduo.lego.v8.e.a.b().c()) != null) {
                com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.f7531a;
                c.g(cVar2, cVar2.cf().c);
            }
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar3 = this.f7531a;
        if (cVar3 != null) {
            cVar3.bT();
        }
        SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> sparseArray = this.I;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        d().c("LegoViewContainer", 111117, "lego v8 container destroy by host");
        ah();
    }

    static {
        com.xunmeng.pinduoduo.lego.util.a.b();
    }

    private LegoV8LoadFSM.a W() {
        return this;
    }

    public Context f() {
        return this.u;
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void p() {
        com.xunmeng.pinduoduo.app_lego.v8.preload.h.c(this);
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void q() {
        com.xunmeng.pinduoduo.app_lego.v8.preload.h.a(this);
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void r() {
        com.xunmeng.pinduoduo.app_lego.v8.preload.h.b(this);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    /* renamed from: t */
    public com.xunmeng.pinduoduo.lego.v8.core.c ab() {
        return this.f7531a;
    }
}
