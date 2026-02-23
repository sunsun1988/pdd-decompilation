package com.xunmeng.pinduoduo.util.page_time;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.aimi.android.common.util.j;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private static g J;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25211a;
    private ConcurrentHashMap<Integer, e> G;
    private List<Integer> H;
    private List<Integer> I;
    private com.xunmeng.pinduoduo.a.b K;
    public boolean b = true;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    class a extends com.xunmeng.pinduoduo.a.b {
        a() {
        }

        @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            g.this.z(activity, bundle);
        }

        @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            g.this.A(activity);
            g.this.B(activity);
            g.this.E(activity);
        }

        @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            g.this.D(activity);
        }

        @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // com.xunmeng.pinduoduo.a.b
        public String e() {
            return "PageTimeRecorder";
        }

        @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    private void L(Map<String, Float> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, f25211a, false, 18194).f1422a) {
            return;
        }
        if (!map.containsKey("parse_time")) {
            Float f = (Float) l.h(map, "end_parse_json");
            Float f2 = (Float) l.h(map, "end_request");
            if (f != null && f2 != null) {
                l.I(map, "parse_time", Float.valueOf(p.d(f) - p.d(f2)));
            }
        }
        if (!map.containsKey("req_res_time")) {
            Float f3 = (Float) l.h(map, "start_response_success");
            Float f4 = (Float) l.h(map, "start_request");
            if (f3 != null && f4 != null) {
                l.I(map, "req_res_time", Float.valueOf(p.d(f3) - p.d(f4)));
            }
        }
    }

    private e M(int i, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f25211a, false, 18218);
        if (c.f1422a) {
            return (e) c.b;
        }
        e eVar = (e) l.g(F(), Integer.valueOf(i));
        if (eVar == null) {
            return null;
        }
        return eVar.r(i2);
    }

    private void N(e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f25211a, false, 18232).f1422a) {
            return;
        }
        if (!eVar.l("unified_router")) {
            eVar.j("unified_router", eVar.d);
        }
        if (!eVar.l("page_create")) {
            eVar.j("page_create", eVar.e);
        }
        if (!eVar.l("page_display")) {
            eVar.j("page_display", eVar.f);
        }
    }

    private void O(final int i, final Map<String, String> map, final Map<String, Float> map2, final Map<String, String> map3, final String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), map, map2, map3, str}, this, f25211a, false, 18235).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Router, "page_time_submit", new Runnable() { // from class: com.xunmeng.pinduoduo.util.page_time.g.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25213a;

            @Override // java.lang.Runnable
            public void run() {
                String str2;
                String str3;
                if (com.android.efix.d.c(new Object[0], this, f25213a, false, 18076).f1422a) {
                    return;
                }
                g.this.p(map);
                StringBuilder sb = new StringBuilder();
                sb.append("submit record ");
                sb.append(i);
                sb.append(" dataMap:");
                Map map4 = map;
                String str4 = com.pushsdk.a.d;
                if (map4 != null) {
                    str2 = map4.toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                sb.append(str2);
                sb.append(" timeMap:");
                Map map5 = map2;
                if (map5 != null) {
                    str3 = map5.toString();
                } else {
                    str3 = com.pushsdk.a.d;
                }
                sb.append(str3);
                sb.append(" tagMap:");
                Map map6 = map3;
                if (map6 != null) {
                    str4 = map6.toString();
                }
                sb.append(str4);
                Logger.logI("Pdd.PageTimeRecorder", sb.toString(), "0");
                Map map7 = map3;
                if (map7 != null && l.M(map7) != 0) {
                    ITracker.cmtKV().A(i, map3, map, map2);
                } else {
                    ITracker.cmtKV().C(i, map, map2);
                }
                if (i == 10003 && map != null && com.xunmeng.pinduoduo.app_apm_page.apm.page.c.a()) {
                    com.xunmeng.pinduoduo.app_apm_page.apm.page.d.d(com.xunmeng.pinduoduo.app_apm_page.apm.page.b.a((String) l.h(map, "pageName")), map2, str);
                }
            }
        });
    }

    private void P(final int i, final Map<String, String> map, final Map<String, Float> map2, final Map<String, String> map3, final String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), map, map2, map3, str}, this, f25211a, false, 18237).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Router, "PageTimeRecorder#customSubmitAsync", new Runnable() { // from class: com.xunmeng.pinduoduo.util.page_time.g.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25214a;

            @Override // java.lang.Runnable
            public void run() {
                String str2;
                String str3;
                if (com.android.efix.d.c(new Object[0], this, f25214a, false, 18084).f1422a) {
                    return;
                }
                g.this.p(map);
                StringBuilder sb = new StringBuilder();
                sb.append("submit record ");
                sb.append(i);
                sb.append(" dataMap:");
                Map map4 = map;
                String str4 = com.pushsdk.a.d;
                if (map4 != null) {
                    str2 = map4.toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                sb.append(str2);
                sb.append(" timeMap:");
                Map map5 = map2;
                if (map5 != null) {
                    str3 = map5.toString();
                } else {
                    str3 = com.pushsdk.a.d;
                }
                sb.append(str3);
                sb.append(" tagMap:");
                Map map6 = map3;
                if (map6 != null) {
                    str4 = map6.toString();
                }
                sb.append(str4);
                Logger.logI("Pdd.PageTimeRecorder", sb.toString(), "0");
                Map map7 = map3;
                if (map7 != null && l.M(map7) != 0) {
                    ITracker.cmtKV().A(i, map3, map, map2);
                } else {
                    ITracker.cmtKV().C(i, map, map2);
                }
                if (map != null && com.xunmeng.pinduoduo.app_apm_page.apm.page.c.a()) {
                    com.xunmeng.pinduoduo.app_apm_page.apm.page.d.d(com.xunmeng.pinduoduo.app_apm_page.apm.page.b.a((String) l.h(map, "pageName")), map2, str);
                }
            }
        });
    }

    private boolean Q(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25211a, false, 18254);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return S().contains(Integer.valueOf(i));
    }

    private List<Integer> R() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25211a, false, 18257);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.H == null) {
            this.H = new CopyOnWriteArrayList();
        }
        return this.H;
    }

    private List<Integer> S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25211a, false, 18258);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.I == null) {
            this.I = new CopyOnWriteArrayList();
        }
        return this.I;
    }

    public static g c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25211a, true, 18129);
        if (c.f1422a) {
            return (g) c.b;
        }
        if (J == null) {
            synchronized (g.class) {
                if (J == null) {
                    J = new g();
                }
            }
        }
        return J;
    }

    public static d d(Activity activity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{activity}, null, f25211a, true, 18133);
        if (c.f1422a) {
            return (d) c.b;
        }
        int i = -1;
        if (activity != null) {
            i = l.q(activity);
        }
        e eVar = (e) l.g(c().F(), Integer.valueOf(i));
        if (eVar == null) {
            eVar = new e();
            eVar.f25209a = i;
            c().F().putIfAbsent(Integer.valueOf(i), eVar);
        }
        if (eVar.g == null) {
            eVar.g = new d(activity);
        }
        return eVar.g;
    }

    public static com.xunmeng.pinduoduo.util.page_time.a e(Fragment fragment) {
        FragmentActivity activity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment}, null, f25211a, true, 18138);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.util.page_time.a) c.b;
        }
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            int q = l.q(activity);
            int hashCode = fragment.hashCode();
            e eVar = (e) l.g(c().F(), Integer.valueOf(q));
            if (eVar == null) {
                eVar = new e();
                eVar.f25209a = q;
                c().F().putIfAbsent(Integer.valueOf(q), eVar);
            }
            e r = eVar.r(hashCode);
            if (r.h == null) {
                r.h = new com.xunmeng.pinduoduo.util.page_time.a(fragment);
            }
            return r.h;
        }
        return new com.xunmeng.pinduoduo.util.page_time.a(fragment);
    }

    public void A(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, f25211a, false, 18247).f1422a) {
            return;
        }
        F().remove(Integer.valueOf(l.q(activity)));
    }

    public void B(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, f25211a, false, 18248).f1422a) {
            return;
        }
        R().remove(Integer.valueOf(l.q(activity)));
    }

    public boolean C(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25211a, false, 18249);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return R().contains(Integer.valueOf(i));
    }

    public void D(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, f25211a, false, 18251).f1422a) {
            return;
        }
        S().add(Integer.valueOf(l.q(activity)));
    }

    public void E(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, f25211a, false, 18252).f1422a) {
            return;
        }
        S().remove(Integer.valueOf(l.q(activity)));
    }

    public ConcurrentHashMap<Integer, e> F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25211a, false, 18255);
        if (c.f1422a) {
            return (ConcurrentHashMap) c.b;
        }
        if (this.G == null) {
            this.G = new ConcurrentHashMap<>();
        }
        return this.G;
    }

    public void f(Activity activity) {
        if (!com.android.efix.d.c(new Object[]{activity}, this, f25211a, false, 18143).f1422a && activity != null) {
            int q = l.q(activity);
            F().remove(Integer.valueOf(q));
            e eVar = new e();
            eVar.f25209a = q;
            l.J(F(), Integer.valueOf(q), eVar);
        }
    }

    public com.xunmeng.pinduoduo.a.b g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25211a, false, 18153);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.a.b) c.b;
        }
        if (this.K == null) {
            this.K = new a();
        }
        return this.K;
    }

    public void h(Activity activity) {
        Window window;
        final View peekDecorView;
        if (com.android.efix.d.c(new Object[]{activity}, this, f25211a, false, 18155).f1422a || activity == null || (window = activity.getWindow()) == null || (peekDecorView = window.peekDecorView()) == null) {
            return;
        }
        final int q = l.q(activity);
        peekDecorView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.util.page_time.g.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                e eVar = (e) l.g(g.this.F(), Integer.valueOf(q));
                if (eVar != null) {
                    eVar.f = SystemClock.elapsedRealtime();
                }
                peekDecorView.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(int i, String str, long j) {
        e eVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), str, new Long(j)}, this, f25211a, false, 18157).f1422a && (eVar = (e) l.g(F(), Integer.valueOf(i))) != null && !TextUtils.isEmpty(str) && eVar.l(str)) {
            eVar.j(str, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f25211a, false, 18164).f1422a) {
            return;
        }
        k(i, str, SystemClock.elapsedRealtime());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(int i, String str, long j) {
        e eVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), str, new Long(j)}, this, f25211a, false, 18168).f1422a && (eVar = (e) l.g(F(), Integer.valueOf(i))) != null && !TextUtils.isEmpty(str) && !eVar.l(str)) {
            eVar.j(str, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(int i, String str, String str2) {
        e eVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), str, str2}, this, f25211a, false, 18171).f1422a && (eVar = (e) l.g(F(), Integer.valueOf(i))) != null && !TextUtils.isEmpty(str) && !eVar.n(str) && str2 != null) {
            eVar.i(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(int i, String str, long j) {
        e eVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), str, new Long(j)}, this, f25211a, false, 18184).f1422a && (eVar = (e) l.g(F(), Integer.valueOf(i))) != null && !TextUtils.isEmpty(str) && !eVar.p().containsKey(str)) {
            eVar.k(str, (float) j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i, String str) {
        e eVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f25211a, false, 18186).f1422a && (eVar = (e) l.g(F(), Integer.valueOf(i))) != null && !TextUtils.isEmpty(str)) {
            eVar.c = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(int i, int i2, Map<String, String> map) {
        e eVar;
        String str;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), map}, this, f25211a, false, 18189).f1422a && this.b && !C(i2) && !Q(i2) && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(i2) && (eVar = (e) l.g(F(), Integer.valueOf(i2))) != null && eVar.d > 0) {
            N(eVar);
            Map<String, Float> q = eVar.q();
            Float f = (Float) l.h(q, "page_create");
            if (l.h(q, "page_create") != null && f != null && p.d(f) < 30000.0f) {
                if (AbTest.instance().isFlowControl("ab_page_time_record_5750", true)) {
                    q.putAll(eVar.p());
                    L(q);
                }
                R().add(Integer.valueOf(i2));
                Map<String, String> o = eVar.o();
                if (com.aimi.android.common.build.a.p) {
                    str = "1";
                } else {
                    str = "0";
                }
                l.I(o, "is_patch_apk", str);
                O(i, eVar.o(), q, map, eVar.c);
            }
        }
    }

    public void p(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, f25211a, false, 18198).f1422a) {
            return;
        }
        String b = j.b(NewBaseApplication.getContext());
        if (!TextUtils.isEmpty(b)) {
            l.I(map, "net", b);
        }
        l.I(map, "network", Integer.toString(j.q()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long q(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25211a, false, 18202);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        e eVar = (e) l.g(F(), Integer.valueOf(i));
        if (eVar != null) {
            return eVar.d;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long r(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25211a, false, 18203);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        e eVar = (e) l.g(F(), Integer.valueOf(i));
        if (eVar != null) {
            return eVar.e;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long s(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25211a, false, 18206);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        e eVar = (e) l.g(F(), Integer.valueOf(i));
        if (eVar != null) {
            return eVar.f;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long t(int i, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f25211a, false, 18208);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        e eVar = (e) l.g(F(), Integer.valueOf(i));
        if (eVar != null) {
            return eVar.m(str);
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(int i, int i2, String str, long j) {
        e M;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), str, new Long(j)}, this, f25211a, false, 18212).f1422a && (M = M(i, i2)) != null && !TextUtils.isEmpty(str) && !M.l(str)) {
            M.j(str, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i, int i2, String str, float f) {
        e M;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), str, new Float(f)}, this, f25211a, false, 18214).f1422a && (M = M(i, i2)) != null && !TextUtils.isEmpty(str)) {
            M.k(str, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(int i, int i2, String str, String str2) {
        e M;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), str, str2}, this, f25211a, false, 18216).f1422a && (M = M(i, i2)) != null && !TextUtils.isEmpty(str) && str2 != null) {
            M.i(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(int i, int i2, int i3, Map<String, String> map) {
        e M;
        String str;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), map}, this, f25211a, false, 18220).f1422a && this.b && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(i2) && (M = M(i2, i3)) != null) {
            N(M);
            Map<String, Float> q = M.q();
            q.putAll(M.p());
            if (l.M(q) > 0) {
                Map<String, String> o = M.o();
                if (com.aimi.android.common.build.a.p) {
                    str = "1";
                } else {
                    str = "0";
                }
                l.I(o, "is_patch_apk", str);
                O(i, M.o(), q, map, M.c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(int i, int i2, Map<String, String> map) {
        e eVar;
        String str;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), map}, this, f25211a, false, 18224).f1422a && this.b && !Q(i2) && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(i2) && (eVar = (e) l.g(F(), Integer.valueOf(i2))) != null && eVar.d > 0) {
            N(eVar);
            Map<String, Float> q = eVar.q();
            Float f = (Float) l.h(q, "page_create");
            if (l.h(q, "page_create") != null && f != null && p.d(f) < 30000.0f) {
                if (AbTest.instance().isFlowControl("ab_page_time_record_5750", true)) {
                    q.putAll(eVar.p());
                    L(q);
                }
                Map<String, String> o = eVar.o();
                if (com.aimi.android.common.build.a.p) {
                    str = "1";
                } else {
                    str = "0";
                }
                l.I(o, "is_patch_apk", str);
                P(i, eVar.o(), q, map, eVar.c);
            }
        }
    }

    public void z(Activity activity, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{activity, bundle}, this, f25211a, false, 18242).f1422a || bundle != null) {
            return;
        }
        Intent intent = null;
        try {
            intent = activity.getIntent();
        } catch (Exception unused) {
        }
        if (intent == null || activity.getWindow() == null) {
            return;
        }
        try {
            long longExtra = intent.getLongExtra("router_time", 0L);
            if (longExtra > 0) {
                int hashCode = activity.hashCode();
                e eVar = new e();
                eVar.f25209a = hashCode;
                eVar.d = longExtra;
                eVar.e = SystemClock.elapsedRealtime();
                F().put(Integer.valueOf(hashCode), eVar);
            }
        } catch (Throwable th) {
            Logger.w("Pdd.PageTimeRecorder", th);
        }
    }
}
