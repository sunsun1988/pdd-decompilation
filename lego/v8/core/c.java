package com.xunmeng.pinduoduo.lego.v8.core;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.lego.v8.component.e;
import com.xunmeng.pinduoduo.lego.v8.core.ak;
import com.xunmeng.pinduoduo.lego.v8.utils.promise.LePromise;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.utils.ThrowableUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static com.xunmeng.pinduoduo.lego.dependency.h du = new com.xunmeng.pinduoduo.lego.dependency.h() { // from class: com.xunmeng.pinduoduo.lego.v8.core.c.1
        @Override // com.xunmeng.pinduoduo.lego.dependency.h
        public ab a(c cVar) {
            return new m();
        }

        @Override // com.xunmeng.pinduoduo.lego.dependency.h
        public ab b() {
            return new m();
        }
    };
    private static com.xunmeng.pinduoduo.lego.dependency.d dv = new com.xunmeng.pinduoduo.lego.dependency.d() { // from class: com.xunmeng.pinduoduo.lego.v8.core.c.2
        @Override // com.xunmeng.pinduoduo.lego.dependency.d
        public com.xunmeng.el.v8.a.b a(c cVar) {
            return new com.xunmeng.el.v8.a.a();
        }
    };
    private static com.xunmeng.pinduoduo.lego.dependency.f dw = new com.xunmeng.pinduoduo.lego.dependency.f() { // from class: com.xunmeng.pinduoduo.lego.v8.core.c.3
        @Override // com.xunmeng.pinduoduo.lego.dependency.f
        public s a(c cVar) {
            return new o();
        }
    };
    private static Map<String, Map<String, LePromise>> dx = new HashMap();
    private static Boolean ea;
    private static int eb;
    private static boolean ec;
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long N;
    public int O;
    public int P;
    public com.xunmeng.pinduoduo.lego.service.n Q;
    public f R;
    public an S;
    public PddHandler T;
    public long U;
    public long V;
    public long W;
    public long X;
    public long Y;
    public float Z;

    /* renamed from: a  reason: collision with root package name */
    public int f16842a;
    public long aa;
    public long ab;
    public long ac;
    public int ad;
    public long ae;
    public ao af;
    boolean ag;
    List<d> ah;
    public String ai;
    public String aj;
    public List<String> ak;
    public boolean b;
    Fragment c;
    Context d;
    private Object dA;
    private com.xunmeng.pinduoduo.lego.v8.view.b.a dB;
    private volatile String dC;
    private String dD;
    private boolean dE;
    private int dF;
    private double dG;
    private boolean dH;
    private WeakReference<com.xunmeng.pinduoduo.lego.v8.component.a> dI;
    private Map<String, WeakReference<com.xunmeng.pinduoduo.lego.v8.component.a>> dJ;
    private Set<WeakReference<com.xunmeng.pinduoduo.lego.v8.component.u>> dK;
    private com.xunmeng.el.v8.a.b dL;
    private com.xunmeng.pinduoduo.lego.v8.d.a dM;
    private ac dN;
    private aa dO;
    private com.xunmeng.pinduoduo.lego.v8.core.a dP;
    private com.xunmeng.el.v8.core.a dQ;
    private k dR;
    private JSONObject dS;
    private Map<String, Boolean> dT;
    private int dU;
    private JSONObject dV;
    private Set<b> dW;
    private Object dX;
    private Object dY;
    private boolean dZ;
    private int dp;
    private int dq;
    private int[] dr;
    private int[] ds;
    private int dt;
    private String dy;
    private Object dz;
    public long e;
    private boolean ed;
    private ab ee;
    private ab ef;
    private String eg;
    private af eh;
    private volatile com.xunmeng.pinduoduo.lego.v8.utils.d ei;
    private String ej;
    private ak ek;
    private boolean el;
    private SparseArray<com.xunmeng.pinduoduo.lego.v8.parser.am> em;
    private Map<String, e.a> en;
    private s eo;
    private ae ep;
    private Map eq;
    private List<MainIdleTask> er;
    private volatile String es;
    private volatile boolean et;
    private com.xunmeng.pinduoduo.lego.service.g eu;
    private RunnableC0701c ev;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        private Context c;
        private Fragment d;

        public c b() {
            c cVar = new c(this.c);
            cVar.cB(this.d);
            return cVar;
        }

        private a(Context context) {
            this.c = context;
        }

        public a a(Fragment fragment) {
            this.d = fragment;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.core.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class RunnableC0701c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<c> f16843a;
        volatile boolean b;
        volatile boolean c;

        void d() {
            this.b = true;
            f();
        }

        void e() {
            this.b = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            this.c = false;
            if (this.b && (cVar = this.f16843a.get()) != null && com.xunmeng.pinduoduo.aop_defensor.l.R("cm2", cVar.az())) {
                cVar.dm();
                f();
            }
        }

        private void f() {
            if (this.c) {
                return;
            }
            com.xunmeng.pinduoduo.lego.a.h("LegoContext.NextTrack", this, com.xunmeng.pinduoduo.m2.core.a.B());
            this.c = true;
        }

        RunnableC0701c(c cVar) {
            this.f16843a = new WeakReference<>(cVar);
        }
    }

    public c(Context context) {
        this(context, null);
    }

    public void aP() {
        this.el = false;
    }

    public void al() {
        this.dp = 0;
        this.dq = 0;
        if (com.xunmeng.pinduoduo.m2.core.a.p()) {
            for (int i = 0; i < 4; i++) {
                this.dr[i] = 0;
                this.ds[i] = 0;
            }
        }
    }

    public void bF() {
        this.dI = null;
    }

    public void be(String str) {
        ew(0, str);
    }

    public synchronized Object cA(Object obj) {
        Parser.Node node = null;
        if (cf() == null) {
            return null;
        }
        if (cf().c.E()) {
            return null;
        }
        if (this.dE) {
            return null;
        }
        com.xunmeng.pinduoduo.lego.log.d.f("LegoContext", "execute onError function");
        Object cl = cl(10);
        if (cl instanceof com.xunmeng.pinduoduo.m2.core.ah) {
            com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) cl;
            try {
                this.dE = true;
                if (obj instanceof com.xunmeng.pinduoduo.m2.core.ah) {
                    com.xunmeng.pinduoduo.m2.core.ah o = cf().o(ahVar, (com.xunmeng.pinduoduo.m2.core.ah) obj);
                    this.dE = false;
                    return o;
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.lego.log.d.d("LegoContext", "execute onError function error M2", e);
            }
            this.dE = false;
        } else {
            if (cl instanceof Parser.Node) {
                node = (Parser.Node) cl;
            }
            if (node != null) {
                try {
                    this.dE = true;
                    if (obj instanceof Parser.Node) {
                        Parser.Node q = cf().q(node, (Parser.Node) obj);
                        this.dE = false;
                        return q;
                    }
                } catch (Exception e2) {
                    com.xunmeng.pinduoduo.lego.log.d.d("LegoContext", "execute onError function error M1", e2);
                }
                this.dE = false;
            }
        }
        return Parser.Node.undefinedNode();
    }

    public void cT() {
        this.et = true;
    }

    public synchronized Object cl(Object obj) {
        return com.xunmeng.pinduoduo.aop_defensor.l.h(this.eq, obj);
    }

    public synchronized void cm(Object obj) {
        this.eq.remove(obj);
    }

    public synchronized void cn(Object obj, Object obj2) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.eq, obj, obj2);
    }

    public Object cv(int i) {
        return eD(i, null);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        int f16844a;
        long b;

        d(int i, long j) {
            this.f16844a = i;
            this.b = j;
        }
    }

    public static a cS(Context context) {
        return new a(context);
    }

    private boolean eB() {
        Boolean bool = ea;
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool) == this.dZ) {
            return false;
        }
        ea = Boolean.valueOf(this.dZ);
        return true;
    }

    private boolean eC() {
        boolean z;
        int i;
        Configuration configuration = this.d.getResources().getConfiguration();
        if (configuration.smallestScreenWidthDp < configuration.screenWidthDp) {
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            i = configuration.densityDpi;
        } else {
            i = 0;
        }
        Boolean bool = ea;
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool) == this.dZ && z == ec && i == eb) {
            return false;
        }
        PLog.logI("LegoV8.LegoContext", "needInitDisplayMetrics spiltWindow " + z + ", inSplitWindow is " + ec + ", densityDpi is " + i + ", displayDensityDpi is " + eb + ", preLandScape is " + ea, "0");
        ea = Boolean.valueOf(this.dZ);
        ec = z;
        eb = i;
        return true;
    }

    private Object eE(d dVar, JSONObject jSONObject) {
        if (dVar == null) {
            return Parser.Node.undefinedNode();
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("time", dVar.b);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return cx(dVar.f16844a, jSONObject);
    }

    private String eF() {
        Object cl = cl("routerUrl");
        if (cl instanceof String) {
            return com.xunmeng.pinduoduo.aop_defensor.q.a(com.xunmeng.pinduoduo.aop_defensor.r.a((String) cl), "lego_ssr_api");
        }
        return null;
    }

    private String eG() {
        Object cl = cl("routerUrl");
        if (cl instanceof String) {
            return com.xunmeng.pinduoduo.aop_defensor.q.a(com.xunmeng.pinduoduo.aop_defensor.r.a((String) cl), "pageName");
        }
        return null;
    }

    private String eI() {
        if (!TextUtils.isEmpty(this.aj)) {
            return this.aj;
        }
        com.xunmeng.pinduoduo.lego.service.n nVar = this.Q;
        if (nVar != null && nVar.f16755a) {
            return this.Q.f();
        }
        return ey();
    }

    private boolean eJ(String str, boolean z) {
        boolean g;
        if (this.dT.containsKey(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(this.dT, str));
        }
        if (this.dS.has(str)) {
            g = this.dS.optBoolean(str);
        } else {
            g = com.xunmeng.pinduoduo.lego.v8.utils.k.g(str, z, eI());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.dT, str, Boolean.valueOf(g));
        return g;
    }

    private RunnableC0701c eK() {
        if (this.ev == null) {
            this.ev = new RunnableC0701c(this);
        }
        return this.ev;
    }

    private static boolean eL(Context context) {
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return true;
        }
        return false;
    }

    private void ex() {
        if (!TextUtils.isEmpty(this.ej) && this.ei != null) {
            this.ei.g(this.ej);
        }
    }

    private void ez() {
        boolean z;
        this.dL = dv.a(this);
        if (this.d.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        this.dZ = z;
        if (com.xunmeng.pinduoduo.m2.core.a.D()) {
            eA();
        } else {
            com.xunmeng.pinduoduo.lego.v8.utils.b.r(this.d);
        }
        this.eh = new af(this);
    }

    public boolean aK() {
        if (this.ek != null) {
            return true;
        }
        return false;
    }

    public ak aL() {
        if (this.ek == null) {
            this.ek = new ak.a();
        }
        return this.ek;
    }

    public boolean aQ() {
        return eH("ab_lego_android_graymode_6750", false);
    }

    public boolean aR() {
        return eH("ab_lego_android_fixtouchpage_6570", false);
    }

    public boolean aS() {
        return eH("ab_lego_android_disable_measure_fix_6620", true);
    }

    public boolean aT() {
        return eH("ab_lego_report_m1_deprecated_6900", !TextUtils.isEmpty(this.ai));
    }

    public boolean aU() {
        return eH("ab_lego_android_use_fetch_callback_with_extra_6690", true);
    }

    public boolean aV() {
        return eH("ab_lego_enable_image_set_6830", false);
    }

    public boolean aX() {
        return eH("ab_lego_android_depre_merge_attri_6920", false);
    }

    public boolean aY() {
        return eH("ab_lego_android_add_onload_callback_Base64_6690", false);
    }

    public boolean aZ() {
        return eH("ab_lego_fix_video_reuse_6510", false);
    }

    public void am() {
        this.dp++;
        this.dq++;
    }

    public void an() {
        this.dp++;
    }

    public void ao(int i) {
        this.dp++;
        this.dq++;
        int[] iArr = this.dr;
        iArr[i] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i) + 1;
        int[] iArr2 = this.ds;
        iArr2[i] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i) + 1;
    }

    public void ap(int i) {
        this.dp++;
        int[] iArr = this.dr;
        iArr[i] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i) + 1;
    }

    public float aq() {
        int i = this.dp;
        if (i == 0) {
            return -1.0f;
        }
        return (this.dq * 1.0f) / i;
    }

    public float ar(int i) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.b(this.dr, i) == 0) {
            return -1.0f;
        }
        return (com.xunmeng.pinduoduo.aop_defensor.l.b(this.ds, i) * 1.0f) / com.xunmeng.pinduoduo.aop_defensor.l.b(this.dr, i);
    }

    public String as() {
        String str = "29504." + this.dF;
        this.dF++;
        return str;
    }

    public void au(String str, String str2) {
        this.dC = str;
        this.dD = str2;
    }

    public boolean aw() {
        return eH("ab_lego_fix_onScroll_6180", false);
    }

    public String az() {
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar == null) {
            return "unknown";
        }
        return aVar.c.t();
    }

    public String bC() {
        if (TextUtils.isEmpty(this.dy)) {
            return eG();
        }
        return this.dy;
    }

    public void bE(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        this.dI = new WeakReference<>(aVar);
    }

    public com.xunmeng.pinduoduo.lego.v8.component.a bH(String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.dJ, str) == null) {
            return null;
        }
        return (com.xunmeng.pinduoduo.lego.v8.component.a) ((WeakReference) com.xunmeng.pinduoduo.aop_defensor.l.h(this.dJ, str)).get();
    }

    public com.xunmeng.pinduoduo.lego.v8.d.a bN() {
        if (this.dM == null) {
            this.dM = new com.xunmeng.pinduoduo.lego.v8.d.a(this);
        }
        return this.dM;
    }

    public void bS() {
        f fVar;
        for (WeakReference<com.xunmeng.pinduoduo.lego.v8.component.u> weakReference : this.dK) {
            com.xunmeng.pinduoduo.lego.v8.component.u uVar = weakReference.get();
            if (uVar != null) {
                uVar.o();
            }
        }
        if (Build.VERSION.SDK_INT >= 16 && (fVar = this.R) != null) {
            fVar.f();
        }
        PddHandler pddHandler = this.T;
        if (pddHandler != null) {
            pddHandler.removeMessages(0);
        }
        cq();
        k kVar = this.dR;
        if (kVar != null) {
            kVar.e();
        }
        RunnableC0701c runnableC0701c = this.ev;
        if (runnableC0701c != null) {
            runnableC0701c.e();
        }
    }

    public void bT() {
        f fVar;
        for (WeakReference<com.xunmeng.pinduoduo.lego.v8.component.u> weakReference : this.dK) {
            com.xunmeng.pinduoduo.lego.v8.component.u uVar = weakReference.get();
            if (uVar != null) {
                uVar.o();
            }
        }
        if (Build.VERSION.SDK_INT >= 16 && (fVar = this.R) != null) {
            fVar.f();
        }
        PddHandler pddHandler = this.T;
        if (pddHandler != null) {
            pddHandler.removeMessages(0);
        }
        cq();
        bl().v();
        k kVar = this.dR;
        if (kVar != null) {
            kVar.e();
        }
        Set<b> set = this.dW;
        if (set != null) {
            for (b bVar : set) {
                bVar.d();
            }
            this.dW.clear();
        }
        if (this.dY != null) {
            com.xunmeng.pinduoduo.lego.dependency.a.g().J(this);
        }
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null) {
            aVar.e = true;
            if (this.dQ.c != null) {
                this.dQ.c.q = true;
            }
        }
        RunnableC0701c runnableC0701c = this.ev;
        if (runnableC0701c != null) {
            runnableC0701c.e();
        }
        this.dQ.E();
        PLog.logI("LegoV8", "call onLegoPageDestroy: " + this, "0");
    }

    public void bU() {
        for (WeakReference<com.xunmeng.pinduoduo.lego.v8.component.u> weakReference : this.dK) {
            com.xunmeng.pinduoduo.lego.v8.component.u uVar = weakReference.get();
            if (uVar != null && !uVar.q()) {
                uVar.n();
            }
        }
        Set<b> set = this.dW;
        if (set != null) {
            for (b bVar : set) {
                bVar.d();
            }
        }
    }

    public void bV(b bVar) {
        if (this.dW == null) {
            this.dW = new android.support.v4.util.b();
        }
        this.dW.add(bVar);
    }

    public void bW(b bVar) {
        Set<b> set = this.dW;
        if (set != null) {
            set.remove(bVar);
        }
    }

    public void bX(com.xunmeng.pinduoduo.lego.v8.component.u uVar) {
        this.dK.add(new WeakReference<>(uVar));
    }

    public boolean bY() {
        if (this.dK.size() > 0) {
            return true;
        }
        return false;
    }

    public int bZ() {
        if (this.dG == 0.0d) {
            eA();
        }
        if (this.dZ) {
            return Math.max(this.O, this.P);
        }
        return this.O;
    }

    public boolean ba() {
        return eH("ab_lego_fix_memo_attach_6900", false);
    }

    public boolean bb() {
        return eH("ab_lego_android_use_async_fetch_6750", false);
    }

    public com.xunmeng.pinduoduo.lego.v8.parser.am bd(int i) {
        SparseArray<com.xunmeng.pinduoduo.lego.v8.parser.am> sparseArray = this.em;
        if (sparseArray != null) {
            return sparseArray.get(i);
        }
        return null;
    }

    public void bf(int i) {
        ae aeVar;
        SparseArray<com.xunmeng.pinduoduo.lego.v8.parser.am> sparseArray = this.em;
        if ((sparseArray != null && sparseArray.get(i) != null) || (aeVar = this.ep) == null) {
            return;
        }
        ew(i, aeVar.l(i));
    }

    public void bg(String str, String str2, aa aaVar) {
        this.ai = str;
        this.aj = str2;
        this.dO = aaVar;
    }

    public void bh(String str, e.a aVar) {
        if (this.en == null) {
            this.en = new HashMap();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.en, str, aVar);
    }

    public e.a bi(String str) {
        if (this.en == null) {
            this.en = new HashMap();
        }
        return (e.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.en, str);
    }

    public int bj(String str) {
        if (this.ak == null) {
            this.ak = new ArrayList(3);
        }
        int indexOf = this.ak.indexOf(str);
        if (indexOf >= 0) {
            return indexOf;
        }
        try {
            Class<?> cls = Class.forName(str);
            bh(str, (e.a) cls.getDeclaredMethod("createComponentBuilder", new Class[0]).invoke(cls, new Object[0]));
            this.ak.add(str);
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.ak) - 1;
        } catch (Exception unused) {
            com.xunmeng.pinduoduo.lego.log.d.c("LegoV8.LegoContext", "registerComponentIndex createCustomElement %s, register fail, please check the class exist and proguard-keeped", str);
            bz().f(this, bI(), 1002, com.xunmeng.pinduoduo.aop_defensor.h.h("registerComponentIndex createCustomElement %s, register fail, please check the class exist and proguard-keeped", str));
            return -1;
        }
    }

    public String bk(int i) {
        List<String> list = this.ak;
        if (list == null || i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return null;
        }
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ak, i);
    }

    public s bl() {
        if (this.eo == null) {
            this.eo = dw.a(this);
        }
        return this.eo;
    }

    public String bq(int i) {
        ae aeVar = this.ep;
        if (aeVar != null) {
            return aeVar.k(i);
        }
        return null;
    }

    public LePromise br(int i) {
        ae aeVar = this.ep;
        if (aeVar != null) {
            return aeVar.m(i);
        }
        return null;
    }

    public void bt(com.xunmeng.pinduoduo.lego.service.n nVar) {
        this.Q = nVar;
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null) {
            aVar.h(aE().h());
            this.dQ.B(aJ());
        }
    }

    public void bu(com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        this.ei = dVar;
        ex();
    }

    public void bv(String str) {
        this.ej = str;
        ex();
    }

    public com.xunmeng.pinduoduo.lego.v8.utils.d bw() {
        if (this.ei == null) {
            this.ei = new com.xunmeng.pinduoduo.lego.v8.utils.j(com.xunmeng.pinduoduo.lego.v8.utils.k.h());
            ex();
        }
        return this.ei;
    }

    public void bx(ac acVar) {
        ac acVar2 = this.dN;
        if ((acVar2 instanceof q) && acVar != null) {
            acVar.ai(acVar2);
            this.dN = acVar;
        }
    }

    public Map<String, LePromise> cD() {
        if (TextUtils.isEmpty(this.eg)) {
            return Collections.emptyMap();
        }
        if (!dx.containsKey(this.eg)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(dx, this.eg, new HashMap());
        }
        return (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(dx, this.eg);
    }

    public long cF() {
        return this.dN.x();
    }

    public Map<String, Object> cG() {
        return this.dN.y();
    }

    public String cI() {
        if (!TextUtils.isEmpty(this.aj)) {
            return this.aj;
        }
        com.xunmeng.pinduoduo.lego.service.n nVar = this.Q;
        if (nVar != null) {
            return nVar.f();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String cJ() {
        if (!TextUtils.isEmpty(this.ai)) {
            return this.ai;
        }
        com.xunmeng.pinduoduo.lego.service.n nVar = this.Q;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public String cK() {
        if (!TextUtils.isEmpty(this.ej)) {
            return this.ej;
        }
        String eF = eF();
        if (!TextUtils.isEmpty(eF)) {
            this.ej = eF;
            ex();
        }
        return this.ej;
    }

    public String cL() {
        if (TextUtils.isEmpty(this.es)) {
            String cK = cK();
            if (TextUtils.isEmpty(cK) && (cl("routerUrl") instanceof String)) {
                cK = (String) cl("routerUrl");
            }
            this.es = cK + "#" + cI();
        }
        return this.es;
    }

    public String cM() {
        try {
            return this.dQ.c.u();
        } catch (Exception unused) {
            return null;
        }
    }

    public String cN() {
        int i;
        try {
            if (this.dQ.b && this.dQ.f2819a != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return this.dQ.f2819a.getCallStack();
                }
                if (com.xunmeng.pinduoduo.m2.core.a.T() && (i = this.dQ.f2819a.callingRootFunction) != 0) {
                    return "[" + ((int) ((short) (i >>> 16))) + "," + ((int) ((short) (i & 65535))) + ",0]";
                }
                return null;
            }
            com.xunmeng.el.v8.core.a aVar = this.dQ;
            if (aVar != null && aVar.c != null) {
                return this.dQ.c.v();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void cZ(boolean z) {
        String str;
        if (z) {
            str = "app进入前台";
        } else {
            str = "app进入后台";
        }
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.LegoContext", str);
        if (this.R != null && Build.VERSION.SDK_INT >= 16 && aO()) {
            this.R.j(z);
        }
    }

    public int ca() {
        if (this.dG == 0.0d) {
            eA();
        }
        if (this.dZ) {
            return Math.min(this.O, this.P);
        }
        return this.P;
    }

    public double cb() {
        if (this.dG == 0.0d) {
            eA();
        }
        return this.dG;
    }

    public void cc() {
        this.dG = 0.0d;
    }

    public void cd() {
        if (this.dQ != null && com.xunmeng.pinduoduo.m2.core.a.Q()) {
            com.xunmeng.pinduoduo.lego.log.d.b("LegoV8.LegoContext", "cannot initExpression more than once");
            com.xunmeng.pinduoduo.lego.v8.core.a aVar = this.dP;
            if (aVar != null) {
                aVar.g(this, bI(), 130007, "cannot initExpression more than once", ThrowableUtils.getStackTraceMap(this));
            }
            if (aJ()) {
                throw new IllegalStateException("cannot initExpression more than once");
            }
        }
        if (this.dQ != null) {
            if (com.xunmeng.pinduoduo.m2.core.a.O()) {
                bS();
            }
            this.dQ.E();
        }
        this.dQ = new com.xunmeng.el.v8.core.a(this, bM());
    }

    public void ce() {
        if (this.dQ != null) {
            if (com.xunmeng.pinduoduo.m2.core.a.O()) {
                bS();
            }
            this.dQ.E();
        }
        this.dQ = new com.xunmeng.el.v8.core.a(this, bM());
    }

    public VMState cg() {
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null) {
            return aVar.f2819a;
        }
        return null;
    }

    public int ch(com.xunmeng.pinduoduo.lego.v8.core.d dVar) {
        if (Build.VERSION.SDK_INT >= 16) {
            if (this.R == null) {
                this.R = new f(cL(), aO());
                if (aO()) {
                    com.xunmeng.pinduoduo.lego.dependency.a.g().I(this);
                }
            }
            return this.R.h(dVar);
        }
        dVar.d();
        return 0;
    }

    public int ci(int i) {
        f fVar;
        if (Build.VERSION.SDK_INT >= 16 && (fVar = this.R) != null) {
            return fVar.i(i);
        }
        return i;
    }

    public k cj() {
        if (this.dR == null) {
            this.dR = new k();
        }
        return this.dR;
    }

    public void co(MainIdleTask mainIdleTask) {
        if (mainIdleTask != null) {
            if (this.er == null) {
                this.er = new ArrayList();
            }
            this.er.add(mainIdleTask);
        }
    }

    public void cp(MainIdleTask mainIdleTask) {
        List<MainIdleTask> list;
        if (mainIdleTask != null && (list = this.er) != null) {
            list.remove(mainIdleTask);
        }
    }

    public void cq() {
        List<MainIdleTask> list = this.er;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ThreadPool.getInstance().removeMainIdleHandler((MainIdleTask) V.next());
            }
        }
    }

    public void cr(Context context) {
        this.d = context;
        bl().t(context);
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null) {
            aVar.g(context);
        }
    }

    public ab ct() {
        if (this.ee == null) {
            this.ee = du.b();
        }
        return this.ee;
    }

    public ab cu() {
        if (this.ef == null) {
            this.ef = du.a(this);
        }
        PLog.logI("LegoV8", "getLocalStorage: " + this.ef, "0");
        return this.ef;
    }

    public Object cy(int i, JSONObject... jSONObjectArr) {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.exp", "executeRegisterFunction: " + i);
        Object cl = cl(Integer.valueOf(i));
        if (cl instanceof com.xunmeng.pinduoduo.m2.core.ah) {
            try {
                return cf().c.V((com.xunmeng.pinduoduo.m2.core.ah) cl, jSONObjectArr);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = bw();
                bw.e("LegoVMBasicEvent:" + i, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        } else {
            Parser.Node node = null;
            if (cl instanceof Parser.Node) {
                node = (Parser.Node) cl;
            }
            if (node != null) {
                try {
                    return cf().m(node, jSONObjectArr);
                } catch (Exception e2) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw2 = bw();
                    bw2.e("LegoVMBasicEvent:" + i, com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
                }
            }
        }
        return Parser.Node.undefinedNode();
    }

    public Object cz(String str, Object obj) {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.exp", "executeRegisterFunction: " + str);
        Object cl = cl(str);
        if (cl instanceof com.xunmeng.pinduoduo.m2.core.ah) {
            try {
                return cf().o((com.xunmeng.pinduoduo.m2.core.ah) cl, com.xunmeng.el.v8.c.a.e(obj));
            } catch (Exception e) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = bw();
                bw.e("LegoVMBasicEvent:" + str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        } else {
            Parser.Node node = null;
            if (cl instanceof Parser.Node) {
                node = (Parser.Node) cl;
            }
            if (node != null) {
                try {
                    return cf().q(node, com.xunmeng.el.v8.c.a.d(obj));
                } catch (Exception e2) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw2 = bw();
                    bw2.e("LegoVMBasicEvent:" + str, com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
                }
            }
        }
        return Parser.Node.undefinedNode();
    }

    public boolean da() {
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null && aVar.c != null) {
            return this.dQ.c.b;
        }
        return false;
    }

    public boolean db() {
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null) {
            return aVar.b;
        }
        return false;
    }

    public boolean dc() {
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null && aVar.c != null) {
            return this.dQ.c.Z();
        }
        return true;
    }

    public void de(int i) {
        this.dt = Math.max(this.dt, i);
    }

    public boolean di() {
        return eH("ab_lego_enable_successive_track_6890", false);
    }

    public boolean dj() {
        return eH("ab_lego_enable_fix_json_parser_7000", false);
    }

    public void dl() {
        if (this.ev != null && di()) {
            eK().e();
        }
    }

    public void dm() {
        aa aaVar = this.dO;
        if (aaVar != null) {
            aaVar.u(this);
            return;
        }
        ac acVar = this.dN;
        if (acVar != null) {
            acVar.ay(this);
        }
    }

    public int[] dn() {
        com.xunmeng.el.v8.core.a aVar = this.dQ;
        if (aVar != null && aVar.f2819a != null) {
            return this.dQ.f2819a.getMemoryInfo();
        }
        return null;
    }

    /* renamed from: do  reason: not valid java name */
    public void m24do() {
        com.xunmeng.pinduoduo.lego.v8.view.b.a aVar = this.dB;
        if (aVar != null && aVar.isShowing() && !eL(this.d)) {
            this.dB.e();
        }
    }

    private c(Context context, Fragment fragment) {
        this.dr = new int[4];
        this.ds = new int[4];
        this.dA = com.xunmeng.pinduoduo.lego.dependency.a.g().i();
        this.dE = false;
        this.dF = 100;
        this.dJ = new HashMap();
        this.dK = new HashSet();
        this.dN = new q();
        this.dP = new ai();
        this.S = new an();
        this.dS = new JSONObject();
        this.dT = new HashMap(32);
        this.U = 0L;
        this.V = 0L;
        this.W = 0L;
        this.X = 0L;
        this.Y = 0L;
        this.Z = 0.0f;
        this.aa = 0L;
        this.ab = 0L;
        this.ac = 0L;
        this.dU = -1;
        this.ad = 0;
        this.af = new ao();
        this.dZ = false;
        this.ed = false;
        this.ah = new ArrayList();
        this.el = true;
        this.eq = new HashMap();
        this.et = false;
        this.d = context;
        this.c = fragment;
        ez();
    }

    public static boolean aJ() {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().e();
    }

    private void eA() {
        Context bI = bI();
        if (bI == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Nh", "0");
            return;
        }
        boolean z = false;
        if (com.xunmeng.pinduoduo.m2.core.a.R()) {
            if (eC()) {
                com.xunmeng.el.v8.c.b.c(bI);
                z = true;
            }
            this.O = com.xunmeng.pinduoduo.lego.v8.utils.b.b(bI()).widthPixels;
            this.P = com.xunmeng.pinduoduo.lego.v8.utils.b.b(bI()).heightPixels;
            double d2 = this.O;
            Double.isNaN(d2);
            this.dG = d2 / 375.0d;
            bw().i("LegoV8.LegoContext", "reComputeDynamicRatioNew: realInit is " + z + " dynamicRatio is , " + this.dG + ", screenWidth is " + this.O);
        }
        if (eB()) {
            com.xunmeng.el.v8.c.b.c(bI);
            z = true;
        }
        this.O = com.xunmeng.pinduoduo.lego.v8.utils.b.b(bI()).widthPixels;
        this.P = com.xunmeng.pinduoduo.lego.v8.utils.b.b(bI()).heightPixels;
        double d22 = this.O;
        Double.isNaN(d22);
        this.dG = d22 / 375.0d;
        bw().i("LegoV8.LegoContext", "reComputeDynamicRatioNew: realInit is " + z + " dynamicRatio is , " + this.dG + ", screenWidth is " + this.O);
    }

    private Object eD(int i, JSONObject jSONObject) {
        d dVar = new d(i, System.currentTimeMillis());
        if (this.ag) {
            return eE(dVar, jSONObject);
        }
        this.ah.add(dVar);
        if (i == 1) {
            this.ag = true;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ah);
                while (V.hasNext()) {
                    eE((d) V.next(), null);
                }
                this.ah.clear();
            }
        } else if (i == 16) {
            this.ag = false;
            this.ah.add(dVar);
        }
        return Parser.Node.undefinedNode();
    }

    private boolean eH(String str, boolean z) {
        return eJ(str, z);
    }

    private void ew(int i, String str) {
        com.xunmeng.pinduoduo.lego.v8.parser.am c;
        if (TextUtils.isEmpty(str) || (c = com.xunmeng.pinduoduo.lego.v8.parser.am.c(str, this)) == null) {
            return;
        }
        if (this.em == null) {
            this.em = new SparseArray<>();
        }
        this.em.put(i, c);
    }

    private String ey() {
        String bC = bC();
        if (!TextUtils.isEmpty(bC)) {
            return bC;
        }
        return cK();
    }

    public boolean aW() {
        return eH("ab_lego_android_use_new_create_element_6880", bJ());
    }

    public boolean bD(String str, com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        if (TextUtils.isEmpty(str) || com.xunmeng.pinduoduo.aop_defensor.l.I(this.dJ, str, new WeakReference(aVar)) != null) {
            return false;
        }
        return true;
    }

    public WeakReference<com.xunmeng.pinduoduo.lego.v8.component.a> bG(String str, com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        if (!TextUtils.isEmpty(str) && bH(str) == aVar) {
            return this.dJ.remove(str);
        }
        return null;
    }

    public boolean bJ() {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().e();
    }

    public Fragment bL() {
        return bl().p();
    }

    public long bc() {
        String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego_delay_vm_release_time", com.pushsdk.a.d);
        if (TextUtils.isEmpty(v)) {
            return VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
        }
        return com.xunmeng.el.v8.c.f.b(v, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
    }

    public Object bn() {
        return bl().l(false);
    }

    public void bs(Object obj) {
        bl().n(obj);
    }

    public void cE(String str) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, 111122, this.ej, null, "不支持location.replace，请使用jsapi JSNavigation.replace", null, null, null, null);
        bw().e("LegoV8.LegoContext", "不支持location.replace，请使用jsapi JSNavigation.replace");
        if (this.dA != null) {
            com.xunmeng.pinduoduo.lego.dependency.a.g().j(this.dA, str);
        }
    }

    public String cH() {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().h(this);
    }

    public int ck(Object obj) {
        return bl().m(obj);
    }

    public void cs(c cVar) {
        boolean z;
        if (com.xunmeng.pinduoduo.m2.core.a.D()) {
            if (this.dG == cVar.dG && this.dZ == cVar.dZ) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = bw();
                bw.i("LegoV8.LegoContext", "update dynamic ratio before is " + this.dG + ", new is " + cVar.dG);
            }
            this.dZ = cVar.dZ;
            this.dG = cVar.dG;
            this.O = cVar.O;
            this.P = cVar.P;
            if (z && db() && aW()) {
                VMState.updateDynamicScreenRatio(cg());
            }
        }
        cVar.bT();
    }

    public Object cw(int i, JSONObject jSONObject) {
        return eD(i, jSONObject);
    }

    public Object cx(int i, JSONObject jSONObject) {
        Object cl = cl(Integer.valueOf(i));
        if (cl instanceof com.xunmeng.pinduoduo.m2.core.ah) {
            com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) cl;
            try {
                com.xunmeng.el.v8.core.a cf = cf();
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                return cf.n(ahVar, jSONObject);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = bw();
                bw.e("LegoVMBasicEvent:" + i, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        } else {
            Parser.Node node = null;
            if (cl instanceof Parser.Node) {
                node = (Parser.Node) cl;
            }
            if (node != null) {
                try {
                    com.xunmeng.el.v8.core.a cf2 = cf();
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    return cf2.k(node, jSONObject);
                } catch (Exception e2) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw2 = bw();
                    bw2.e("LegoVMBasicEvent:" + i, com.xunmeng.pinduoduo.aop_defensor.l.s(e2));
                }
            }
        }
        return Parser.Node.undefinedNode();
    }

    public void dk() {
        if (di()) {
            eK().d();
        }
    }

    public static void aA(com.xunmeng.pinduoduo.lego.dependency.f fVar) {
        dw = fVar;
    }

    public static void ax(com.xunmeng.pinduoduo.lego.dependency.h hVar) {
        du = hVar;
    }

    public static void ay(com.xunmeng.pinduoduo.lego.dependency.d dVar) {
        dv = dVar;
    }

    public void aB(com.xunmeng.pinduoduo.lego.v8.view.b.a aVar) {
        this.dB = aVar;
    }

    public void aG(boolean z) {
        this.dZ = z;
    }

    public void aI(boolean z) {
        this.ed = z;
    }

    public void aN(Object obj) {
        this.dX = obj;
    }

    public void bA(com.xunmeng.pinduoduo.lego.v8.core.a aVar) {
        this.dP = aVar;
    }

    public void bB(String str) {
        this.dy = str;
    }

    public void bO(Object obj) {
        this.dz = obj;
    }

    public void bR(Object obj) {
        this.dA = obj;
    }

    public void bo(ae aeVar) {
        this.ep = aeVar;
    }

    public void cB(Fragment fragment) {
        this.c = fragment;
    }

    public void cC(String str) {
        this.eg = str;
    }

    public void cP(int i) {
        this.dU = i;
    }

    public void cQ(JSONObject jSONObject) {
        this.dV = jSONObject;
    }

    public void cV(com.xunmeng.pinduoduo.lego.service.g gVar) {
        this.eu = gVar;
    }

    public void cX(Object obj) {
        this.dY = obj;
    }

    public void df(JSONObject jSONObject) {
        this.dS = jSONObject;
    }

    public void dh(boolean z) {
        this.dH = z;
    }

    public com.xunmeng.pinduoduo.lego.v8.view.b.a aC() {
        return this.dB;
    }

    public WeakReference<com.xunmeng.pinduoduo.lego.v8.component.a> aD() {
        return this.dI;
    }

    public com.xunmeng.pinduoduo.lego.service.n aE() {
        return this.Q;
    }

    public boolean aF() {
        return this.dZ;
    }

    public boolean aH() {
        return this.ed;
    }

    public Object aM() {
        return this.dX;
    }

    public boolean aO() {
        return this.el;
    }

    public String at() {
        return this.dC;
    }

    public String av() {
        return this.dD;
    }

    public Context bI() {
        return this.d;
    }

    public Fragment bK() {
        return this.c;
    }

    public com.xunmeng.el.v8.a.b bM() {
        return this.dL;
    }

    public Object bP() {
        return this.dz;
    }

    public Object bQ() {
        return this.dA;
    }

    public af bm() {
        return this.eh;
    }

    public ae bp() {
        return this.ep;
    }

    public ac by() {
        return this.dN;
    }

    public com.xunmeng.pinduoduo.lego.v8.core.a bz() {
        return this.dP;
    }

    public int cO() {
        return this.dU;
    }

    public JSONObject cR() {
        return this.dV;
    }

    public boolean cU() {
        return this.et;
    }

    public com.xunmeng.pinduoduo.lego.service.g cW() {
        return this.eu;
    }

    public Object cY() {
        return this.dY;
    }

    public com.xunmeng.el.v8.core.a cf() {
        return this.dQ;
    }

    public int dd() {
        return this.dt;
    }

    public boolean dg() {
        return this.dH;
    }
}
