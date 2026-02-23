package com.xunmeng.pinduoduo.popup;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.view.ViewGroup;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.popup.local.NativePopupData;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    private static volatile a R;
    private static Class<? extends a> S;
    private static volatile com.xunmeng.pinduoduo.popup.j.a T;
    private static volatile com.xunmeng.pinduoduo.popup.interfaces.a U;
    private static volatile com.xunmeng.pinduoduo.popup.base.a.a V;
    private static volatile com.xunmeng.pinduoduo.popup.o.a W;
    private static volatile m X;
    private static volatile com.xunmeng.pinduoduo.popup.f.a Y;
    private static volatile com.xunmeng.pinduoduo.popup.e.a Z;
    private static volatile com.xunmeng.pinduoduo.popup.t.i aa;
    private static volatile com.xunmeng.pinduoduo.popup.t.k ab;
    private static volatile com.xunmeng.pinduoduo.popup.local.b ac;
    private static volatile com.xunmeng.pinduoduo.popup.s.d ad;
    private static volatile com.xunmeng.pinduoduo.popup.network.a ae;
    private static volatile com.xunmeng.pinduoduo.popup.a.a af;
    private static volatile com.xunmeng.pinduoduo.popup.u.m ag;
    private static volatile com.xunmeng.pinduoduo.popup.page.a.a ah;
    private static volatile com.xunmeng.pinduoduo.popup.t.j ai;
    private static volatile com.xunmeng.pinduoduo.popup.t.d aj;
    private static volatile com.xunmeng.pinduoduo.popup.t.a ak;
    private static volatile com.xunmeng.pinduoduo.popup.n.a al;
    private static volatile com.xunmeng.pinduoduo.popup.l.a am;
    private static volatile com.xunmeng.pinduoduo.popup.container.n an;
    private static volatile com.xunmeng.pinduoduo.popup.r.d ao;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract com.xunmeng.pinduoduo.popup.j.a a();

        public abstract com.xunmeng.pinduoduo.popup.interfaces.a b();

        public abstract com.xunmeng.pinduoduo.popup.base.a.a c();

        public abstract com.xunmeng.pinduoduo.popup.o.a d();

        public abstract m e();

        public abstract com.xunmeng.pinduoduo.popup.f.a f();

        public abstract com.xunmeng.pinduoduo.popup.e.a g();

        public abstract com.xunmeng.pinduoduo.popup.t.i h();

        public abstract com.xunmeng.pinduoduo.popup.t.k i();

        public abstract com.xunmeng.pinduoduo.popup.local.b j();

        public abstract com.xunmeng.pinduoduo.popup.s.d k();

        public abstract com.xunmeng.pinduoduo.popup.network.a l();

        public abstract com.xunmeng.pinduoduo.popup.a.a m();

        public abstract com.xunmeng.pinduoduo.popup.u.m n();

        public abstract com.xunmeng.pinduoduo.popup.page.a.a o();

        public abstract com.xunmeng.pinduoduo.popup.t.j p();

        public abstract com.xunmeng.pinduoduo.popup.t.d q();

        public abstract com.xunmeng.pinduoduo.popup.t.a r();

        public abstract com.xunmeng.pinduoduo.popup.highlayer.a.b s();

        public abstract com.xunmeng.pinduoduo.popup.n.a t();

        public abstract com.xunmeng.pinduoduo.popup.l.a u();

        public abstract com.xunmeng.pinduoduo.popup.container.n v();

        public abstract com.xunmeng.pinduoduo.popup.r.d w();
    }

    @Deprecated
    public static synchronized void A(Activity activity, PopupData popupData, ICommonCallBack<JSONObject> iCommonCallBack) {
        synchronized (j.class) {
            f().d(activity, popupData, iCommonCallBack);
        }
    }

    @Deprecated
    public static synchronized com.xunmeng.pinduoduo.popup.k.a B(Activity activity, com.xunmeng.pinduoduo.popup.local.a aVar) {
        com.xunmeng.pinduoduo.popup.k.a d;
        synchronized (j.class) {
            d = k().d(activity, aVar);
        }
        return d;
    }

    @Deprecated
    public static synchronized com.xunmeng.pinduoduo.popup.highlayer.a C(Activity activity, HighLayerData highLayerData) {
        com.xunmeng.pinduoduo.popup.highlayer.a a2;
        synchronized (j.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074q3\u0005\u0007%s", "0", highLayerData.getUrl());
            a2 = k().a(activity, highLayerData);
        }
        return a2;
    }

    @Deprecated
    public static synchronized com.xunmeng.pinduoduo.popup.highlayer.a D(Fragment fragment, HighLayerData highLayerData) {
        com.xunmeng.pinduoduo.popup.highlayer.a b;
        synchronized (j.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074q3\u0005\u0007%s", "0", highLayerData.getUrl());
            b = k().b(fragment, highLayerData);
        }
        return b;
    }

    @Deprecated
    public static synchronized com.xunmeng.pinduoduo.popup.highlayer.a E(Activity activity, ViewGroup viewGroup, FragmentManager fragmentManager, HighLayerData highLayerData) {
        com.xunmeng.pinduoduo.popup.highlayer.a c;
        synchronized (j.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074q3\u0005\u0007%s", "0", highLayerData.getUrl());
            c = k().c(activity, viewGroup, fragmentManager, highLayerData);
        }
        return c;
    }

    public static void I(final String str) {
        if (com.aimi.android.common.build.a.f883a) {
            com.xunmeng.pinduoduo.operation.a.b.d("UniPopup#showAlert", new Runnable(str) { // from class: com.xunmeng.pinduoduo.popup.k

                /* renamed from: a  reason: collision with root package name */
                private final String f19449a;

                @Override // java.lang.Runnable
                public void run() {
                    j.w().b("alert_debug.html").c("alert_in_debug").e(new com.xunmeng.pinduoduo.m.a().a(PayChannel.IconContentVO.TYPE_TEXT, this.f19449a).f()).l().z(NewBaseApplication.c());
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19449a = str;
                }
            });
        }
    }

    public static void J(final String str, final String str2) {
        if (com.aimi.android.common.build.a.f883a) {
            com.xunmeng.pinduoduo.operation.a.b.d("UniPopup#showAlert", new Runnable(str2, str) { // from class: com.xunmeng.pinduoduo.popup.l

                /* renamed from: a  reason: collision with root package name */
                private final String f19450a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    j.w().b("alert_debug.html").c("alert_in_debug").e(new com.xunmeng.pinduoduo.m.a().a(PayChannel.IconContentVO.TYPE_TEXT, this.f19450a).a("title", this.b).f()).l().z(NewBaseApplication.c());
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19450a = str2;
                    this.b = str;
                }
            });
        }
    }

    public static com.xunmeng.pinduoduo.popup.container.c K(Activity activity) {
        if (activity == null) {
            com.xunmeng.pinduoduo.popup.base.f.c("UniPopup", "activity is null");
            return null;
        }
        return v().c(activity);
    }

    public static com.xunmeng.pinduoduo.popup.container.c L(Activity activity, String str) {
        if (activity == null) {
            com.xunmeng.pinduoduo.popup.base.f.c("UniPopup", "activity is null");
            return null;
        }
        return v().d(activity, str);
    }

    public static com.xunmeng.pinduoduo.popup.container.a N(Activity activity, String str, int[] iArr) {
        if (activity != null && str != null) {
            UniPopupContainer d = v().d(activity, str);
            com.xunmeng.pinduoduo.popup.container.a aVar = new com.xunmeng.pinduoduo.popup.container.a(d, iArr);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qR\u0005\u0007%s", "0", str);
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.b());
            while (V2.hasNext()) {
                d.e((com.xunmeng.pinduoduo.popup.container.l) V2.next());
            }
            com.xunmeng.pinduoduo.popup.r.a.b(str);
            return aVar;
        }
        com.xunmeng.pinduoduo.popup.base.f.c("UniPopup", "activity or pageSn is null");
        return null;
    }

    public static void O(com.xunmeng.pinduoduo.popup.container.a aVar) {
        if (aVar == null) {
            return;
        }
        UniPopupContainer a2 = aVar.a();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074qS\u0005\u0007%s", "0", a2.getPageSn());
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.b());
        while (V2.hasNext()) {
            a2.f((com.xunmeng.pinduoduo.popup.container.l) V2.next());
        }
        com.xunmeng.pinduoduo.popup.r.a.c(a2.getPageSn());
    }

    public static a a() {
        if (R == null) {
            synchronized (a.class) {
                if (R == null) {
                    Class<? extends a> cls = S;
                    if (cls != null) {
                        try {
                            R = cls.newInstance();
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074pv", "0");
                        } catch (Exception e) {
                            Logger.e("UniPopup", "error when instance UniPopup.creator", e);
                            throw new RuntimeException(e);
                        }
                    } else {
                        throw new RuntimeException("empty UniPopup#creatorClazz");
                    }
                }
            }
        }
        return R;
    }

    private static void ap() {
        S = com.xunmeng.pinduoduo.popup.m.a.class;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.j.a b() {
        com.xunmeng.pinduoduo.popup.j.a aVar;
        synchronized (j.class) {
            if (T == null) {
                T = a().a();
            }
            aVar = T;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.interfaces.a c() {
        com.xunmeng.pinduoduo.popup.interfaces.a aVar;
        synchronized (j.class) {
            if (U == null) {
                U = a().b();
            }
            aVar = U;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.base.a.a d() {
        com.xunmeng.pinduoduo.popup.base.a.a aVar;
        synchronized (j.class) {
            if (V == null) {
                V = a().c();
            }
            aVar = V;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.o.a e() {
        com.xunmeng.pinduoduo.popup.o.a aVar;
        synchronized (j.class) {
            if (W == null) {
                W = a().d();
            }
            aVar = W;
        }
        return aVar;
    }

    public static synchronized m f() {
        m mVar;
        synchronized (j.class) {
            if (X == null) {
                X = a().e();
            }
            mVar = X;
        }
        return mVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.f.a g() {
        com.xunmeng.pinduoduo.popup.f.a aVar;
        synchronized (j.class) {
            if (Y == null) {
                Y = a().f();
            }
            aVar = Y;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.e.a h() {
        com.xunmeng.pinduoduo.popup.e.a aVar;
        synchronized (j.class) {
            if (Z == null) {
                Z = a().g();
            }
            aVar = Z;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.t.i i() {
        com.xunmeng.pinduoduo.popup.t.i iVar;
        synchronized (j.class) {
            if (aa == null) {
                aa = a().h();
            }
            iVar = aa;
        }
        return iVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.t.k j() {
        com.xunmeng.pinduoduo.popup.t.k kVar;
        synchronized (j.class) {
            if (ab == null) {
                ab = a().i();
            }
            kVar = ab;
        }
        return kVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.local.b k() {
        com.xunmeng.pinduoduo.popup.local.b bVar;
        synchronized (j.class) {
            if (ac == null) {
                ac = a().j();
            }
            bVar = ac;
        }
        return bVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.s.d l() {
        com.xunmeng.pinduoduo.popup.s.d dVar;
        synchronized (j.class) {
            if (ad == null) {
                ad = a().k();
            }
            dVar = ad;
        }
        return dVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.network.a m() {
        com.xunmeng.pinduoduo.popup.network.a aVar;
        synchronized (j.class) {
            if (ae == null) {
                ae = a().l();
            }
            aVar = ae;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.a.a n() {
        com.xunmeng.pinduoduo.popup.a.a aVar;
        synchronized (j.class) {
            if (af == null) {
                af = a().m();
            }
            aVar = af;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.u.m o() {
        com.xunmeng.pinduoduo.popup.u.m mVar;
        synchronized (j.class) {
            if (ag == null) {
                ag = a().n();
            }
            mVar = ag;
        }
        return mVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.page.a.a p() {
        com.xunmeng.pinduoduo.popup.page.a.a aVar;
        synchronized (j.class) {
            if (ah == null) {
                ah = a().o();
            }
            aVar = ah;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.l.a q() {
        com.xunmeng.pinduoduo.popup.l.a aVar;
        synchronized (j.class) {
            if (am == null) {
                am = a().u();
            }
            aVar = am;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.t.j r() {
        com.xunmeng.pinduoduo.popup.t.j jVar;
        synchronized (j.class) {
            if (ai == null) {
                ai = a().p();
            }
            jVar = ai;
        }
        return jVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.t.d s() {
        com.xunmeng.pinduoduo.popup.t.d dVar;
        synchronized (j.class) {
            if (aj == null) {
                aj = a().q();
            }
            dVar = aj;
        }
        return dVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.t.a t() {
        com.xunmeng.pinduoduo.popup.t.a aVar;
        synchronized (j.class) {
            if (ak == null) {
                ak = a().r();
            }
            aVar = ak;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.n.a u() {
        com.xunmeng.pinduoduo.popup.n.a aVar;
        synchronized (j.class) {
            if (al == null) {
                al = a().t();
            }
            aVar = al;
        }
        return aVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.container.n v() {
        com.xunmeng.pinduoduo.popup.container.n nVar;
        synchronized (j.class) {
            if (an == null) {
                an = a().v();
            }
            nVar = an;
        }
        return nVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.r.d x() {
        com.xunmeng.pinduoduo.popup.r.d dVar;
        synchronized (j.class) {
            if (ao == null) {
                ao = a().w();
            }
            dVar = ao;
        }
        return dVar;
    }

    public static synchronized com.xunmeng.pinduoduo.popup.v.a y(Activity activity, Class<? extends com.xunmeng.pinduoduo.popup.template.app.a> cls, NativePopupData nativePopupData) {
        com.xunmeng.pinduoduo.popup.v.a e;
        synchronized (j.class) {
            e = k().e(activity, cls, nativePopupData);
        }
        return e;
    }

    @Deprecated
    public static synchronized void z(Activity activity, PopupData popupData) {
        synchronized (j.class) {
            f().d(activity, popupData, null);
        }
    }

    @Deprecated
    public static boolean F(Fragment fragment, com.xunmeng.pinduoduo.popup.template.base.g gVar) {
        return c().n(fragment, gVar);
    }

    @Deprecated
    public static void G(Fragment fragment) {
        c().o(fragment);
    }

    @Deprecated
    public static List<PopupInfoModel> H(Fragment fragment) {
        return c().m(fragment);
    }

    public static List<com.xunmeng.pinduoduo.popup.container.b> M() {
        Activity c = com.xunmeng.pinduoduo.aa.a.a().c();
        if (c == null) {
            return new ArrayList();
        }
        return v().e(c, com.xunmeng.pinduoduo.popup.u.f.a(c));
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a.b w() {
        return a().s();
    }

    static {
        ap();
    }
}
