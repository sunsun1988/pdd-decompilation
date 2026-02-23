package com.xunmeng.pinduoduo.app_lego.v8;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_common_subjects.event.ActivityElementConfig;
import com.xunmeng.pinduoduo.app_common_subjects.event.EventOverflowHolder;
import com.xunmeng.pinduoduo.app_lego.IDevService;
import com.xunmeng.pinduoduo.app_lego.v8.d;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoPreloadListenerV8;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM;
import com.xunmeng.pinduoduo.app_lego.v8.preload.bg;
import com.xunmeng.pinduoduo.app_lego.v8.preload.bh;
import com.xunmeng.pinduoduo.app_lego.v8.preload.bq;
import com.xunmeng.pinduoduo.app_lego.v8.preload.cc;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.base.track.EpvTracker;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import com.xunmeng.pinduoduo.lego.service.ILegoPageService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.component.am;
import com.xunmeng.pinduoduo.lego.v8.core.af;
import com.xunmeng.pinduoduo.lego.v8.core.ai;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView;
import com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView;
import com.xunmeng.pinduoduo.lego.v8.view.LegoTitleBarView;
import com.xunmeng.pinduoduo.m2.core.at;
import com.xunmeng.pinduoduo.m2.m2function.m;
import com.xunmeng.pinduoduo.m2.m2function.o;
import com.xunmeng.pinduoduo.m2.m2function.u;
import com.xunmeng.pinduoduo.m2.m2function.w;
import com.xunmeng.pinduoduo.m2.m2function.y;
import com.xunmeng.pinduoduo.m2.m2function.z;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateViewEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnHiddenChangedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPauseEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnStartEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnStopEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnUserVisibleHintEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnViewCreatedEvent;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ae;
import com.xunmeng.pinduoduo.web.meepo.event.OnBackPressEvent;
import com.xunmeng.pinduoduo.web.meepo.event.OnReceivedBackPayloadEvent;
import com.xunmeng.pinduoduo.widget.p;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.lego.c_m2.VMState;

/* compiled from: Pdd */
@ManualPV(mask = true)
/* loaded from: classes3.dex */
public class LegoV8ContainerFragment extends PDDTabChildFragment implements LegoV8LoadFSM.a, MessageReceiver, com.xunmeng.pinduoduo.interfaces.l, com.xunmeng.pinduoduo.lego.service.a.a, com.xunmeng.pinduoduo.lego.service.e, LegoTitleBarView.a, com.xunmeng.pinduoduo.lego.view.b, p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7515a;
    private static final String[] bv = {"lego_type", "lego_minversion", "lego_ssr_api"};
    public static boolean d;
    private String aA;
    private int aC;
    private String aD;
    private LegoTitleBarView aE;
    private JSONObject aF;
    private boolean aI;
    private View aJ;
    private com.xunmeng.pinduoduo.app_lego.d aK;
    private IDevService aL;
    private String aM;
    private com.xunmeng.pinduoduo.app_lego.a aN;
    private String aO;
    private JSONObject aP;
    private String aQ;
    private String aR;
    private SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> aT;
    private JSONObject aV;
    private boolean aX;
    private com.xunmeng.pinduoduo.lego.service.a.b aZ;
    private j at;
    private InternalLegoView au;
    private h av;
    private k aw;
    private boolean ax;
    private String ay;
    private String az;
    Map<String, Object> b;
    private WeakReference<bq> bB;
    private com.xunmeng.pinduoduo.lego.service.h bM;
    private com.xunmeng.pinduoduo.lego.service.g bN;
    private int bO;
    private int bP;
    private String bQ;
    private String bR;
    private boolean ba;
    private String bb;
    private com.xunmeng.pinduoduo.lego.v8.utils.d bc;
    private int bd;
    private JSONObject be;
    private com.aimi.android.common.interfaces.c bf;
    private Map<String, Object> bg;
    private com.xunmeng.pinduoduo.lego.service.b bh;
    private String bi;
    private d bl;
    private String bm;
    private JSONObject bn;
    private com.xunmeng.pinduoduo.lego.v8.d.c bo;
    private Runnable bp;
    private boolean bq;
    private String br;
    com.xunmeng.pinduoduo.lego.v8.core.c c;
    private boolean aB = false;
    private boolean aG = false;
    private boolean aH = false;
    @EventTrackInfo(key = "page_name", value = com.pushsdk.a.d)
    private String pageName = com.pushsdk.a.d;
    @EventTrackInfo(key = "page_sn", value = com.pushsdk.a.d)
    private String pageSn = com.pushsdk.a.d;
    private SparseArray<com.xunmeng.pinduoduo.lego.service.a> aS = new SparseArray<>();
    private boolean aU = false;
    private Page aW = new c();
    private String aY = com.pushsdk.a.d;
    private com.xunmeng.pinduoduo.lego.view.a bj = new com.xunmeng.pinduoduo.lego.view.a() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7516a;

        @Override // com.xunmeng.pinduoduo.lego.view.a
        public void c(Object obj) {
            if (!com.android.efix.d.c(new Object[]{obj}, this, f7516a, false, 3887).f1422a && LegoV8ContainerFragment.this.aZ != null) {
                LegoV8ContainerFragment.this.aZ.g((com.aimi.android.hybrid.b.a) obj);
            }
        }
    };
    private boolean bk = true;
    private String bs = com.pushsdk.a.d;
    private boolean bt = true;
    private boolean bu = true;
    private final ILegoDebugServiceCore bw = com.xunmeng.pinduoduo.lego.v8.e.a.b().c();
    private boolean bx = false;
    private boolean by = false;
    private boolean bz = false;
    private boolean bA = false;
    private long bC = 0;
    private long bD = 0;
    private long bE = 0;
    private long bF = 0;
    private long bG = 0;
    private long bH = 0;
    private boolean bI = false;
    private boolean bJ = true;
    private boolean bK = false;
    private AtomicInteger bL = new AtomicInteger(1000);
    private boolean bS = false;

    static {
        com.xunmeng.pinduoduo.lego.util.a.b();
    }

    private void bT() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3902).f1422a) {
            return;
        }
        cV().c("LegoV8.Container", 111119, "clearChildFragment");
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (childFragmentManager == null) {
            return;
        }
        List<Fragment> fragments = childFragmentManager.getFragments();
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111120, "children count:" + com.xunmeng.pinduoduo.aop_defensor.l.u(fragments));
        if (fragments.isEmpty()) {
            return;
        }
        FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fragments);
        while (V.hasNext()) {
            beginTransaction.remove((Fragment) V.next());
        }
        beginTransaction.commitNowAllowingStateLoss();
    }

    private void bU(final Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f7515a, false, 3903).f1422a || d) {
            return;
        }
        d = true;
        cV().c("LegoV8.Container", 111121, "run preHeatOthers");
        ThreadPool.getInstance().computeTask(ThreadBiz.Lego, "LegoV8ContainerFragment#preHeatOther2", new Runnable() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7517a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f7517a, false, 3890).f1422a) {
                    return;
                }
                LegoV8ContainerFragment.this.bW(context);
            }
        });
        ThreadPool.getInstance().computeTask(ThreadBiz.Lego, "LegoV8ContainerFragment#preHeatOther3", new Runnable() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7518a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f7518a, false, 3888).f1422a) {
                    return;
                }
                LegoV8ContainerFragment.this.bX();
            }
        });
        ThreadPool.getInstance().computeTask(ThreadBiz.Lego, "LegoV8ContainerFragment#preHeat", new Runnable() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7519a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f7519a, false, 3895).f1422a) {
                    return;
                }
                LegoV8ContainerFragment.this.bV(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bW(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f7515a, false, 3905).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c c = com.xunmeng.pinduoduo.lego.util.a.c(context);
        c.cd();
        com.xunmeng.el.v8.core.a cf = c.cf();
        cf.c.G(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            cf.z("[ B A [ F [ F i i C A E ' Dl (D C A[L h D E F G H I J J K K L L M M N N O O P P Q Q R R S S T T U U V V W W X X Y Y Z Z a a b b c c d d e e(D h B(D f C(E h C(T h h g(K h B(M N(E h B(u h h J(D h D(E h B(t h J G(E h C(m h h(D h A(E h A(Q h h I(D h C(E h A(M -R [ A [ A [ f $D ' B a M ' B b ' D 123 ' B d B ' B e ' B f ' B g ' B h ' B i ' B j ' B k ' B l ' B m ' B n ' B o ' B p ' B q ' B r ' B s ' B t ' B u ' B v ' B w ' B x ' B y ' B z A Po");
        } catch (Exception e) {
            cf.c.R("preheatM2 object read/write error", e);
        }
        long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111123, "initM2Expression2 cost:" + uptimeMillis2);
        com.xunmeng.pinduoduo.app_lego.a.aq("load_legovm_preinit_time2", (float) uptimeMillis2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bX() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3906).f1422a) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < 1000; i++) {
            try {
                at.l(at.i("[ C A 2 [ F [ F D E C B B \" T (F C A[Ce C C(I C B [ A [ A [ A [ F [ D O O C \" 9 [Ce L D E[Ce M G H[j M F M[Ce N J K[j N I N[j L C L M N(I L B [ A [ A [ J D Q D/9PT0 C m \" B t B q \" Bd https://t00img.yangkeduo.com/goods/images/2020-03-19/fde614a8-7861-4695-a0f3-560162861ff1.jpg", 0, "0"), 0, true, false);
            } catch (Exception unused) {
            }
        }
        try {
            com.xunmeng.pinduoduo.m2.core.a.a.c();
            com.xunmeng.pinduoduo.m2.core.a.d.l();
            com.xunmeng.pinduoduo.m2.core.a.e.a();
            com.xunmeng.pinduoduo.m2.core.a.g.a();
            com.xunmeng.pinduoduo.m2.core.a.h.a();
            com.xunmeng.pinduoduo.m2.core.a.i.a();
            com.xunmeng.pinduoduo.m2.core.a.k.a();
            m.a();
            o.a();
            com.xunmeng.pinduoduo.m2.m2function.p.a();
            u.a();
            w.a();
            y.a();
            com.xunmeng.pinduoduo.m2.m2function.e.a();
            z.a();
        } catch (Exception unused2) {
        }
        long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111124, "initM2Expression3 cost:" + uptimeMillis2);
        com.xunmeng.pinduoduo.app_lego.a.aq("load_legovm_preinit_time3", (float) uptimeMillis2);
    }

    private View bY(Context context) {
        boolean z;
        boolean z2 = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f7515a, false, 3910);
        if (c.f1422a) {
            return (View) c.b;
        }
        k kVar = this.aw;
        if (kVar != null) {
            return kVar.a();
        }
        this.bu = com.xunmeng.pinduoduo.lego.v8.yoga.b.a();
        com.xunmeng.pinduoduo.app_lego.d dVar = this.aK;
        if (dVar != null && dVar.a()) {
            z = true;
        } else {
            z = false;
        }
        if (this.aC == 0) {
            z2 = true;
        }
        k kVar2 = new k(context, z, z2, true ^ this.bu);
        this.aw = kVar2;
        ViewGroup a2 = kVar2.a();
        InternalLegoView b = this.aw.b();
        this.au = b;
        if (b != null) {
            b.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.6

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f7521a;

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f7521a, false, 3899).f1422a) {
                        return;
                    }
                    LegoV8ContainerFragment.this.cV().c("LegoV8.Container", 111127, "legoRootView onViewAttachedToWindow");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f7521a, false, 3900).f1422a) {
                        return;
                    }
                    LegoV8ContainerFragment.this.cV().c("LegoV8.Container", 111128, "legoRootView onViewDetachedFromWindow");
                }
            });
        }
        if (!TextUtils.isEmpty(this.bi)) {
            try {
                this.au.setBackgroundColor(Color.parseColor("#" + this.bi));
            } catch (Exception unused) {
                com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
                cV.c("LegoV8.Container", 111129, "路由传递的backcolor参数不合法, 值为:" + this.bi);
            }
        }
        this.aJ = this.aw.c();
        LegoTitleBarView d2 = this.aw.d();
        this.aE = d2;
        if (this.aC == 0 && d2 != null) {
            ce();
        }
        this.at = new j(context, this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7522a;

            @Override // com.xunmeng.pinduoduo.lego.view.e
            public Page c() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f7522a, false, 3896);
                if (c2.f1422a) {
                    return (Page) c2.b;
                }
                return LegoV8ContainerFragment.this.aW;
            }

            @Override // com.xunmeng.pinduoduo.lego.view.e
            public void d(String str) {
                if (com.android.efix.d.c(new Object[]{str}, this, f7522a, false, 3897).f1422a) {
                    return;
                }
                LegoV8ContainerFragment.this.A(str);
            }
        };
        cb();
        h hVar = new h(this.at);
        this.av = hVar;
        hVar.c(this.c);
        IDevService iDevService = this.aL;
        if (iDevService != null) {
            iDevService.setILegoPageProvider(this.at);
        }
        cV().c("LegoV8.Container", 111130, "initView done");
        return a2;
    }

    private boolean bZ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3912);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return cc.b(r.a(this.aA), "err_page_type", 0) == 1;
    }

    private void cA() {
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3949).f1422a && com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
            MessageCenter.getInstance().register(this, "_container_liveload");
            MessageCenter.getInstance().register(this, "_liveload_status");
            MessageCenter.getInstance().register(this, "dev-tool-cmd");
        }
    }

    private void cB() {
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3950).f1422a && com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
            MessageCenter.getInstance().unregister(this, "_container_liveload");
            MessageCenter.getInstance().unregister(this, "_liveload_status");
            MessageCenter.getInstance().unregister(this, "dev-tool-cmd");
            com.xunmeng.pinduoduo.lego.v8.e.a.b().v();
        }
    }

    private void cC() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3952).f1422a) {
            return;
        }
        ILegoPageService.a c = f.c(this);
        if (c != null) {
            cV().c("LegoV8.Container", 111102, "has dataModel");
            try {
                this.aQ = c.c();
                this.aR = c.a();
                if (!TextUtils.isEmpty(this.aQ)) {
                    cV().c("LegoV8.Container", 111139, "has initTemplateData");
                }
                if (!TextUtils.isEmpty(this.aR)) {
                    cV().c("LegoV8.Container", 111103, "has bundleString");
                }
                this.b.putAll(c.e());
                this.aP = null;
                if (c.d() != null) {
                    this.aP = new JSONObject(c.d().toString());
                }
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(c.e(), "lego_style");
                if (h instanceof Integer) {
                    this.aC = ((Integer) h).intValue();
                }
            } catch (Exception e) {
                cV().b("LegoV8.Container", 111101, "parse LegoDataModel error", e);
            }
        }
        f.e(this);
    }

    private void cF(boolean z) {
        int i = 1;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3954).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111140, "sendWebVisibilityChangeNotification " + z + " fragment=" + this);
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            i = 0;
        }
        try {
            jSONObject.put("visible", i);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        M("onPageVisibilityChange", jSONObject);
    }

    private String cG(String str, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, bundle}, this, f7515a, false, 3958);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().e() && bundle != null && !TextUtils.isEmpty(bundle.getString(str))) {
            return bundle.getString(str);
        }
        return null;
    }

    private String cH(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 3959);
        if (c.f1422a) {
            return (String) c.b;
        }
        String cG = cG(str, getArguments());
        if (!TextUtils.isEmpty(cG)) {
            return cG;
        }
        if (getActivity() != null && getActivity().getIntent() != null) {
            return cG(str, com.xunmeng.pinduoduo.aop_defensor.j.n(getActivity().getIntent()));
        }
        return null;
    }

    private void cI() {
        WeakReference<bq> weakReference;
        bq bqVar;
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3967).f1422a || (weakReference = this.bB) == null || (bqVar = weakReference.get()) == null) {
            return;
        }
        cV().i("LegoV8.Container", "cancel uncompleted lds-task when exit container");
        bqVar.A();
    }

    private void cJ() {
        com.xunmeng.pinduoduo.app_lego.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3971).f1422a && (aVar = this.aN) != null) {
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            if (cVar != null) {
                aVar.au(cVar.bp());
                this.aN.av(getArguments());
            }
            if (this.c.aK()) {
                this.aN.ap(this.c.aL());
            }
            if (com.xunmeng.pinduoduo.m2.core.a.t() && this.c.aW()) {
                this.aN.A("le_v8_attribute_length", this.c.dd());
            }
            if (this.c.dg()) {
                this.aN.al(this.c.cL());
            }
            this.aN.H("le_v8_oncreate_duration", (float) this.bF);
            this.aN.z("le_v8_fp_ready", this.bG);
            this.aN.H("le_v8_fp_ready_duration", (float) this.bH);
            this.aN.ag();
            if (com.xunmeng.pinduoduo.m2.core.a.p() && com.xunmeng.pinduoduo.m2.core.a.o()) {
                PLog.logD("LegoV8.LegoContext", "getViewPoolHitRate:" + this.c.aq() + " text hitRate:" + this.c.ar(0) + " text2 hitRate:" + this.c.ar(1) + " image hitRate:" + this.c.ar(2) + " yoga hitRate:" + this.c.ar(3) + " getViewPoolHitRate ssrPath:" + this.az, "0");
                this.aN.T(this.c);
            }
            this.aN.U(this.c);
            this.aN.am(this.bP, this.bQ, this.bR);
        }
    }

    private void cK() {
        IDevService iDevService;
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3973).f1422a && (iDevService = this.aL) != null) {
            iDevService.load(this.rootView);
        }
    }

    private void cL() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3974).f1422a) {
            return;
        }
        if (this.bq) {
            cV().c("LegoV8.Container", 111151, "scheduleOrShowLoading: disableLoading=true");
        } else if (this.bp != null) {
        } else {
            this.bp = new a(this, this.bs, this.br);
            HandlerBuilder.getMainHandler(ThreadBiz.Lego).postDelayed("LegoV8ContainerFragment#scheduleOrShowLoading", this.bp, 300L);
        }
    }

    private void cM() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3975).f1422a) {
            return;
        }
        if (this.bp != null) {
            HandlerBuilder.getMainHandler(ThreadBiz.Lego).removeCallbacks(this.bp);
            this.bp = null;
        }
        hideLoading();
    }

    private void cN(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 3978).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v(com.xunmeng.pinduoduo.lego.v8.utils.k.f(str) + "_pmm_params_6970", com.pushsdk.a.d);
        if (TextUtils.isEmpty(v)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(v);
            String optString = jSONObject.optString("pmm_app_id");
            if (!TextUtils.isEmpty(optString)) {
                this.bQ = optString;
            }
            String optString2 = jSONObject.optString("pmm_biz_side");
            if (!TextUtils.isEmpty(optString2)) {
                this.bR = optString2;
            }
            String optString3 = jSONObject.optString("pmm_module_id");
            if (!TextUtils.isEmpty(optString3)) {
                this.bO = Integer.parseInt(optString3);
            }
            String optString4 = jSONObject.optString("pmm_custom_module_id");
            if (!TextUtils.isEmpty(optString4)) {
                this.bP = Integer.parseInt(optString4);
            }
        } catch (Exception e) {
            PLog.e("LegoV8.Container", "setupPmmConfigFromAb fail", e);
        }
    }

    private void cO(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7515a, false, 3987).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111153, "showLegoErrorStateView: " + i + ", destroyedByHost=" + this.aU);
        if (this.aU) {
            return;
        }
        showErrorStateView(i);
    }

    private void cP() {
        ILegoDebugServiceCore iLegoDebugServiceCore;
        JSONObject liveloadInfo;
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3993).f1422a || !com.xunmeng.pinduoduo.lego.dependency.a.g().e() || (iLegoDebugServiceCore = this.bw) == null || !iLegoDebugServiceCore.isLiveloadOn() || (liveloadInfo = this.bw.getLiveloadInfo(this.az)) == null) {
            return;
        }
        this.aA = cc.d(this.aA, liveloadInfo.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
        this.bm = liveloadInfo.optString("lego_ssr_local");
        JSONObject optJSONObject = liveloadInfo.optJSONObject("lego_index_data");
        if (optJSONObject == null || this.aV != null) {
            optJSONObject = this.aV;
        }
        this.bn = optJSONObject;
    }

    private JSONObject cQ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3999);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("payload", this.aY);
        this.aY = com.pushsdk.a.d;
        return aVar.f();
    }

    private void cR() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 4002).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.service.a.b bVar = this.aZ;
        if (bVar != null) {
            bVar.d();
        }
        com.xunmeng.pinduoduo.lego.service.h hVar = this.bM;
        if (hVar != null) {
            hVar.h();
        }
    }

    private void cS() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 4003).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.service.a.b bVar = this.aZ;
        if (bVar != null) {
            bVar.e();
        }
        com.xunmeng.pinduoduo.lego.service.h hVar = this.bM;
        if (hVar != null) {
            hVar.i();
        }
    }

    private void cT(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f7515a, false, 4004).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.service.a.b bVar = this.aZ;
        if (bVar != null) {
            bVar.f(i, str);
        }
        com.xunmeng.pinduoduo.lego.service.h hVar = this.bM;
        if (hVar != null) {
            hVar.j(i, str);
        }
    }

    private String cU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 4008);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(this.bb)) {
            return this.bb;
        }
        String str = null;
        if (getArguments() != null) {
            str = getArguments().getString("lego_track_token");
        }
        if (TextUtils.isEmpty(str) && getActivity() != null && getActivity().getIntent() != null && (str = com.xunmeng.pinduoduo.aop_defensor.j.f(getActivity().getIntent(), "lego_track_token")) != null) {
            getActivity().getIntent().removeExtra("lego_track_token");
        }
        if (TextUtils.isEmpty(str)) {
            str = com.xunmeng.pinduoduo.lego.v8.utils.k.h();
        }
        if (getArguments() != null) {
            getArguments().putString("lego_track_token", str);
        }
        this.bb = str;
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.xunmeng.pinduoduo.lego.v8.utils.d cV() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 4009);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.lego.v8.utils.d) c.b;
        }
        if (this.bc == null) {
            this.bc = new com.xunmeng.pinduoduo.lego.v8.utils.j(cU());
            cW();
        }
        return this.bc;
    }

    private void cW() {
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar;
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 4010).f1422a && !TextUtils.isEmpty(this.az) && (dVar = this.bc) != null) {
            dVar.g(this.az);
        }
    }

    private void cX() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 4013).f1422a) {
            return;
        }
        Map<String, Object> map = this.bg;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getKey() != null && !entry.getKey().isEmpty() && entry.getValue() != null && this.c.bn() != null) {
                    ((com.aimi.android.hybrid.b.a) this.c.bn()).m(entry.getValue(), entry.getKey());
                }
            }
        }
        if (this.bh != null) {
            HashMap hashMap = new HashMap();
            this.bh.a(hashMap);
            for (Map.Entry entry2 : hashMap.entrySet()) {
                if (entry2.getKey() != null && !((String) entry2.getKey()).isEmpty() && entry2.getValue() != null && (cVar = this.c) != null && cVar.bn() != null) {
                    ((com.aimi.android.hybrid.b.a) this.c.bn()).m(entry2.getValue(), (String) entry2.getKey());
                }
            }
        }
        JSONObject jSONObject = this.be;
        if (jSONObject != null) {
            this.c.cQ(jSONObject);
        }
    }

    private void ca() {
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3913).f1422a && this.c == null) {
            com.xunmeng.pinduoduo.lego.v8.core.c d2 = com.xunmeng.pinduoduo.lego.util.a.d(getContext(), this);
            this.c = d2;
            d2.cd();
            ((c) this.aW).a(this.c);
        }
    }

    private void cb() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3914).f1422a) {
            return;
        }
        ca();
        cc();
    }

    private void cc() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3915).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111113, "decorateLegoContext, " + this);
        this.c.bO(this.at);
        if (this.c.bQ() instanceof com.xunmeng.pinduoduo.lego.v8.core.e) {
            y(((com.xunmeng.pinduoduo.lego.v8.core.e) this.c.bQ()).f16845a);
        }
        this.c.bR(this);
        this.c.bx(this.aN);
        this.au.setLegoContext(this.c);
        cd();
        cX();
        this.au.F();
        this.c.cn("routerUrl", this.aA);
        this.aW.e(this.aA);
        ((c) this.aW).a(this.c);
        this.c.bz().a(this.aN.r());
        this.c.bB(this.aN.r());
        com.xunmeng.pinduoduo.lego.v8.core.a bz = this.c.bz();
        if (bz instanceof ai) {
            ai aiVar = (ai) bz;
            aiVar.n(new com.xunmeng.pinduoduo.lego.v8.d.e());
            aiVar.w(true);
            aiVar.v(true);
            if (NewAppConfig.debuggable()) {
                aiVar.u(true);
            }
        }
        this.c.bz().b(this.aA);
        this.c.bz().l(this.bQ);
        this.c.bz().m(this.bR);
        this.c.bz().d(this.bP);
        this.c.bz().c(this.bO);
        this.c.bs(this.at.c());
        this.c.cB(this);
        n nVar = new n();
        nVar.i(this.bk);
        this.c.bt(nVar);
        this.c.bu(cV());
        this.c.aI(this.bx);
        this.aN.o(this.c.az(), this.aA);
        if (!TextUtils.isEmpty(this.az)) {
            this.c.bv(this.az);
        }
        h hVar = this.av;
        if (hVar != null) {
            hVar.c(this.c);
        }
        com.xunmeng.pinduoduo.lego.service.g gVar = this.bN;
        if (gVar != null) {
            this.c.cV(gVar);
        }
        this.c.al();
    }

    private void cd() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3916).f1422a) {
            return;
        }
        for (int i = 0; i < this.aS.size(); i++) {
            int keyAt = this.aS.keyAt(i);
            com.xunmeng.pinduoduo.lego.service.a aVar = this.aS.get(keyAt);
            if (aVar != null) {
                this.au.k(keyAt, aVar);
            }
        }
        if (this.aT != null) {
            for (int i2 = 0; i2 < this.aT.size(); i2++) {
                int keyAt2 = this.aT.keyAt(i2);
                com.xunmeng.pinduoduo.lego.v8.g.b bVar = this.aT.get(keyAt2);
                if (bVar != null) {
                    this.au.z(keyAt2, bVar);
                }
            }
        }
    }

    private void ce() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3917).f1422a) {
            return;
        }
        this.aE.setVisibility(0);
        this.aE.setOnTitleBarListener(this);
        this.aE.setShareVisibility(this.aF != null);
        A(this.aD);
        com.xunmeng.pinduoduo.app_lego.d dVar = this.aK;
        if (dVar == null) {
            return;
        }
        if (dVar.d() != null) {
            this.aE.setStatusBarDarkMode(com.xunmeng.pinduoduo.aop_defensor.p.g(this.aK.d()));
        }
        this.aE.setIconColor(com.xunmeng.pinduoduo.aop_defensor.p.b(this.aK.c()));
        if (this.aK.a() && cf()) {
            ((FrameLayout.LayoutParams) this.aJ.getLayoutParams()).topMargin = BarUtils.l(getContext());
            this.aE.b();
            this.aE.setTitleColor(com.xunmeng.pinduoduo.x.a.a(com.xunmeng.pinduoduo.aop_defensor.p.b(this.aK.c()), 0.0f));
            this.aE.setBackgroundColor(com.xunmeng.pinduoduo.x.a.a(com.xunmeng.pinduoduo.aop_defensor.p.b(this.aK.b()), 0.0f));
            return;
        }
        this.aE.a();
        this.aE.setDividerColor(this.aK.e());
        this.aE.setTitleColor(com.xunmeng.pinduoduo.aop_defensor.p.b(this.aK.c()));
        this.aE.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.p.b(this.aK.b()));
    }

    private void cg() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3919).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111131, "requestLegoResources: firstBindData=" + this.aH);
        if (!TextUtils.isEmpty(this.aQ)) {
            cl(this.ay, this.aQ, this.aP, false);
        } else if (!TextUtils.isEmpty(this.aR)) {
            cl(this.ay, this.aR, this.aP, true);
        } else if (!TextUtils.isEmpty(this.az)) {
            cp();
        } else if (!TextUtils.isEmpty(this.ay)) {
            cn(this.ay);
        } else if (!TextUtils.isEmpty(this.aA)) {
            String n = com.xunmeng.pinduoduo.app_lego.v8.preload.i.n(this.aA, com.pushsdk.a.d);
            this.az = n;
            com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
            if (aVar != null) {
                aVar.p(n);
            }
            cp();
        } else {
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            if (cVar != null) {
                com.xunmeng.pinduoduo.lego.v8.core.a bz = cVar.bz();
                com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.c;
                Context context = getContext();
                bz.f(cVar2, context, 111109, "requestLegoResources, miss all branch:    firstBindData=" + this.aH + ", routerUrl=" + this.aA + ", props=" + ci());
            }
            G(-1);
        }
    }

    private void ch() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3920).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111132, "loadLegoResources: firstBindData=" + this.aH);
        ILegoDebugServiceCore iLegoDebugServiceCore = this.bw;
        if (iLegoDebugServiceCore != null && iLegoDebugServiceCore.isLiveloadOn()) {
            this.bw.connectLiveloadDebug(getContext(), this.aM);
        }
        cL();
        if (!TextUtils.isEmpty(this.aQ)) {
            cm(false);
        } else if (!TextUtils.isEmpty(this.aR)) {
            cm(true);
        } else if (!TextUtils.isEmpty(this.az)) {
            cs();
        } else if (!TextUtils.isEmpty(this.ay)) {
            co();
        } else if (!TextUtils.isEmpty(this.aA)) {
            String n = com.xunmeng.pinduoduo.app_lego.v8.preload.i.n(this.aA, com.pushsdk.a.d);
            this.az = n;
            com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
            if (aVar != null) {
                aVar.p(n);
            }
            cs();
        } else {
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.c.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            Context context = getContext();
            bz.f(cVar, context, 111110, "requestLegoResources, miss all branch:    firstBindData=" + this.aH + ", routerUrl=" + this.aA + ", props=" + ci());
            G(-1);
            cT(1002, "renderViewError");
        }
    }

    private String ci() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3921);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (getArguments() != null && getArguments().containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            return ((ForwardProps) getArguments().getSerializable(BaseFragment.EXTRA_KEY_PROPS)).toString();
        }
        return "null";
    }

    private String cj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3922);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (getArguments() != null && getArguments().containsKey("lego_preload_key")) {
            return getArguments().getString("lego_preload_key");
        }
        if (!TextUtils.isEmpty(this.aA)) {
            String a2 = q.a(r.a(this.aA), "lego_preload_key");
            if (!TextUtils.isEmpty(a2)) {
                com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
                cV.c("LegoV8.Container", 111133, "find preload id from url, id=" + a2);
                return a2;
            }
        }
        return ck();
    }

    private String ck() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3923);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (getActivity() != null) {
            return com.xunmeng.pinduoduo.aop_defensor.j.f(getActivity().getIntent(), "lego_preload_key");
        }
        return com.pushsdk.a.d;
    }

    private void cl(String str, String str2, JSONObject jSONObject, boolean z) {
        Bundle arguments;
        if (com.android.efix.d.c(new Object[]{str, str2, jSONObject, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3924).f1422a) {
            return;
        }
        cV().f("LegoV8.Container", 111104, "requestLegoBundleByUrlWithData isBundleString=%s", Boolean.valueOf(z));
        String cj = cj();
        if ((TextUtils.isEmpty(cj) || com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(cj) == null) && (arguments = getArguments()) != null) {
            LegoPreloadListenerV8.handleLegoUrlWithData(arguments, str2, jSONObject, str, this.aA, z, cV());
        }
    }

    private void cm(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3925).f1422a) {
            return;
        }
        cV().f("LegoV8.Container", 111105, "loadLegoBundleByUrlWithData isBundleString=%s", Boolean.valueOf(z));
        String cj = cj();
        if (!TextUtils.isEmpty(cj) && com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(cj) != null) {
            bq d2 = com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(cj);
            com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().c(cj);
            d2.j(cq());
            ct(d2.F());
            this.bB = new WeakReference<>(d2);
            return;
        }
        String str = "loadLegoBundleByUrlWithData, 未找到Lego资源，请检查路由，非独立页面请检查Fragment声明周期， url=" + this.aA;
        this.c.bz().f(this.c, getContext(), 111111, str);
        cO(-1);
        cT(1002, "renderViewError " + str);
    }

    private void cn(String str) {
        Bundle arguments;
        if (com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 3926).f1422a) {
            return;
        }
        String cj = cj();
        if ((TextUtils.isEmpty(cj) || com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(cj) == null) && (arguments = getArguments()) != null) {
            LegoPreloadListenerV8.handleLegoUrl(arguments, str, this.aA, cV());
        }
    }

    private void co() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3927).f1422a) {
            return;
        }
        String cj = cj();
        if (!TextUtils.isEmpty(cj) && com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(cj) != null) {
            bq d2 = com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(cj);
            com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().c(cj);
            d2.j(cq());
            ct(d2.F());
            this.bB = new WeakReference<>(d2);
            return;
        }
        String str = "loadLegoBundleByUrl, 未找到Lego资源，请检查路由，非独立页面请检查Fragment声明周期， url=" + this.aA;
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.bz().f(this.c, getContext(), 111112, str);
        }
        cO(-1);
        cT(1002, "renderViewError " + str);
    }

    private void cp() {
        long j;
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3928).f1422a) {
            return;
        }
        cV().c("LegoV8.Container", 111106, "requestLegoBundleByPreload");
        if (com.xunmeng.pinduoduo.lego.v8.utils.k.j(this.az)) {
            cV().a("LegoV8.Container", 111301, "ssrApi multi encode");
            com.xunmeng.pinduoduo.lego.v8.utils.k.k(111301, this.aA, this.az);
        }
        String cj = cj();
        if (!TextUtils.isEmpty(cj) && com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().f(cj, this.az, false) == null) {
            this.aN.v();
        }
        if (!cr(cj)) {
            JSONObject jSONObject = new JSONObject(this.b);
            try {
                jSONObject.putOpt("lego_v8_preload_in_container", 1);
                jSONObject.putOpt("lego_ssr_local", this.bm);
                jSONObject.putOpt("lego_index_data", this.bn);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            LegoPreloadListenerV8.invokeSSRPreload(getArguments(), jSONObject, cV());
        }
        FragmentActivity activity = getActivity();
        if (activity != null && activity.getIntent() != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()) != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).containsKey("_lego_router_start")) {
            j = com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).getLong("_lego_router_start");
            cV().i("LegoV8.Container", "pageRouteStart time from router");
        } else if (getArguments() != null && getArguments().containsKey("_lego_router_start")) {
            j = getArguments().getLong("_lego_router_start");
            cV().i("LegoV8.Container", "pageRouteStart time from fragment container");
        } else {
            j = -1;
        }
        if (j != -1) {
            this.aN.H("le_v8_lds_request_time_since_app_start", (float) (j - com.aimi.android.common.build.b.b));
            cV().i("LegoV8.Container", "lds request time is " + (j - com.aimi.android.common.build.b.b) + " far from app start");
        }
    }

    private LegoV8LoadFSM.a cq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3929);
        if (c.f1422a) {
            return (LegoV8LoadFSM.a) c.b;
        }
        final int incrementAndGet = this.bL.incrementAndGet();
        return (LegoV8LoadFSM.a) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{LegoV8LoadFSM.a.class}, new InvocationHandler(this, incrementAndGet) { // from class: com.xunmeng.pinduoduo.app_lego.v8.a

            /* renamed from: a  reason: collision with root package name */
            private final LegoV8ContainerFragment f7526a;
            private final int b;

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                return this.f7526a.ad(this.b, obj, method, objArr);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7526a = this;
                this.b = incrementAndGet;
            }
        });
    }

    private boolean cr(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 3930);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (TextUtils.isEmpty(str) || com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().e(str, this.az) == null) ? false : true;
    }

    private void cs() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3931).f1422a) {
            return;
        }
        String cj = cj();
        if (cr(cj)) {
            bq d2 = com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().d(cj);
            com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().c(cj);
            d2.j(cq());
            ct(d2.F());
            this.bB = new WeakReference<>(d2);
            cu(cj);
            return;
        }
        String str = "lds加载模式, 容器未找到Lego资源，lds加载流程未执行或失败，1.请检查路由 2.非独立页面请检查Fragment onCreate、onCreateView生命周期函数，如复用导致的onCreateView多次执行、重建导致的onCreate未执行。 url=" + this.aA;
        this.c.bz().f(this.c, getContext(), 111114, str);
        cO(-1);
        cT(1002, "renderViewError " + str);
    }

    private void ct(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7515a, false, 3932).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        aVar.B("le_v8_boot_source", i + com.pushsdk.a.d);
        if (i == 1) {
            this.aN.C(this.aA);
        }
    }

    private void cu(String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 3933).f1422a) {
            return;
        }
        if (getArguments() != null && getArguments().containsKey("lego_preload_key")) {
            str2 = getArguments().getString("lego_preload_key");
        } else {
            str2 = null;
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2)) {
            cV().i("LegoV8.Container", "report preload consumed");
            this.aN.aB();
        }
    }

    private void cv(bh bhVar, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{bhVar, jSONObject}, this, f7515a, false, 3944).f1422a) {
            return;
        }
        if (this.aU) {
            com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
            cV.c("LegoV8.Container", 111137, toString() + " is destroyed by host or NOT added: " + this.aU + ", isAdded: " + isAdded());
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV2 = cV();
        cV2.c("LegoV8.Container", 111108, "injectLoadResultB: " + toString());
        if (bhVar != null && getContext() != null) {
            com.xunmeng.pinduoduo.app_lego.v8.preload.g gVar = bhVar.c;
            this.c.bz().e(gVar.i, gVar.j, gVar.f, gVar.o);
            IDevService iDevService = this.aL;
            if (iDevService != null) {
                iDevService.appendTrackLog("inject_preload_result", SystemClock.elapsedRealtime());
            }
            this.aN.z("le_v8_lib_load_start", gVar.l);
            this.aN.H("le_v8_lib_load_duration", (float) gVar.m);
            this.aN.z("le_v8_vm_initial_start", bhVar.f7546a.U);
            this.aN.K(bhVar.f7546a.V);
            this.aN.H("le_v8_resload_duration", (float) bhVar.f7546a.W);
            this.aN.L(bhVar.f7546a.aa);
            this.aN.M(bhVar.f7546a.ab);
            this.aN.H("le_v8_vita_read_cost", (float) bhVar.f7546a.ac);
            this.aN.z("le_v8_cache_read_start", bhVar.f7546a.af.m);
            this.aN.H("le_v8_cache_read_cost", (float) (bhVar.f7546a.af.o - bhVar.f7546a.af.n));
            this.aN.H("le_v8_vita_cache_read_cost", (float) (bhVar.f7546a.af.s - bhVar.f7546a.af.r));
            this.aN.H("le_v8_file_cache_read_cost", (float) (bhVar.f7546a.af.q - bhVar.f7546a.af.p));
            this.aN.H("le_v8_get_config_cost", (float) (bhVar.f7546a.af.K - bhVar.f7546a.af.J));
            this.aN.H("le_v8_lds_cost", (float) (bhVar.f7546a.af.l - bhVar.f7546a.af.k));
            if (bhVar.f7546a.ae != -1) {
                this.aN.H("le_v8_cachetimeinterval_sincenow", (float) bhVar.f7546a.ae);
            }
            int i = bhVar.f7546a.ad;
            if (i == 2) {
                this.aN.ac("le_v8_cache_bootdirectly");
            } else if (i == 1) {
                this.aN.ac("le_v8_cache_bootdirectly_old");
            }
            cw(bhVar.f7546a);
            cx(bhVar.b);
            w(jSONObject);
            IDevService iDevService2 = this.aL;
            if (iDevService2 != null) {
                iDevService2.addParams(gVar);
                this.aL.addParams(bhVar.f7546a);
            }
            this.aN.ak(gVar.i, gVar.j, gVar.k);
            this.aN.F(bhVar.f7546a.Z);
        }
        if (bhVar != null) {
            com.xunmeng.pinduoduo.lego.v8.utils.d cV3 = cV();
            cV3.c("LegoV8.Container", 111109, " executed context setData:" + bhVar.f7546a.toString() + ", " + toString());
        }
    }

    private void cw(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, f7515a, false, 3945).f1422a) {
            return;
        }
        if (cVar.bI() != getContext()) {
            cVar.cr(getContext());
        }
        cVar.cs(this.c);
        this.c = cVar;
        cc();
    }

    private void cx(Parser.Node node) {
        if (com.android.efix.d.c(new Object[]{node}, this, f7515a, false, 3946).f1422a) {
            return;
        }
        this.au.x(node);
    }

    private void cy() {
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3947).f1422a && getContext() != null) {
            com.xunmeng.pinduoduo.lego.v8.yoga.b.a();
        }
    }

    private void cz() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3948).f1422a || this.aN != null) {
            return;
        }
        this.b = new HashMap();
        com.xunmeng.pinduoduo.app_lego.a l = com.xunmeng.pinduoduo.app_lego.a.l(getContext(), this, this.bx, this.by, this.bz, this.bD, this.bE, this.bC);
        this.aN = l;
        l.aw(this.bI);
        if (!TextUtils.isEmpty(this.aO)) {
            this.aN.at(this.aO);
        }
        this.aN.u(this.bD, getParentFragment() != null);
        this.aN.G();
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.i("LegoV8.Container", "le_v8_is_first_container=" + this.bA);
        if (this.bA) {
            this.aN.ac("le_v8_is_first_container");
        }
        if (Router.hasRoute("LegoDevService")) {
            IDevService iDevService = (IDevService) Router.build("LegoDevService").getModuleService(IDevService.class);
            this.aL = iDevService;
            iDevService.init(getContext(), this.aN, this);
        }
        ca();
    }

    public void A(String str) {
        LegoTitleBarView legoTitleBarView;
        if (com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 3981).f1422a || (legoTitleBarView = this.aE) == null) {
            return;
        }
        legoTitleBarView.setTitle(str);
    }

    public void B(JSONObject jSONObject) {
        LegoTitleBarView legoTitleBarView;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f7515a, false, 3982).f1422a || (legoTitleBarView = this.aE) == null) {
            return;
        }
        if (jSONObject != null) {
            this.aF = jSONObject;
        }
        legoTitleBarView.setShareVisibility(jSONObject != null);
    }

    public void C(JSONObject jSONObject) throws JSONException {
        boolean z = true;
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, f7515a, false, 3983).f1422a && jSONObject != null) {
            if (!jSONObject.optBoolean("skip_pv", false) && jSONObject.optInt("skip_pv", 0) != 1) {
                z = false;
            }
            this.bK = z;
            jSONObject.remove("skip_pv");
            this.aI = jSONObject.optBoolean("ignore_parent", false);
            jSONObject.remove("ignore_parent");
            if (jSONObject.has("page_sn")) {
                String string = jSONObject.getString("page_sn");
                this.pageSn = string;
                this.aW.B(string);
            }
            if (jSONObject.has("page_name")) {
                this.pageName = jSONObject.getString("page_name");
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.equals("page_sn", next) && !TextUtils.equals("page_name", next) && this.pageContext != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, next, String.valueOf(jSONObject.get(next)));
                }
            }
            if (this.c != null && this.pageContext != null && this.c.cf() != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, "expr_type", this.c.cf().c.t());
            }
            if (!this.bK && this.pvCount == 0) {
                statPV();
                com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
                cV.c("LegoV8.Container", 111152, "statPV: " + this.pageContext);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public void E() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3984).f1422a && (cVar = this.c) != null && cVar.aD() != null) {
            com.xunmeng.pinduoduo.lego.v8.component.a aVar = this.c.aD().get();
            if (aVar instanceof am) {
                ((LegoV8ListView) aVar.getView()).h();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.view.b
    public void G(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7515a, false, 3986).f1422a) {
            return;
        }
        if (i == -2) {
            showNetworkErrorToast();
            return;
        }
        cM();
        cO(i);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.LegoTitleBarView.a
    public void H(View view) {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[]{view}, this, f7515a, false, 3988).f1422a && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.LegoTitleBarView.a
    public void I(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f7515a, false, 3990).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_lego.c.a(this, this.aF);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public void J() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3991).f1422a) {
            return;
        }
        onRetry();
    }

    @Override // com.xunmeng.pinduoduo.lego.service.a.a
    public void M(String str, Object obj) {
        com.aimi.android.hybrid.b.a aVar;
        if (com.android.efix.d.c(new Object[]{str, obj}, this, f7515a, false, 3998).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null && (aVar = (com.aimi.android.hybrid.b.a) cVar.bn()) != null) {
            AMNotification.get().sendNotification(aVar.h(), str, obj);
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111142, "sendNotification: " + str);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.a.a
    public void N(ILegoPageService.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f7515a, false, 4000).f1422a) {
            return;
        }
        f.a(this, aVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.a.a
    public void O(int i, com.xunmeng.pinduoduo.lego.service.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, f7515a, false, 4001).f1422a) {
            return;
        }
        t(i, aVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.view.b
    public void R(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 4005).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        this.aN = null;
        cz();
        s(str);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putSerializable(BaseFragment.EXTRA_KEY_PROPS, RouterService.getInstance().url2ForwardProps(this.aA));
        }
        m();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.bT();
        }
        cb();
        cg();
        ch();
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        if (aVar != null) {
            aVar.ax(this.bQ, this.bR, this.bP);
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void T() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 4015).f1422a) {
            return;
        }
        M("com.pdd.home.on_bottom_tap", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void U() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 4016).f1422a) {
            return;
        }
        M("com.pdd.home.on_bottom_double_tap", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public void V(String str, Object obj) {
        if (com.android.efix.d.c(new Object[]{str, obj}, this, f7515a, false, 4007).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.cz(str, obj);
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.a("LegoV8.Container", 111105, "sendExprEvent " + str + ": legoContext is null");
    }

    @Override // com.xunmeng.pinduoduo.lego.view.b
    public void X(int i) {
        FragmentActivity activity;
        Window window;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7515a, false, 4011).f1422a && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(JSONObject jSONObject, com.aimi.android.common.interfaces.c cVar, Map<String, Object> map, com.xunmeng.pinduoduo.lego.service.b bVar, com.xunmeng.pinduoduo.lego.service.a.b bVar2, SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> sparseArray, boolean z) {
        if (com.android.efix.d.c(new Object[]{jSONObject, cVar, map, bVar, bVar2, sparseArray, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 4012).f1422a) {
            return;
        }
        this.be = jSONObject;
        this.bf = cVar;
        this.bg = map;
        this.bh = bVar;
        if (bVar2 != null) {
            P(bVar2);
        }
        this.aT = sparseArray;
        this.bS = z;
    }

    public void aa(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 4019).f1422a) {
            return;
        }
        this.aO = str;
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        if (aVar != null) {
            aVar.at(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cD() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 4014).f1422a) {
            return;
        }
        M("com.pdd.home.on_top_tap", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.widget.p
    public void cE() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 4017).f1422a) {
            return;
        }
        M("com.pdd.home.on_bottom_selected.android", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean defaultSupportSlideBack() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3997);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.aW.w().k("SUPPORT_SWIPE_BACK", true);
    }

    @Override // com.xunmeng.pinduoduo.lego.view.b
    public void f() {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[0], this, f7515a, false, 3909).f1422a && (activity = getActivity()) != null && this.bl == null) {
            if (this.c != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
                cV.c("LegoV8.Container", 111125, "open keyboardMonitor, pageName:" + this.c.bC() + ", instanceId:" + this.c.cL());
            }
            d dVar = new d(activity);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.app_lego.v8.a_5");
            this.bl = dVar;
            dVar.a();
            this.bl.b(new d.a() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f7520a;

                @Override // com.xunmeng.pinduoduo.app_lego.v8.d.a
                public void c(boolean z) {
                    af bm;
                    af bm2;
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7520a, false, 3889).f1422a) {
                        return;
                    }
                    if (z) {
                        if (LegoV8ContainerFragment.this.c != null && (bm2 = LegoV8ContainerFragment.this.c.bm()) != null && LegoV8ContainerFragment.this.bl != null) {
                            bm2.d(2, LegoV8ContainerFragment.this.bl.c());
                        }
                    } else if (LegoV8ContainerFragment.this.c != null && (bm = LegoV8ContainerFragment.this.c.bm()) != null && LegoV8ContainerFragment.this.bl != null) {
                        bm.d(4, 0);
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void g(bh bhVar, JSONObject jSONObject, boolean z) {
        String str;
        if (com.android.efix.d.c(new Object[]{bhVar, jSONObject, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3934).f1422a) {
            return;
        }
        cV().i("lego_load_process", "start renderDom");
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        StringBuilder sb = new StringBuilder();
        sb.append("LoadFSM, renderDOM, version=");
        if (bhVar == null) {
            str = "null";
        } else {
            str = bhVar.c.f;
        }
        sb.append(str);
        cV.c("LegoV8.Container", 111107, sb.toString());
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        if (aVar != null) {
            aVar.as(z);
        }
        cv(bhVar, jSONObject);
        cV().i("lego_load_process", "end renderDom");
        com.xunmeng.pinduoduo.lego.service.h hVar = this.bM;
        if (hVar != null) {
            hVar.e();
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.dk();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public void h(final com.xunmeng.pinduoduo.lego.service.h hVar, SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> sparseArray, com.xunmeng.pinduoduo.lego.service.b bVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{hVar, sparseArray, bVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3935).f1422a) {
            return;
        }
        if (hVar != null) {
            this.bM = hVar;
            this.bN = new com.xunmeng.pinduoduo.lego.service.g() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.9

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f7524a;

                @Override // com.xunmeng.pinduoduo.lego.service.g
                public com.xunmeng.pinduoduo.lego.service.d d(int i, Object obj, Integer num, int i2, int i3) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), obj, num, new Integer(i2), new Integer(i3)}, this, f7524a, false, 3892);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.lego.service.d) c.b;
                    }
                    if (LegoV8ContainerFragment.this.c == null) {
                        LegoV8ContainerFragment.this.cV().a("LegoV8.Container", 111204, "componentContainerFactory getLegoComponent with width/height legoContext null");
                        return null;
                    }
                    return new LegoComponent(LegoV8ContainerFragment.this.c, LegoV8ContainerFragment.this.cV(), LegoV8ContainerFragment.this.getContext(), i, obj, num, true, i2, i3);
                }

                @Override // com.xunmeng.pinduoduo.lego.service.g
                public View e(int i) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7524a, false, 3893);
                    if (c.f1422a) {
                        return (View) c.b;
                    }
                    return hVar.g(i);
                }
            };
        }
        this.aT = sparseArray;
        this.bh = bVar;
        this.bS = z;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void handleOnResume() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3957).f1422a) {
            return;
        }
        super.handleOnResume();
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public com.xunmeng.pinduoduo.lego.service.d i(int i, Object obj, Integer num) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), obj, num}, this, f7515a, false, 3936);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.lego.service.d) c.b;
        }
        if (this.c == null) {
            cV().a("LegoV8.Container", 111205, "getLegoComponent legoContext null");
            return null;
        }
        return new LegoComponent(this.c, cV(), getContext(), i, obj, num);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public ErrorStateView initErrorStateView() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3911);
        if (c.f1422a) {
            return (ErrorStateView) c.b;
        }
        k kVar = this.aw;
        if (kVar != null) {
            kVar.f(bZ());
        }
        return super.initErrorStateView();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f7515a, false, 3908);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (this.rootView != null) {
            this.ax = true;
            return this.rootView;
        }
        this.rootView = bY(getContext());
        this.aW.c(this.rootView);
        IDevService iDevService = this.aL;
        if (iDevService != null) {
            iDevService.appendTrackLog("end_initView", SystemClock.elapsedRealtime());
        }
        if (!xmg.mobilebase.lego.c_m2.utils.a.c(this.c) && !this.ba) {
            if (this.c != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
                cV.c("LegoV8.Container", 111126, "not need to open keyboardMonitor, pageName:" + this.c.bC() + ", instanceId:" + this.c.cL());
            }
        } else {
            f();
        }
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean isNestedFragment(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 4018);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.bS) {
            return false;
        }
        return super.isNestedFragment(z);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public com.xunmeng.pinduoduo.lego.service.d j(int i, Object obj, Integer num, int i2, int i3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), obj, num, new Integer(i2), new Integer(i3)}, this, f7515a, false, 3937);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.lego.service.d) c.b;
        }
        if (this.c == null) {
            cV().a("LegoV8.Container", 111205, "getLegoComponent with width/height legoContext null");
            return null;
        }
        return new LegoComponent(this.c, cV(), getContext(), i, obj, num, true, i2, i3);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public com.xunmeng.pinduoduo.lego.service.d k(String str, int i, Object obj, Integer num, int i2, int i3, com.xunmeng.pinduoduo.lego.service.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), obj, num, new Integer(i2), new Integer(i3), dVar}, this, f7515a, false, 3938);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.lego.service.d) c.b;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar == null) {
            cV().a("LegoV8.Container", 111205, "componentForKey legoContext null");
            return null;
        }
        return LegoComponent.m(cVar, cV(), getContext(), i, obj, num, true, i2, i3, str, dVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    public List<com.xunmeng.pinduoduo.lego.service.d> l(ViewGroup viewGroup) {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f7515a, false, 3939);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (viewGroup != null && (cVar = this.c) != null) {
            return LegoComponent.p(cVar, cV(), getContext(), viewGroup);
        }
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void m() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3940).f1422a) {
            return;
        }
        cV().c("LegoV8.Container", 111115, "LoadFSM, resetDOM");
        cL();
        this.au.w();
        this.aH = false;
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.cv(16);
        }
        com.xunmeng.pinduoduo.lego.service.h hVar = this.bM;
        if (hVar != null) {
            hVar.f();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void n(bg bgVar) {
        if (com.android.efix.d.c(new Object[]{bgVar}, this, f7515a, false, 3941).f1422a) {
            return;
        }
        cV().c("LegoV8.Container", 111114, "LoadFSM, reportBundleInfo");
        if (bgVar != null) {
            this.aN.ar(this.az, bgVar.e, bgVar.f7545a, bgVar.b, bgVar.c, bgVar.d, bgVar.k, bgVar.l);
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            if (cVar != null) {
                cVar.af.c = bgVar.j;
            }
        }
        IDevService iDevService = this.aL;
        if (iDevService != null) {
            iDevService.reportBundleInfo(this.az, bgVar);
        }
        com.xunmeng.pinduoduo.lego.v8.d.c cVar2 = this.bo;
        if (cVar2 != null && bgVar != null) {
            cVar2.a("cache_version", bgVar.f7545a);
            this.bo.a("vita_version", bgVar.b);
            this.bo.a("current_version", bgVar.d);
            this.bo.a("ssr_version", bgVar.e);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void o() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3942).f1422a) {
            return;
        }
        cV().a("LegoV8.Container", 111104, "LoadFSM, bundleError");
        cM();
        cO(-1);
        this.aH = false;
        this.aN.A("bundle_error", 1.0f);
        this.aN.af(false);
        if (!TextUtils.isEmpty(this.az)) {
            com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().h(this.az);
        }
        cT(1002, "request bundle error");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f7515a, false, 3918).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        if (!this.ax && this.aB) {
            com.xunmeng.pinduoduo.app_common_subjects.event.a.e("floating_window", new ICommonCallBack<ActivityElementConfig>() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoV8ContainerFragment.8

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f7523a;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                /* renamed from: c */
                public void invoke(int i, ActivityElementConfig activityElementConfig) {
                    if (!com.android.efix.d.c(new Object[]{new Integer(i), activityElementConfig}, this, f7523a, false, 3894).f1422a && LegoV8ContainerFragment.this.isAdded() && i == 1 && (LegoV8ContainerFragment.this.rootView instanceof FrameLayout)) {
                        new EventOverflowHolder((FrameLayout) LegoV8ContainerFragment.this.rootView).e(LegoV8ContainerFragment.this);
                    }
                }
            });
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, f7515a, false, 4006).f1422a) {
            return;
        }
        com.aimi.android.hybrid.b.a aVar = (com.aimi.android.hybrid.b.a) this.c.bn();
        if (aVar != null) {
            for (Object obj : new HashSet(aVar.i().h())) {
                if (obj instanceof com.xunmeng.pinduoduo.web.o.a) {
                    ((com.xunmeng.pinduoduo.web.o.a) obj).onResult(i, i2, intent);
                }
            }
            if (intent != null && intent.hasExtra("pay_load")) {
                str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "pay_load");
            } else {
                str = com.pushsdk.a.d;
            }
            ((OnReceivedBackPayloadEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnReceivedBackPayloadEvent.class).c(this.aW).e()).onReceivedPayload(str);
            this.aY = str;
            AMNotification.get().sendNotification(aVar.h(), "onSceneReturn", str);
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null && cVar.bl() != null) {
            this.c.bl().A(i, i2, intent);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f7515a, false, 3994).f1422a) {
            return;
        }
        super.onAttach(context);
        this.aW.b(this);
        this.bd = context.getResources().getConfiguration().screenWidthDp;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3989);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        h hVar = this.av;
        if (hVar != null && hVar.b()) {
            return true;
        }
        if (this.c != null) {
            if (((OnBackPressEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnBackPressEvent.class).c(this.aW).e()).onBackPressed()) {
                cV().c("LegoV8.Container", 111154, "back press consumed by Subscriber");
                return true;
            }
            com.aimi.android.hybrid.b.a aVar = (com.aimi.android.hybrid.b.a) this.c.bn();
            if (aVar != null) {
                for (Object obj : new HashSet(aVar.i().h())) {
                    if ((obj instanceof com.xunmeng.pinduoduo.web.modules.listener.a) && ((com.xunmeng.pinduoduo.web.modules.listener.a) obj).onBackPressed()) {
                        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
                        cV.c("LegoV8.Container", 111155, "back press consumed by hybrid module:" + obj.getClass().getSimpleName());
                        return true;
                    }
                }
            }
            if (this.c.bl() != null) {
                this.c.bl().y();
            }
        } else {
            cV().c("LegoV8.Container", 111156, "legoContext is null when onBackPressed");
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, f7515a, false, 3963).f1422a) {
            return;
        }
        super.onBecomeVisible(z, visibleType);
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (com.android.efix.d.c(new Object[]{configuration}, this, f7515a, false, 3969).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        this.c.aG(configuration.orientation == 2);
        int i = getResources().getConfiguration().screenWidthDp;
        int i2 = this.bd;
        if (i == i2) {
            return;
        }
        float f = i / i2;
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111150, "onConfigurationChanged: " + f);
        com.xunmeng.pinduoduo.lego.v8.utils.b.f16936a = 0.0d;
        this.c.cc();
        com.xunmeng.el.v8.c.b.d(null);
        this.bd = i;
        try {
            this.au.C(f);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            cV().b("LegoV8.Container", 111107, "onConfigurationChanged render failed", e);
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.c.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            Context context = getContext();
            bz.f(cVar, context, 111107, "onConfigurationChanged render failed: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
        if (this.c.aW()) {
            VMState.updateDynamicScreenRatio(this.c.cg());
        }
        M("onConfigurationChanged", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f7515a, false, 3907);
        if (c.f1422a) {
            return (View) c.b;
        }
        this.bG = SystemClock.elapsedRealtime();
        cV().i("LegoV8.Container", "onCreateView");
        View view = this.rootView;
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (view == null) {
            cV().i("lego_load_process", "loadLegoResources");
            ch();
        }
        ((OnCreateViewEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnCreateViewEvent.class).c(this.aW).e()).onCreateView(layoutInflater, viewGroup, bundle);
        this.bH = SystemClock.elapsedRealtime() - this.bG;
        return onCreateView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3966).f1422a) {
            return;
        }
        cI();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            com.xunmeng.pinduoduo.lego.v8.core.a bz = cVar.bz();
            this.bP = bz.k();
            this.bQ = bz.i();
            this.bR = bz.j();
        }
        v();
        cJ();
        super.onDestroy();
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111146, "onDestroy: " + this);
        f.e(this);
        ((OnDestroyEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnDestroyEvent.class).c(this.aW).e()).onDestroy();
        cB();
        d dVar = this.bl;
        if (dVar != null) {
            dVar.b(null);
            try {
                this.bl.dismiss();
            } catch (Exception unused) {
                cV().c("LegoV8.Container", 111147, "dismiss keyboardMonitor error");
            }
        }
        if (this.bo != null) {
            this.c.bw().c("metaInfo", 111159, this.bo.b());
        }
        com.xunmeng.pinduoduo.meepo.core.base.b u = this.aW.u().u();
        if (u != null) {
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(u.r(), "NavBarFlag");
            if (h instanceof Runnable) {
                cV().c("LegoV8.Container", 111148, "remove custom navBar show runnable when lego container destroy");
                HandlerBuilder.getMainHandler(ThreadBiz.Lego).removeCallbacks((Runnable) h);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3996).f1422a) {
            return;
        }
        super.onHiddenChanged(z);
        this.aW.M(!z ? 1 : 0);
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111135, "onHiddenChanged: " + z);
        ((OnHiddenChangedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnHiddenChangedEvent.class).c(this.aW).e()).onHiddenChanged(z);
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null && cVar.bl() != null) {
            this.c.bl().z(z);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onMultiWindowModeChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3968).f1422a) {
            return;
        }
        super.onMultiWindowModeChanged(z);
        com.xunmeng.pinduoduo.lego.v8.utils.b.f16936a = 0.0d;
        this.c.cc();
        com.xunmeng.el.v8.c.b.d(null);
        if (this.c.aW()) {
            VMState.updateDynamicScreenRatio(this.c.cg());
        }
        M("onMultiWindowModeChanged", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3964).f1422a) {
            return;
        }
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            M("onPageWillHide", com.pushsdk.a.d);
        }
        if (activity != null && activity.isFinishing()) {
            cV().c("LegoV8.Container", 111144, "LegoV8ContainerFragment is Finishing");
            ((OnActivityFinishEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnActivityFinishEvent.class).c(this.aW).e()).onActivityFinish();
        } else {
            ((OnPauseEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPauseEvent.class).c(this.aW).e()).onPause();
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.cv(13);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f7515a, false, 3992).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
            super.onReceive(message0);
        }
        if (message0 == null) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111138, "message=" + message0.name);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("_container_liveload", message0.name)) {
            com.xunmeng.pinduoduo.lego.v8.utils.d cV2 = cV();
            cV2.c("LegoV8.Container", 111134, "message=" + message0.name + " requestLegoResources");
            String optString = message0.payload.optString("lego_ssr_api");
            if (!TextUtils.isEmpty(this.az) && com.xunmeng.pinduoduo.aop_defensor.l.R(this.az, optString)) {
                JSONObject optJSONObject = message0.payload.optJSONObject("lego_index_data");
                this.bm = message0.payload.optString("lego_ssr_local");
                if (optJSONObject == null || this.aV != null) {
                    optJSONObject = this.aV;
                }
                this.bn = optJSONObject;
                if (this.c.T != null) {
                    this.c.T.removeMessages(0);
                }
                if (this.c.R != null && Build.VERSION.SDK_INT >= 16) {
                    this.c.R.f();
                }
                ILegoDebugServiceCore iLegoDebugServiceCore = this.bw;
                if (iLegoDebugServiceCore != null && iLegoDebugServiceCore.isLiveloadOn()) {
                    this.bw.initDebugger();
                }
                this.c.ce();
                cp();
                cs();
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("_liveload_status", message0.name)) {
            com.xunmeng.pinduoduo.lego.v8.utils.d cV3 = cV();
            cV3.c("LegoV8.Container", 111136, "message=" + message0.name);
            IDevService iDevService = this.aL;
            if (iDevService != null) {
                iDevService.refreshStatus();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3956).f1422a) {
            return;
        }
        super.onResume();
        if (this.aX) {
            this.aX = false;
            M("onApplicationResume", com.pushsdk.a.d);
        }
        M("onSceneResume", com.pushsdk.a.d);
        ((OnResumeEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnResumeEvent.class).c(this.aW).e()).onResume();
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111141, "onResume: " + this);
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.cv(14);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3985).f1422a) {
            return;
        }
        super.onRetry();
        cV().i("LegoV8.Container", "onRetry");
        this.aG = false;
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        if (aVar != null) {
            aVar.ad("le_v8_container_retry_count");
            this.aN.B("le_v8_container_retried", "1");
        }
        if (this.aH) {
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            if (cVar != null) {
                cVar.cv(8);
                return;
            }
            return;
        }
        this.aH = false;
        cg();
        ch();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3961).f1422a) {
            return;
        }
        super.onStart();
        if (!isHidden() && !TextUtils.isEmpty(this.pageSn)) {
            if (!this.bJ || this.pvCount == 0) {
                if (this.bK && !this.bJ && this.pvCount == 0) {
                    this.pvCount++;
                }
                statPV();
            }
            if (this.epvTracker != null) {
                this.epvTracker.g();
            }
        }
        if (this.bJ) {
            this.bJ = false;
        }
        if (this.aX) {
            this.c.cv(5);
            M("onAppShow", com.pushsdk.a.d);
        } else {
            this.c.cv(3);
            M("onPageShow", cQ());
        }
        ((OnStartEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnStartEvent.class).c(this.aW).e()).onStart();
        IDevService iDevService = this.aL;
        if (iDevService != null) {
            iDevService.onStart();
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.dk();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3965).f1422a) {
            return;
        }
        super.onStop();
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111145, "onStop: " + this);
        if (!ae.a(this) && this.pageContext != null && this.pageContext.containsKey("page_sn")) {
            super.handleOnStop();
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.bU();
        }
        M("onSceneLeave", com.pushsdk.a.d);
        if (!com.xunmeng.pinduoduo.app_status.c.a()) {
            this.aX = true;
            M("onAppHide", com.pushsdk.a.d);
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.c;
            if (cVar2 != null) {
                cVar2.cv(15);
            }
        } else {
            M("onPageHide", com.pushsdk.a.d);
            if (this.c != null) {
                JSONObject jSONObject = new JSONObject();
                if (getActivity() instanceof BaseActivity) {
                    BaseActivity baseActivity = (BaseActivity) getActivity();
                    try {
                        PageStack p = com.xunmeng.pinduoduo.api_router.a.a.a().p();
                        if (p != null && p.getPageHash() == baseActivity.getPageStack().getPageHash()) {
                            z = true;
                        }
                        jSONObject.put("isDestroy", z);
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
                this.c.cw(4, jSONObject);
            }
        }
        ((OnStopEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnStopEvent.class).c(this.aW).e()).onStop();
        IDevService iDevService = this.aL;
        if (iDevService != null) {
            iDevService.onStop();
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar3 = this.c;
        if (cVar3 != null) {
            cVar3.dl();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        com.xunmeng.pinduoduo.app_lego.d dVar;
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, f7515a, false, 3995).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        com.xunmeng.pinduoduo.meepo.core.base.b u = this.aW.u().u();
        if (u != null && u.m() > 0 && (dVar = this.aK) != null && dVar.a()) {
            this.aW.u().r().k();
            Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.b

                /* renamed from: a  reason: collision with root package name */
                private final LegoV8ContainerFragment f7527a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7527a.ac();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7527a = this;
                }
            };
            com.xunmeng.pinduoduo.aop_defensor.l.I(u.r(), "NavBarFlag", runnable);
            HandlerBuilder.getMainHandler(ThreadBiz.Lego).postDelayed("PageCustomConfigSubscriber#onViewCreated", runnable, u.m());
        }
        ((OnViewCreatedEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnViewCreatedEvent.class).c(this.aW).e()).onViewCreated(this.rootView, bundle);
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.cv(12);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void p() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3943).f1422a) {
            return;
        }
        this.aN.A("le_v8_bundle_download_failed", 1.0f);
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void registerEpvTracker() {
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3955).f1422a) {
            return;
        }
        this.epvTracker = new EpvTracker(this);
    }

    public void s(String str) {
        boolean z;
        com.xunmeng.pinduoduo.app_lego.a aVar;
        com.xunmeng.pinduoduo.app_lego.a aVar2;
        IDevService iDevService;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{str}, this, f7515a, false, 3951).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111101, "setupParams, routerUrl: " + str);
        cC();
        if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.aop_defensor.l.R(str, this.aA)) {
            this.aA = str;
            this.aW.e(str);
            Uri a2 = r.a(str);
            this.ay = q.a(a2, "lego_url");
            this.az = q.a(a2, "lego_ssr_api");
            cW();
            com.xunmeng.pinduoduo.app_lego.a aVar3 = this.aN;
            if (aVar3 != null) {
                aVar3.p(this.az);
            }
            if (!TextUtils.isEmpty(this.ay)) {
                this.ay = com.xunmeng.pinduoduo.aop_defensor.l.l(Uri.decode(this.ay));
            }
            ILegoDebugServiceCore iLegoDebugServiceCore = this.bw;
            if (iLegoDebugServiceCore != null && iLegoDebugServiceCore.isLiveloadOn()) {
                this.aM = this.bw.parseLegoLiveloadAddress(a2);
            }
            com.xunmeng.pinduoduo.app_lego.a aVar4 = this.aN;
            if (aVar4 != null) {
                aVar4.s(str, this.ay);
            }
            String a3 = q.a(a2, "extra_action");
            if (!TextUtils.isEmpty(a3) && (iDevService = this.aL) != null && TextUtils.equals(a3, iDevService.getReleaseFlotwindowActionStr())) {
                this.aL.setReleaseShow();
            }
            this.aB = cc.a(a2, "show_float_view");
            this.aC = cc.b(a2, "lego_style", this.aC);
            this.aD = q.a(a2, "title");
            this.bk = a2.getBooleanQueryParameter("rp", true);
            if (!a2.getBooleanQueryParameter("le_disable_loading", false) && !a2.getBooleanQueryParameter("disable_loading", false)) {
                z = false;
            } else {
                z = true;
            }
            this.bq = z;
            this.bt = a2.getBooleanQueryParameter("le_loading_autohide", true);
            this.br = q.a(a2, "le_loading_style");
            this.bs = q.a(a2, "le_loading_msg");
            this.bQ = q.a(a2, "pmm_app_id");
            this.bR = q.a(a2, "pmm_biz_side");
            this.bO = cc.b(a2, "pmm_module_id", 0);
            this.bP = cc.b(a2, "pmm_custom_module_id", 0);
            cN(this.az);
            this.ba = a2.getBooleanQueryParameter("lego_open_kb_monitor", false);
            this.bm = q.a(a2, "lego_ssr_local");
            String a4 = q.a(a2, "page_sn");
            if (!TextUtils.isEmpty(a4)) {
                this.pageSn = a4;
                this.aW.B(a4);
            }
            this.aK = new com.xunmeng.pinduoduo.app_lego.d(str);
            for (String str2 : a2.getQueryParameterNames()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, str2, q.a(a2, str2));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, BaseFragment.EXTRA_KEY_PUSH_URL, str);
            com.xunmeng.pinduoduo.lego.v8.d.c cVar = this.bo;
            if (cVar != null) {
                cVar.a("router", str);
            }
            this.bi = q.a(a2, "backcolor");
            String a5 = q.a(a2, "_lego_delay_nav");
            if (!TextUtils.isEmpty(a5)) {
                try {
                    i = Integer.parseInt(a5);
                } catch (Exception unused) {
                    cV().a("LegoV8.Container", 111106, "路由参数__lego_delay_nav不合法");
                    if (this.c != null) {
                        this.c.bz().f(this.c, getContext(), 111106, "路由参数__lego_delay_nav不合法");
                    }
                }
                if (i > 0) {
                    com.xunmeng.pinduoduo.meepo.core.base.b bVar = new com.xunmeng.pinduoduo.meepo.core.base.b();
                    bVar.g = i;
                    this.aW.u().t(bVar);
                }
            }
            long c = cc.c(a2, "_cs_click_ts", -1);
            if (c > 0 && (aVar2 = this.aN) != null) {
                aVar2.H("le_v8_cs_onclick_duration", (float) (this.bD - c));
            }
            long c2 = cc.c(a2, "_cs_click_unix_ts", -1);
            if (c2 > 0 && (aVar = this.aN) != null) {
                aVar.H("le_v8_cs_utc_onclick_utc_duration", (float) (this.bE - c2));
            }
        }
        IDevService iDevService2 = this.aL;
        if (iDevService2 != null) {
            iDevService2.setSsrApi(this.az);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7515a, false, 3953).f1422a) {
            return;
        }
        super.setUserVisibleHint(z);
        if (this.at != null && (cVar = this.c) != null) {
            if (z) {
                cVar.cv(3);
            } else {
                cVar.cv(4);
            }
            cF(z);
            ((OnUserVisibleHintEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnUserVisibleHintEvent.class).c(this.aW).e()).setUserVisibleHint(z);
            if (this.c.bl() != null) {
                this.c.bl().x(z);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, String... strArr) {
        if (com.android.efix.d.c(new Object[]{str, strArr}, this, f7515a, false, 3977).f1422a) {
            return;
        }
        dismissErrorStateView();
        super.showLoading(str, strArr);
    }

    public void t(int i, com.xunmeng.pinduoduo.lego.service.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, f7515a, false, 3960).f1422a) {
            return;
        }
        this.aS.put(i, aVar);
        InternalLegoView internalLegoView = this.au;
        if (internalLegoView != null && aVar != null) {
            internalLegoView.k(i, aVar);
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d cV = cV();
        cV.c("LegoV8.Container", 111143, "addCustomActions: " + i);
    }

    public void v() {
        ILegoDebugServiceCore iLegoDebugServiceCore;
        if (com.android.efix.d.c(new Object[0], this, f7515a, false, 3970).f1422a) {
            return;
        }
        this.aU = true;
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.cv(7);
            if (this.c.cf() != null && this.c.cf().c != null && (iLegoDebugServiceCore = this.bw) != null) {
                com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.c;
                iLegoDebugServiceCore.g(cVar2, cVar2.cf().c);
            }
        }
        IDevService iDevService = this.aL;
        if (iDevService != null) {
            iDevService.destroy();
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar3 = this.c;
        if (cVar3 != null) {
            cVar3.bT();
        }
        this.aS.clear();
        SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> sparseArray = this.aT;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        cV().c("LegoV8.Container", 111117, "lego v8 container destroy by host");
    }

    public void w(JSONObject jSONObject) {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f7515a, false, 3972).f1422a) {
            return;
        }
        cV().c("LegoV8.Container", 111112, "call setDataInternal");
        if (!this.bu && (cVar = this.c) != null && !cVar.cU()) {
            cV().a("LegoV8.Container", 111102, "yoga load failed, showErrorView");
            G(-1);
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.c;
            if (cVar2 != null) {
                cVar2.bz().f(this.c, getContext(), 111102, "yoga load failed, showErrorView");
            }
            this.aN.af(false);
            if (!TextUtils.isEmpty(this.az)) {
                com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().h(this.az);
            }
            cT(1002, "renderViewError because yoga load failed");
            return;
        }
        this.aV = jSONObject;
        this.c.af.f = System.currentTimeMillis();
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("domLoading", SystemClock.elapsedRealtime());
        }
        if (this.c.cf().b) {
            this.au.E(2);
        }
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.au.m(jSONObject);
            if (this.aL != null && this.c.cf() != null && this.c.cf().c != null) {
                this.aL.addParams("模版类型", this.c.cf().c.t());
            }
            if (!this.aH) {
                this.aN.ah();
                this.aN.O(elapsedRealtime);
                this.aN.P(com.xunmeng.pinduoduo.lego.v8.utils.k.b(this.c.af.G - this.c.af.F));
                this.aN.Q(com.xunmeng.pinduoduo.lego.v8.utils.k.b(this.c.af.I - this.c.af.H));
                this.aN.R(this.c.X - elapsedRealtime);
                this.aN.N(this.c.X);
                if (!com.xunmeng.pinduoduo.m2.core.a.p() && this.c.db()) {
                    PLog.logD("LegoV8.LegoContext", "getViewPoolHitRate:" + this.c.aq() + " getViewPoolHitRate ssrPath:" + this.az, "0");
                    this.aN.S(this.c.aq());
                }
                this.aN.V();
                this.aH = true;
                cS();
            }
            dismissErrorStateView();
            if (this.bt) {
                cM();
            }
            this.aG = true;
        } catch (Exception e) {
            cV().b("LegoV8.Container", 111103, "render failed", e);
            G(-1);
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.c.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar3 = this.c;
            Context context = getContext();
            bz.f(cVar3, context, 111103, "render failed: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            this.aN.af(false);
            if (!TextUtils.isEmpty(this.az)) {
                com.xunmeng.pinduoduo.app_lego.v8.preload.i.l().h(this.az);
            }
            cT(1002, "renderViewError");
        }
        this.c.af.h = System.currentTimeMillis();
        this.c.af.g = System.currentTimeMillis();
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("domInteractive", SystemClock.elapsedRealtime() * 1000);
        }
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("domComplete", SystemClock.elapsedRealtime() * 1000);
            com.xunmeng.pinduoduo.lego.v8.e.a.b().u(this);
        }
        cK();
    }

    @Override // com.xunmeng.pinduoduo.lego.view.b
    public void x(boolean z, String str) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, f7515a, false, 3976).f1422a) {
            return;
        }
        if (z) {
            super.showLoading(str, new String[0]);
        } else {
            cM();
        }
    }

    public void z(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f7515a, false, 3980).f1422a || this.aE == null) {
            return;
        }
        try {
            this.aE.setTitleColor(Color.parseColor(jSONObject.optString("textColor")));
            this.aE.setBackgroundColor(Color.parseColor(jSONObject.optString("backgroundColor")));
        } catch (Exception e) {
            cV().a("LegoV3", 111108, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            if (cVar != null) {
                cVar.bz().f(this.c, getContext(), 111108, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7525a;
        WeakReference<LegoV8ContainerFragment> b;
        String c;
        String d;

        @Override // java.lang.Runnable
        public void run() {
            LegoV8ContainerFragment legoV8ContainerFragment;
            LoadingType loadingType;
            if (!com.android.efix.d.c(new Object[0], this, f7525a, false, 3898).f1422a && (legoV8ContainerFragment = this.b.get()) != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("2", this.d)) {
                    String str = this.c;
                    String[] strArr = new String[1];
                    if (TextUtils.isEmpty(str)) {
                        loadingType = LoadingType.BLACK;
                    } else {
                        loadingType = LoadingType.MESSAGE;
                    }
                    strArr[0] = loadingType.name;
                    legoV8ContainerFragment.showLoading(str, strArr);
                } else {
                    legoV8ContainerFragment.showLoading(this.c, new String[0]);
                }
                legoV8ContainerFragment.bp = null;
            }
        }

        a(LegoV8ContainerFragment legoV8ContainerFragment, String str, String str2) {
            this.b = new WeakReference<>(legoV8ContainerFragment);
            this.c = str;
            this.d = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bV(Context context) {
        long uptimeMillis;
        com.xunmeng.pinduoduo.lego.v8.utils.d cV;
        StringBuilder sb;
        if (com.android.efix.d.c(new Object[]{context}, this, f7515a, false, 3904).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c c = com.xunmeng.pinduoduo.lego.util.a.c(context);
        c.cd();
        com.xunmeng.el.v8.core.a cf = c.cf();
        cf.c.G(true);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        for (int i = 0; i < 100; i++) {
            try {
                Parser.Node node = (Parser.Node) cf.z("[ C A 2 [ F [ F D E C B B \" T (F C A[Ce C C(I C B [ A [ A [ A [ F [ D O O C \" 9 [Ce L D E[Ce M G H[j M F M[Ce N J K[j N I N[j L C L M N(I L B [ A [ A [ J D Q D/9PT0 C m \" B t B q \" Bd https://t00img.yangkeduo.com/goods/images/2020-03-19/fde614a8-7861-4695-a0f3-560162861ff1.jpg");
            } catch (Exception e) {
                cf.c.R("preheatM2 error", e);
            }
        }
        try {
            try {
                cf.s(((Parser.Node) cf.z("[ D A BE Cf [ F [ F E H C C C \" d (F D A{D C(F D B[Ce D D(I D B [ A [ A [ B Yag [ F [ D K J D \" 4 (P F B(P G D(P H D(P I F(P J E(Y H B(Q G G H(Z H C(I G B [ A [ A [ C A B [ F [ D E F C \" T [Ce D[j D C D(I D B [ A [ A [ B D")).q.get(0), null);
                uptimeMillis = SystemClock.uptimeMillis() - uptimeMillis2;
                cV = cV();
                sb = new StringBuilder();
            } catch (Throwable th) {
                long uptimeMillis3 = SystemClock.uptimeMillis() - uptimeMillis2;
                com.xunmeng.pinduoduo.lego.v8.utils.d cV2 = cV();
                cV2.c("LegoV8.Container", 111122, "initM2Expression cost:" + uptimeMillis3);
                com.xunmeng.pinduoduo.app_lego.a.aq("load_legovm_preinit_time", (float) uptimeMillis3);
                throw th;
            }
        } catch (Exception e2) {
            cf.c.R("preheatM2 sum error", e2);
            uptimeMillis = SystemClock.uptimeMillis() - uptimeMillis2;
            cV = cV();
            sb = new StringBuilder();
        }
        sb.append("initM2Expression cost:");
        sb.append(uptimeMillis);
        cV.c("LegoV8.Container", 111122, sb.toString());
        com.xunmeng.pinduoduo.app_lego.a.aq("load_legovm_preinit_time", (float) uptimeMillis);
    }

    private boolean cf() {
        if (Build.VERSION.SDK_INT >= 23) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac() {
        if (this.aW.l() != null && this.aW.l().isAdded()) {
            this.aW.u().r().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object ad(int i, Object obj, Method method, Object[] objArr) throws Throwable {
        if (i != this.bL.get()) {
            return null;
        }
        try {
            method.invoke(this, objArr);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.c.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
            Context context = NewBaseApplication.getContext();
            bz.f(cVar, context, 111113, method.getName() + " exception: " + e.getMessage());
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        HashMap hashMap;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7515a, false, 3962);
        if (c.f1422a) {
            return (Map) c.b;
        }
        com.aimi.android.common.interfaces.c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getPageContext();
        }
        try {
            if (!TextUtils.isEmpty(this.pageName)) {
                this.pageContext.put("page_name", this.pageName);
            }
            if (!TextUtils.isEmpty(this.pageSn)) {
                this.pageContext.put("page_sn", this.pageSn);
            }
            if (!this.pageContext.containsKey("page_id")) {
                String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.pageContext, "page_sn");
                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.pageContext, "page_name");
                if (!TextUtils.isEmpty(str)) {
                    this.pageId = str + com.aimi.android.common.stat.c.l();
                } else if (!TextUtils.isEmpty(str2)) {
                    this.pageId = str2 + com.aimi.android.common.stat.c.l();
                }
                if (!TextUtils.isEmpty(this.pageId)) {
                    this.pageContext.put("page_id", this.pageId);
                }
            }
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
        if (this.c != null) {
            if (hasPageContext()) {
                FragmentActivity activity = getActivity();
                if (!TextUtils.isEmpty(this.pageId) && (activity instanceof BaseActivity)) {
                    ((BaseActivity) activity).updatePageStack(1, this.pageId);
                }
            }
            if (this.c.cf() != null) {
                this.pageContext.put("expr_type", this.c.cf().c.t());
            }
            Map<String, String> map = null;
            if (!this.aI) {
                try {
                    map = super.getContainerPageContext();
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            if (map != null) {
                hashMap = new HashMap(map);
            } else {
                hashMap = new HashMap();
            }
            com.aimi.android.common.interfaces.c cVar2 = this.bf;
            if (cVar2 != null) {
                hashMap.putAll(cVar2.getPageContext());
            }
            hashMap.putAll(this.pageContext);
            return hashMap;
        }
        if (!TextUtils.isEmpty(this.pageId) && getActivity() != null && (getActivity() instanceof BaseActivity)) {
            ((BaseActivity) getActivity()).updatePageStack(1, this.pageId);
        }
        if (TextUtils.isEmpty(this.pageId) && getParentFragment() != null && (getParentFragment() instanceof BaseFragment)) {
            this.pageContext.putAll(super.getPageContext());
        }
        return this.pageContext;
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        JSONObject jSONObject;
        if (com.android.efix.d.c(new Object[]{bundle}, this, f7515a, false, 3901).f1422a) {
            return;
        }
        this.bD = SystemClock.elapsedRealtime();
        this.bE = System.currentTimeMillis();
        cV().i("LegoV8.Container", "onCreate");
        if (bundle != null) {
            this.bx = true;
        }
        this.bA = true ^ d;
        bU(getContext());
        cA();
        cR();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            str = forwardProps.getUrl();
            String props = forwardProps.getProps();
            try {
                if (!TextUtils.isEmpty(props)) {
                    JSONObject jSONObject2 = new JSONObject(props);
                    this.bI = jSONObject2.optBoolean("is_direct_reach_in_cold_start", false);
                    cV().i("LegoV8.Container", "is_direct_reach_in_cold_start=" + this.bI);
                    boolean equals = TextUtils.equals(jSONObject2.optString("PAGE_SCENE"), "POPUP");
                    this.bz = equals;
                    if (equals && arguments.containsKey("router_time")) {
                        this.bC = arguments.getLong("router_time");
                    }
                }
            } catch (Throwable th) {
                cV().b("LegoV8.Container", 111121, "propString JSONException: " + props, th);
            }
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri a2 = r.a(str);
            this.by |= a2.getBooleanQueryParameter("lego_embedded", false);
            this.bx = a2.getBooleanQueryParameter("lego_restore", false) | this.bx;
        }
        cV().i("LegoV8.Container", "isRestored=" + this.bx + " isNestedContainer=" + this.by + " isHighLayer=" + this.bz);
        cz();
        this.bo = new com.xunmeng.pinduoduo.lego.v8.d.c();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
        if (cVar != null) {
            cVar.cv(11);
        }
        cy();
        if (str != null) {
            s(str);
        }
        String cH = cH("lego_index_data");
        String cH2 = cH("lego_ssr_api");
        try {
            if (!TextUtils.isEmpty(this.az) && this.az.equals(cH2)) {
                jSONObject = new JSONObject(cH);
            } else {
                jSONObject = null;
            }
            this.bn = jSONObject;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        cV().i("lego_load_process", "requestResources");
        cP();
        cg();
        super.onCreate(bundle);
        if (bundle != null) {
            bT();
        }
        ((OnCreateEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnCreateEvent.class).c(this.aW).e()).onCreate(bundle);
        if (this.bo != null) {
            this.c.bw().c("metaInfo", 111158, this.bo.b());
        }
        if (!com.xunmeng.pinduoduo.m2.core.a.R()) {
            com.xunmeng.el.v8.c.b.d(null);
        }
        this.bF = SystemClock.elapsedRealtime() - this.bD;
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        if (aVar != null) {
            aVar.ax(this.bQ, this.bR, this.bP);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void q() {
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        if (aVar != null) {
            aVar.j = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.a
    public void r() {
        com.xunmeng.pinduoduo.app_lego.a aVar = this.aN;
        if (aVar != null) {
            aVar.k = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.view.b
    public void y(JSONObject jSONObject) {
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, f7515a, false, 3979).f1422a && jSONObject != null) {
            try {
                if (jSONObject.has("title")) {
                    String optString = jSONObject.optString("title", null);
                    if (!TextUtils.isEmpty(optString)) {
                        A(optString);
                    }
                }
                if (jSONObject.has("shareInfo")) {
                    B(jSONObject.getJSONObject("shareInfo"));
                }
                if (jSONObject.has("page_context")) {
                    C(jSONObject.getJSONObject("page_context"));
                }
                if (jSONObject.has("navBarStyle")) {
                    z(jSONObject.getJSONObject("navBarStyle"));
                }
                if (jSONObject.has("pageName")) {
                    String optString2 = jSONObject.optString("pageName");
                    this.aN.q(optString2);
                    com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.c;
                    if (cVar != null) {
                        cVar.bz().a(optString2);
                        this.c.bB(this.aN.r());
                    }
                }
                com.xunmeng.pinduoduo.lego.v8.core.a bz = this.c.bz();
                if (bz instanceof ai) {
                    ai aiVar = (ai) bz;
                    if (jSONObject.has("pmm_app_id")) {
                        String optString3 = jSONObject.optString("pmm_app_id");
                        if (!TextUtils.isEmpty(optString3)) {
                            this.bQ = optString3;
                            aiVar.l(optString3);
                        }
                    }
                    if (jSONObject.has("pmm_biz_side")) {
                        String optString4 = jSONObject.optString("pmm_biz_side");
                        if (!TextUtils.isEmpty(optString4)) {
                            this.bR = optString4;
                            aiVar.m(optString4);
                        }
                    }
                    if (jSONObject.has("pmm_module_id")) {
                        int optInt = jSONObject.optInt("pmm_module_id");
                        this.bO = optInt;
                        aiVar.c(optInt);
                    }
                    if (jSONObject.has("pmm_custom_module_id")) {
                        int optInt2 = jSONObject.optInt("pmm_custom_module_id");
                        this.bP = optInt2;
                        aiVar.d(optInt2);
                    }
                    aiVar.w(true);
                    aiVar.v(true);
                    if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                        aiVar.u(true);
                    }
                }
                h hVar = this.av;
                if (hVar != null) {
                    hVar.a(jSONObject.optBoolean("hookOnBack", false));
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public void F(com.xunmeng.pinduoduo.interfaces.m mVar) {
    }

    @Override // com.xunmeng.pinduoduo.lego.service.a.a
    public void P(com.xunmeng.pinduoduo.lego.service.a.b bVar) {
        this.aZ = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(String str) {
        this.bb = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(com.aimi.android.common.interfaces.c cVar) {
        this.bf = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(boolean z) {
        this.by = z;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public int D() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public boolean K() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.l
    public boolean L() {
        return this.aG;
    }

    @Override // com.xunmeng.pinduoduo.lego.view.b
    public com.xunmeng.pinduoduo.lego.view.a Q() {
        return this.bj;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.e
    /* renamed from: S */
    public com.xunmeng.pinduoduo.lego.v8.core.c ab() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void setGoTopViewPosition() {
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment
    public boolean t_() {
        return true;
    }
}
