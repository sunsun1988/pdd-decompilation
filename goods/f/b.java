package com.xunmeng.pinduoduo.goods.f;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.f.a.h;
import com.xunmeng.pinduoduo.goods.f.a.i;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15845a;
    private static final List<com.xunmeng.pinduoduo.goods.f.a.b> o = Arrays.asList(new h());
    private static final List<com.xunmeng.pinduoduo.goods.f.a.b> p = Arrays.asList(new h(), new com.xunmeng.pinduoduo.goods.f.a.e(2), new com.xunmeng.pinduoduo.goods.f.a.f(2));
    private static final List<com.xunmeng.pinduoduo.goods.f.a.b> q = Arrays.asList(new com.xunmeng.pinduoduo.goods.f.a.a(), new i(), new com.xunmeng.pinduoduo.goods.f.a.d(), new com.xunmeng.pinduoduo.goods.f.a.g(), new com.xunmeng.pinduoduo.goods.f.a.c());
    public final f b;
    private final Map<String, View> r = new ConcurrentHashMap();
    private final Map<String, List<View>> s = new ConcurrentHashMap();
    private int t;
    private int u;

    public static com.xunmeng.pinduoduo.goods.f.a.b k(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f15845a, true, 7244);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.f.a.b) c.b;
        }
        List<com.xunmeng.pinduoduo.goods.f.a.b> list = o;
        if (j.cE()) {
            list = p;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.goods.f.a.b bVar = (com.xunmeng.pinduoduo.goods.f.a.b) V.next();
            if (l.R(str, bVar.g())) {
                return bVar;
            }
        }
        Iterator V2 = l.V(q);
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.goods.f.a.b bVar2 = (com.xunmeng.pinduoduo.goods.f.a.b) V2.next();
            if (l.R(str, bVar2.g())) {
                return bVar2;
            }
        }
        return null;
    }

    private void v(Context context, List<com.xunmeng.pinduoduo.goods.f.a.b> list) {
        if (com.android.efix.d.c(new Object[]{context, list}, this, f15845a, false, 7227).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.f.c.a aVar = new com.xunmeng.pinduoduo.goods.f.c.a(context);
        if (com.xunmeng.pinduoduo.goods.g.a.b() == 2) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                w(aVar, (com.xunmeng.pinduoduo.goods.f.a.b) V.next());
            }
        }
    }

    private void w(LayoutInflater layoutInflater, com.xunmeng.pinduoduo.goods.f.a.b bVar) {
        View view;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{layoutInflater, bVar}, this, f15845a, false, 7230).f1422a) {
            return;
        }
        String g = bVar.g();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        View view2 = null;
        if (j.cE() && bVar.f > 1 && bVar.f < 10) {
            int i2 = bVar.f;
            List arrayList = new ArrayList();
            if (this.s.containsKey(g)) {
                arrayList = (List) l.h(this.s, g);
            }
            while (i < i2) {
                i++;
                try {
                    view = bVar.h(layoutInflater);
                } catch (Throwable th) {
                    String str = "Preload view failure, resName=" + g + ", th=" + th;
                    Logger.logE("GoodsDetail.CreateViewManager", str, "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.a(60599, "create_view_error", str);
                    view = null;
                }
                if (view != null && arrayList != null) {
                    arrayList.add(view);
                }
            }
            l.I(this.s, g, arrayList);
            return;
        }
        try {
            view2 = bVar.h(layoutInflater);
        } catch (Throwable th2) {
            String str2 = "Preload view failure, resName=" + g + ", th=" + th2;
            Logger.logE("GoodsDetail.CreateViewManager", str2, "0");
            com.xunmeng.pinduoduo.goods.m.a.c.a(60599, "create_view_error", str2);
        }
        if (view2 != null) {
            g(g, view2);
            this.b.b(g, elapsedRealtime, SystemClock.elapsedRealtime() - elapsedRealtime);
            Logger.logI("GoodsDetail.CreateViewManager", "Preload view successfully, resName=" + g, "0");
        }
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f15845a, false, 7213).f1422a) {
            return;
        }
        this.t++;
        if (j.cE()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CreateViewManager#onPreload", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.f.c

                /* renamed from: a  reason: collision with root package name */
                private final b f15846a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15846a.n();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15846a = this;
                }
            });
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CreateViewManager#onPreload", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.f.d

                /* renamed from: a  reason: collision with root package name */
                private final b f15848a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15848a.m();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15848a = this;
                }
            });
        }
    }

    public void d(final Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f15845a, false, 7217).f1422a) {
            return;
        }
        if (j.D()) {
            context = NewBaseApplication.getContext();
        }
        this.t++;
        ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "CreateViewManager#onAttach", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.goods.f.e

            /* renamed from: a  reason: collision with root package name */
            private final b f15849a;
            private final Context b;

            @Override // java.lang.Runnable
            public void run() {
                this.f15849a.l(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15849a = this;
                this.b = context;
            }
        });
    }

    public void e() {
        if (com.android.efix.d.c(new Object[0], this, f15845a, false, 7221).f1422a) {
            return;
        }
        this.t++;
        this.b.a();
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f15845a, false, 7224).f1422a) {
            return;
        }
        this.t++;
        i();
        a.c();
    }

    public void g(String str, View view) {
        if (com.android.efix.d.c(new Object[]{str, view}, this, f15845a, false, 7236).f1422a) {
            return;
        }
        l.I(this.r, str, view);
        this.u++;
    }

    public View h(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f15845a, false, 7238);
        if (c.f1422a) {
            return (View) c.b;
        }
        return this.r.remove(str);
    }

    public void i() {
        View remove;
        if (!com.android.efix.d.c(new Object[0], this, f15845a, false, 7240).f1422a && j.C() && (remove = this.r.remove("goods_detail_fragment_product_detail_v2")) != null) {
            com.xunmeng.pinduoduo.goods.f.b.d.a().b("goods_detail_fragment_product_detail_v2", remove);
        }
    }

    public View j(com.xunmeng.pinduoduo.goods.f.a.b bVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View view;
        List list;
        int i = 1;
        int i2 = 2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, layoutInflater, viewGroup}, this, f15845a, false, 7241);
        if (c.f1422a) {
            return (View) c.b;
        }
        String g = bVar.g();
        Context context = layoutInflater.getContext();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        View view2 = null;
        if (j.C()) {
            view = com.xunmeng.pinduoduo.goods.f.b.d.a().c(g);
        } else {
            view = null;
        }
        if (view == null) {
            view = h(g);
            i2 = 0;
        } else {
            Logger.logI("GoodsDetail.CreateViewManager", "Succeed in getting scrapped result, resName=" + g, "0");
        }
        if (view == null && this.s.containsKey(g) && (list = (List) l.h(this.s, g)) != null && l.u(list) > 0 && (view = (View) list.remove(l.u(list) - 1)) != null) {
            Logger.logI("GoodsDetail.CreateViewManager", "Succeed in getting view from ListMap, resName=" + g, "0");
            i2 = 3;
        }
        if (view != null && context != view.getContext()) {
            try {
                com.xunmeng.pinduoduo.goods.f.b.a.d(view, context);
            } catch (Exception e) {
                Logger.logE("GoodsDetail.CreateViewManager", "reflectContext fail with " + e, "0");
                com.xunmeng.pinduoduo.goods.m.a.c.a(60599, "create_view_error", g + " reflect context failed, " + e);
            }
        }
        view2 = view;
        if (view2 == null) {
            view2 = bVar.i(layoutInflater, viewGroup);
            Logger.logI("GoodsDetail.CreateViewManager", "Fail to get preload result, resName=" + g, "0");
            i = 0;
        } else if (i2 == 0) {
            Logger.logI("GoodsDetail.CreateViewManager", "Succeed in getting preload result, resName=" + g, "0");
        } else {
            i = i2;
        }
        this.b.c(g, i, elapsedRealtime, SystemClock.elapsedRealtime() - elapsedRealtime);
        return view2;
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15845a, false, 7242);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "CreateViewManager{mState=" + this.t + ", mPreloadedNum=" + this.u + ", mWastingNum=" + l.M(this.r) + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Context context) {
        v(context, q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(long j) {
        this.b = new f(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m() {
        v(NewBaseApplication.getContext(), o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n() {
        v(NewBaseApplication.getContext(), p);
    }
}
