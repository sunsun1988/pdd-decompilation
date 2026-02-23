package com.xunmeng.pinduoduo.lego.v8.view;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.LegoLifecycleObserver;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.core.al;
import com.xunmeng.pinduoduo.lego.v8.core.x;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.lego.c_m2.JSFunction;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;
import xmg.mobilebase.lego.c_m2.bridge.VmBinder;
import xmg.mobilebase.lego.c_m2.op.p;
import xmg.mobilebase.lego.c_m2.utils.ThrowableUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class InternalLegoView extends YogaLayoutV8 implements com.xunmeng.pinduoduo.lego.service.m, f {
    private static Paint J = null;
    private static int L = -1;
    private int K;

    /* renamed from: a  reason: collision with root package name */
    private x f16951a;
    private int aj;
    private int ak;
    private boolean al;
    private com.xunmeng.pinduoduo.lego.v8.core.c b;
    private boolean c;
    private Object d;
    private Parser.Node e;
    private boolean h;
    private DefaultLifecycleObserver p;
    private a q;
    private String r;
    private boolean s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements DefaultLifecycleObserver {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$onDestroy$0$InternalLegoView$1() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073NX", "0");
            InternalLegoView.this.n();
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            boolean z;
            InternalLegoView.this.u();
            if (InternalLegoView.this.b != null && InternalLegoView.this.b.db()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return;
            }
            long bc = InternalLegoView.this.b.bc();
            PLog.logI("LegoV8.view", "schedule release vm on page destroy, timeout " + bc, "0");
            com.xunmeng.pinduoduo.lego.a.h("InternalLegoView.registerLifeCycleObserver", new Runnable(this) { // from class: com.xunmeng.pinduoduo.lego.v8.view.a

                /* renamed from: a  reason: collision with root package name */
                private final InternalLegoView.AnonymousClass1 f16964a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16964a.lambda$onDestroy$0$InternalLegoView$1();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16964a = this;
                }
            }, bc);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onCreate(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.a(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onPause(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.d(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onResume(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.c(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStart(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.b(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStop(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.e(this, lifecycleOwner);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void p(float f);

        void q(float f, float f2);

        void r(float f);

        void s(float f);
    }

    public InternalLegoView(Context context) {
        this(context, (AttributeSet) null);
    }

    public InternalLegoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InternalLegoView(Context context, boolean z) {
        super(context, null, 0, z);
        this.c = true;
        this.s = true;
        this.al = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b implements p {
        private com.xunmeng.pinduoduo.lego.service.a b;
        private com.xunmeng.pinduoduo.lego.v8.g.a c;
        private com.xunmeng.pinduoduo.lego.v8.g.b d;

        @Override // xmg.mobilebase.lego.c_m2.op.p
        public VMTValue a(VMState vMState, VMTValue[] vMTValueArr) throws Exception {
            boolean z;
            Object a2;
            int length = vMTValueArr.length;
            if (this.b != null) {
                z = true;
            } else {
                z = false;
            }
            ArrayList arrayList = new ArrayList(length);
            for (VMTValue vMTValue : vMTValueArr) {
                if (z) {
                    a2 = xmg.mobilebase.lego.c_m2.a.c(vMState, vMTValue);
                } else {
                    a2 = xmg.mobilebase.lego.c_m2.a.a(vMState, vMTValue);
                }
                arrayList.add(a2);
            }
            Object obj = null;
            com.xunmeng.pinduoduo.lego.service.a aVar = this.b;
            if (aVar != null) {
                obj = aVar.a(arrayList, vMState.getContext().bI());
            } else {
                com.xunmeng.pinduoduo.lego.v8.g.a aVar2 = this.c;
                if (aVar2 != null) {
                    obj = aVar2.a(arrayList, vMState.getContext().bI());
                } else {
                    com.xunmeng.pinduoduo.lego.v8.g.b bVar = this.d;
                    if (bVar != null) {
                        obj = bVar.a(arrayList, vMState.getContext().bI());
                    }
                }
            }
            if (obj == null) {
                return VMTValue.E(vMState);
            }
            return xmg.mobilebase.lego.c_m2.a.e(vMState, obj);
        }

        private b(com.xunmeng.pinduoduo.lego.service.a aVar) {
            this.b = aVar;
        }

        private b(com.xunmeng.pinduoduo.lego.v8.g.a aVar) {
            this.c = aVar;
        }

        private b(com.xunmeng.pinduoduo.lego.v8.g.b bVar) {
            this.d = bVar;
        }

        /* synthetic */ b(com.xunmeng.pinduoduo.lego.service.a aVar, AnonymousClass1 anonymousClass1) {
            this(aVar);
        }

        /* synthetic */ b(com.xunmeng.pinduoduo.lego.v8.g.a aVar, AnonymousClass1 anonymousClass1) {
            this(aVar);
        }

        /* synthetic */ b(com.xunmeng.pinduoduo.lego.v8.g.b bVar, AnonymousClass1 anonymousClass1) {
            this(bVar);
        }
    }

    private void an() {
        if (this.b == null) {
            com.xunmeng.pinduoduo.lego.v8.core.c b2 = com.xunmeng.pinduoduo.lego.v8.core.c.cS(getContext()).b();
            this.b = b2;
            b2.cd();
            A(true);
        }
        if (this.f16951a == null) {
            al alVar = new al();
            this.f16951a = alVar;
            alVar.a(this.b);
        }
    }

    private static boolean ap() {
        if (L == -1) {
            L = com.xunmeng.pinduoduo.lego.dependency.a.g().ay() ? 1 : 0;
        }
        if (L == 1) {
            return true;
        }
        return false;
    }

    private void as(int i, int i2) {
        double v;
        double d;
        String str;
        boolean z = true;
        if (!this.al) {
            this.al = true;
            this.aj = i;
            this.ak = i2;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.b;
        if (cVar != null && cVar.cf() != null && this.b.cf().c != null && this.b.cf().c.b) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.b.aE() != null) {
                    z = this.b.aE().h();
                }
                boolean aF = this.b.aF();
                if (z) {
                    double w = com.xunmeng.pinduoduo.lego.v8.utils.b.w(this.b, i);
                    v = com.xunmeng.pinduoduo.lego.v8.utils.b.w(this.b, i2);
                    if (aF) {
                        d = Math.max(w, v);
                    } else {
                        d = w;
                    }
                    if (aF) {
                        v = Math.min(w, v);
                    }
                } else {
                    double v2 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(this.b.bI(), i);
                    v = com.xunmeng.pinduoduo.lego.v8.utils.b.v(this.b.bI(), i2);
                    if (aF) {
                        d = Math.max(v2, v);
                    } else {
                        d = v2;
                    }
                    if (aF) {
                        v = Math.min(v2, v);
                    }
                }
                jSONObject.put("width", d);
                jSONObject.put("height", v);
                if (aF) {
                    str = "landscape";
                } else {
                    str = "portrait";
                }
                jSONObject.put("orientation", str);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            this.b.cx(18, jSONObject);
        }
    }

    private static Paint getPaintForSlot() {
        if (J == null) {
            Paint paint = new Paint();
            J = paint;
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            J.setColor(-65536);
            J.setTextSize(50.0f);
        }
        return J;
    }

    public void B(String str) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.view", "start renderWithData with string");
        if (this.ac) {
            if (!VmBinder.b() && (cVar = this.b) != null && cVar.db()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073O1", "0");
                throw new Exception("lego vm load failed");
            }
            this.e = null;
            try {
                long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                at();
                this.b.bw().i("lego_load_process", "start index");
                if (this.b.db()) {
                    this.e = this.b.cf().w(this.b.cg().getIndexFunction(), null, str);
                } else if (((Parser.Node) this.d).t == 5) {
                    this.e = (Parser.Node) this.b.cf().l(((Parser.Node) this.d).q.get(0), str);
                } else {
                    this.e = (Parser.Node) this.b.cf().l((Parser.Node) this.d, str);
                }
                this.b.bw().i("lego_load_process", "end index");
                long a3 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                a aVar = this.q;
                if (aVar != null) {
                    aVar.q(com.xunmeng.pinduoduo.lego.v8.utils.k.b(a3 - a2), com.xunmeng.pinduoduo.lego.v8.utils.k.b(getDataCost()));
                }
                D(this.e);
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.view", "end renderWithData with string");
                return;
            } catch (Exception e) {
                PLog.e("LegoV8.view", "renderWithData error:", e);
                throw e;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073O0", "0");
        throw new Exception("yoga load failed");
    }

    public void C(float f) throws Exception {
        Parser.Node node = this.e;
        if (node == null) {
            return;
        }
        if (node.l instanceof Node) {
            ((Node) this.e.l).renewRp(f);
        }
        D(this.e);
    }

    public void D(Parser.Node node) throws Exception {
        this.b.bw().i("lego_load_process", "start executeNode");
        if (node != null) {
            if (getLegoContext().aQ()) {
                com.xunmeng.pinduoduo.lego.v8.utils.k.i(this, true);
            }
            this.b.af.H = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
            this.b.bw().i("lego_load_process", "start rNode render");
            Object obj = node.l;
            if (obj instanceof View) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                frameLayout.addView((View) obj);
                YogaFlexLayout.a aVar = (YogaFlexLayout.a) generateDefaultLayoutParams();
                if (this.s) {
                    ar(aVar);
                }
                addView(frameLayout, aVar);
            } else if (node.l instanceof Node) {
                ao(this.f16951a.d((Node) node.l));
            } else {
                throw com.xunmeng.el.v8.function.d.c("LegoView", "渲染失败，index函数返回值不是一个有效的节点(RNode)");
            }
            this.b.bw().i("lego_load_process", "end rNode render");
            this.b.af.I = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
            this.b.X = SystemClock.elapsedRealtime();
            a aVar2 = this.q;
            if (aVar2 != null) {
                aVar2.r(com.xunmeng.pinduoduo.lego.v8.utils.k.b(this.b.af.I - this.b.af.H));
            }
            if (this.c) {
                this.b.bw().i("lego_load_process", "start domReady");
                this.b.af.d = System.currentTimeMillis();
                long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                    com.xunmeng.pinduoduo.lego.v8.e.a.b().f("domContentLoadedEventStart", SystemClock.elapsedRealtime() * 1000);
                }
                this.c = false;
                if (this.b.db()) {
                    JSFunction onDomReadyFunction = this.b.cg().getOnDomReadyFunction();
                    if (onDomReadyFunction != null) {
                        this.b.cf().w(onDomReadyFunction, null, new JSONObject());
                    }
                } else if (((Parser.Node) this.d).t == 5 && ((Parser.Node) this.d).q != null && ((Parser.Node) this.d).q.size() > 2) {
                    this.b.cf().k(((Parser.Node) this.d).q.get(2), new JSONObject());
                }
                this.b.cv(2);
                long a3 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                this.b.af.e = System.currentTimeMillis();
                a aVar3 = this.q;
                if (aVar3 != null) {
                    aVar3.s(com.xunmeng.pinduoduo.lego.v8.utils.k.b(a3 - a2));
                }
                if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                    com.xunmeng.pinduoduo.lego.v8.e.a.b().f("domContentLoadedEventEnd", SystemClock.elapsedRealtime() * 1000);
                }
                this.b.bw().i("lego_load_process", "end domReady");
            }
            this.b.cv(19);
            this.b.bw().i("lego_load_process", "end executeNode");
            return;
        }
        throw com.xunmeng.el.v8.function.d.c("LegoView", "渲染失败, index函数返回了null");
    }

    public void F() {
        post(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.7
            @Override // java.lang.Runnable
            public void run() {
                int[] iArr = new int[2];
                InternalLegoView.this.getLocationOnScreen(iArr);
                if (InternalLegoView.this.b == null) {
                    return;
                }
                InternalLegoView.this.b.S.f16840a = iArr[0];
                InternalLegoView.this.b.S.b = iArr[1];
            }
        });
    }

    public boolean G() {
        x xVar = this.f16951a;
        if (xVar != null && xVar.c() != null && this.f16951a.c().aD() != null && this.f16951a.c().aD().get() != null && (this.f16951a.c().aD().get().getView() instanceof LegoV8ListView)) {
            return true;
        }
        return false;
    }

    public void H(Parser.Node node) {
        this.e = node;
        an();
        ao(this.f16951a.d((Node) node.l));
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.f
    public boolean g() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.b;
        if (cVar != null && cVar.db()) {
            return true;
        }
        return false;
    }

    public List<JSONObject> getTrackableList() {
        Parser.Node node = this.e;
        if (node != null && (node.l instanceof Node)) {
            return ((Node) this.e.l).getImprTrackList();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public void i(String str, String str2) throws Exception {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.view", "start initWithTemplate");
        an();
        n aE = this.b.aE();
        if (aE == null) {
            aE = new n();
            aE.i(false);
            this.b.bt(aE);
        }
        aE.g(str2);
        aE.f16755a = true;
        am(str);
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.view", "end initWithTemplate");
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public void l(JsonObject jsonObject) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (this.ac) {
            if (!VmBinder.b() && (cVar = this.b) != null && cVar.db()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073O1", "0");
                throw new Exception("lego vm load failed");
            }
            this.e = null;
            try {
                long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                at();
                long a3 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.lego.v8.utils.i.a(jsonObject, this.b);
                long a4 = com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a3;
                if (this.b.db()) {
                    ArrayList arrayList = new ArrayList(1);
                    if (node != null) {
                        arrayList.add(node);
                    }
                    this.e = this.b.cf().w(this.b.cg().getIndexFunction(), arrayList, null);
                } else if (((Parser.Node) this.d).t == 5) {
                    this.e = this.b.cf().q(((Parser.Node) this.d).q.get(0), node);
                } else {
                    this.e = this.b.cf().q((Parser.Node) this.d, node);
                }
                long a5 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                a aVar = this.q;
                if (aVar != null) {
                    aVar.q(com.xunmeng.pinduoduo.lego.v8.utils.k.b(a5 - a2), com.xunmeng.pinduoduo.lego.v8.utils.k.b(a4 + getDataCost()));
                }
                D(this.e);
                return;
            } catch (Exception e) {
                PLog.e("LegoV8.view", "renderWithData error:", e);
                throw e;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073O0", "0");
        throw new Exception("yoga load failed");
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public void m(JSONObject jSONObject) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.view", "start renderWithData");
        if (this.ac) {
            if (!VmBinder.b() && (cVar = this.b) != null && cVar.db()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073O1", "0");
                throw new Exception("lego vm load failed");
            }
            this.e = null;
            try {
                this.b.af.F = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                at();
                this.b.bw().i("lego_load_process", "start index");
                if (this.al) {
                    as(this.aj, this.ak);
                }
                if (this.b.db()) {
                    this.e = this.b.cf().w(this.b.cg().getIndexFunction(), null, jSONObject);
                } else if (((Parser.Node) this.d).t == 5) {
                    this.e = (Parser.Node) this.b.cf().k(((Parser.Node) this.d).q.get(0), jSONObject);
                } else {
                    this.e = (Parser.Node) this.b.cf().k((Parser.Node) this.d, jSONObject);
                }
                this.b.bw().i("lego_load_process", "end index");
                this.b.af.G = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                a aVar = this.q;
                if (aVar != null) {
                    aVar.q(com.xunmeng.pinduoduo.lego.v8.utils.k.b(this.b.af.G - this.b.af.F), com.xunmeng.pinduoduo.lego.v8.utils.k.b(getDataCost()));
                }
                D(this.e);
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.view", "end renderWithData");
                return;
            } catch (Exception e) {
                PLog.e("LegoV8.view", "renderWithData error:", e);
                throw e;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073O0", "0");
        throw new Exception("yoga load failed");
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public void n() {
        PLog.logI("LegoV8.view", "call LegoView.destroy: destroyed is " + this.h, "0");
        if (this.h) {
            return;
        }
        this.h = true;
        u();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.b;
        if (cVar != null) {
            cVar.cv(7);
            this.b.bT();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8, com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.ab) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof YogaFlexLayout.a) {
                        YogaFlexLayout.a aVar = (YogaFlexLayout.a) layoutParams;
                        int intValue = aVar.f16982a.get(49, Float.valueOf(0.0f)).intValue();
                        int intValue2 = aVar.f16982a.get(52, Float.valueOf(0.0f)).intValue();
                        childAt.layout(intValue, intValue2, childAt.getMeasuredWidth() + intValue, childAt.getMeasuredHeight() + intValue2);
                    }
                }
            }
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.ab) {
            int childCount = getChildCount();
            measureChildren(i, i2);
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8) {
                    YogaFlexLayout.a aVar = (YogaFlexLayout.a) childAt.getLayoutParams();
                    i3 = Math.max(i3, aVar.f16982a.get(49, Float.valueOf(0.0f)).intValue() + childAt.getMeasuredWidth());
                    i4 = Math.max(i4, aVar.f16982a.get(52, Float.valueOf(0.0f)).intValue() + childAt.getMeasuredHeight());
                }
            }
            setMeasuredDimension(resolveSizeAndState(Math.max(i3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, 0), resolveSizeAndState(Math.max(i4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, 0));
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setLegoContext(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.b = cVar;
        al alVar = new al();
        this.f16951a = alVar;
        alVar.a(cVar);
        A(false);
    }

    public void u() {
        if (this.p != null && (getContext() instanceof LifecycleOwner)) {
            ((LifecycleOwner) getContext()).getLifecycle().b(this.p);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8
    protected com.facebook.yoga.i v() {
        if (this.ab) {
            return new com.xunmeng.pinduoduo.lego.v8.yoga.a();
        }
        if (!this.ac) {
            return new com.xunmeng.pinduoduo.lego.v8.yoga.a();
        }
        return super.v();
    }

    public InternalLegoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = true;
        this.s = true;
        this.al = false;
    }

    private void am(String str) throws Exception {
        String str2;
        long a2 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
        if (this.r != null && com.xunmeng.pinduoduo.m2.core.a.Q()) {
            com.xunmeng.pinduoduo.lego.log.d.b("LegoV8.view", "cannot initWithTemplate more than once");
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.b;
            if (cVar != null) {
                cVar.bz().g(this.b, getContext(), 130008, "cannot initWithTemplate more than once", ThrowableUtils.getStackTraceMap(this.b));
            }
            if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                throw new IllegalStateException("cannot initWithTemplate more than once");
            }
        }
        this.r = str;
        try {
            an();
            this.b.x = a2;
            if (str.startsWith("(")) {
                this.d = this.b.cf().z(str);
                this.b.cf().c.b = false;
                this.b.cf().c.c = true;
            } else {
                if (!getLegoContext().cf().b && !str.startsWith("b")) {
                    this.d = ((ah) this.b.cf().C(str, this.b)).bz();
                    this.b.cf().c.b = true;
                    this.b.cf().c.c = false;
                }
                getLegoContext().cf().b = true;
                this.d = this.b.cf().y(str);
                this.b.cf().c.b = true;
                this.b.cf().c.c = false;
                long a3 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
                E(1);
                this.b.A = com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a3;
            }
            this.b.y = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
            this.c = true;
            long a4 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
            if (((Parser.Node) this.d).t == 5 && ((Parser.Node) this.d).q != null && ((Parser.Node) this.d).q.size() > 1) {
                this.b.cf().k(((Parser.Node) this.d).q.get(1), new JSONObject());
            }
            this.b.cv(1);
            a aVar = this.q;
            if (aVar != null) {
                aVar.p(com.xunmeng.pinduoduo.lego.v8.utils.k.b(com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a4));
            }
            long a5 = com.xunmeng.pinduoduo.lego.v8.utils.k.a();
            this.b.z = a5;
            k(3072, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.3
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context) throws Exception {
                    if (list.size() > 0 && (list.get(0) instanceof JSONObject)) {
                        InternalLegoView.this.m((JSONObject) list.get(0));
                        return null;
                    }
                    return null;
                }
            });
            this.b.B = com.xunmeng.pinduoduo.lego.v8.utils.k.a() - a5;
        } catch (Exception e) {
            if (str != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("template.length=");
                sb.append(str.length());
                sb.append(" , startWith=");
                if (str.length() > 100) {
                    str = str.substring(0, 100);
                }
                sb.append(str);
                str2 = sb.toString();
            } else {
                str2 = "template=null";
            }
            com.xunmeng.pinduoduo.lego.log.d.b("LegoV8.view", "initWithTemplate templateMsg=" + str2);
            com.xunmeng.pinduoduo.lego.v8.utils.d bw = this.b.bw();
            bw.e("LegoV8.view", "initWithTemplate error:  templateMsg=" + str2, e);
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.b.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = this.b;
            Context context = getContext();
            bz.f(cVar2, context, 1003, "initWithTemplate： " + e.getMessage() + " templateMsg=" + str2);
            throw com.xunmeng.el.v8.function.d.a("LegoView", "initWithTemplate failed, error msg:" + e.getMessage());
        }
    }

    private void ao(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        aq();
        if (aVar instanceof com.xunmeng.pinduoduo.lego.v8.component.f) {
            setClipChildren(false);
        }
        if (aVar != null) {
            View view = aVar.getView();
            if (view.getParent() == null) {
                if (getChildCount() != 0) {
                    removeAllViews();
                }
                YogaFlexLayout.a cacheLayoutParams = aVar.getCacheLayoutParams();
                if (this.s) {
                    ar(cacheLayoutParams);
                }
                addView(view, cacheLayoutParams);
                return;
            }
            requestLayout();
        }
    }

    private void aq() {
        if (getChildCount() == 0 || this.V == null) {
            return;
        }
        if (!com.facebook.yoga.f.a(this.V.Q())) {
            this.V.R(Float.NaN);
        }
        if (!com.facebook.yoga.f.a(this.V.N())) {
            this.V.O(Float.NaN);
        }
    }

    private void ar(YogaFlexLayout.a aVar) {
        if (!aVar.g()) {
            aVar.e(55, "100%");
        }
        if (!aVar.h()) {
            aVar.e(20, "100%");
        }
    }

    private void at() {
        getLegoContext().cf().f = 0L;
    }

    private long getDataCost() {
        return getLegoContext().cf().f;
    }

    public void E(int i) {
        if (!ap()) {
            return;
        }
        this.K = i;
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (NullPointerException e) {
            PLog.e("LegoV8.view", "dispatchTouchEvent npe", e);
            return false;
        }
    }

    public LegoV8ListView getKeyList() {
        if (G()) {
            return (LegoV8ListView) this.f16951a.c().aD().get().getView();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public void k(int i, final com.xunmeng.pinduoduo.lego.service.a aVar) {
        an();
        this.b.bM().b(i, aVar);
        this.b.cf().c.x(i, new com.xunmeng.pinduoduo.m2.m2function.k() { // from class: com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.4
            @Override // com.xunmeng.pinduoduo.m2.m2function.k
            public void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
                int m = ar.m(fVar);
                ArrayList arrayList = new ArrayList(m);
                for (int i2 = 0; i2 < m; i2++) {
                    arrayList.add(com.xunmeng.el.v8.c.a.f(ar.n(i2, fVar), null));
                }
                Object a2 = aVar.a(arrayList, cVar.bI());
                if (a2 == null) {
                    ar.k(fVar);
                } else {
                    ar.h(com.xunmeng.el.v8.c.a.e(a2), fVar);
                }
            }
        });
        this.b.cf().c.y(i, new b(aVar, (AnonymousClass1) null));
    }

    @Override // android.view.View
    public void onDrawForeground(Canvas canvas) {
        super.onDrawForeground(canvas);
        int i = this.K;
        if (i == 1) {
            canvas.drawCircle(12.0f, 12.0f, 6.0f, getPaintForSlot());
        } else if (i == 2) {
            canvas.drawText("cm2", 0.0f, getMeasuredHeight() - 100, getPaintForSlot());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        as(i, i2);
    }

    public void t() {
        if ((getContext() instanceof LifecycleOwner) && this.p == null) {
            if (com.xunmeng.pinduoduo.m2.core.a.L()) {
                Lifecycle lifecycle = ((LifecycleOwner) getContext()).getLifecycle();
                LegoLifecycleObserver legoLifecycleObserver = new LegoLifecycleObserver(this);
                this.p = legoLifecycleObserver;
                lifecycle.a(legoLifecycleObserver);
                return;
            }
            Lifecycle lifecycle2 = ((LifecycleOwner) getContext()).getLifecycle();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            this.p = anonymousClass1;
            lifecycle2.a(anonymousClass1);
            return;
        }
        PLog.logI("LegoV8.view", "registerLifeCycleObserver failed, context: " + getContext(), "0");
    }

    public void w() {
        removeAllViews();
        this.f16951a = null;
        this.b = null;
        this.c = true;
        this.d = null;
        this.e = null;
    }

    public void x(Parser.Node node) {
        an();
        this.d = node;
        this.c = true;
        k(3072, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.2
            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List<Object> list, Context context) throws Exception {
                if (list.size() > 0 && (list.get(0) instanceof JSONObject)) {
                    InternalLegoView.this.m((JSONObject) list.get(0));
                    return null;
                }
                return null;
            }
        });
    }

    public void y(int i, final com.xunmeng.pinduoduo.lego.v8.g.a aVar) {
        an();
        this.b.bM().c(i, aVar);
        this.b.cf().c.x(i, new com.xunmeng.pinduoduo.m2.m2function.k() { // from class: com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.5
            @Override // com.xunmeng.pinduoduo.m2.m2function.k
            public void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
                int m = ar.m(fVar);
                ArrayList arrayList = new ArrayList(m);
                for (int i2 = 0; i2 < m; i2++) {
                    arrayList.add(ar.n(i2, fVar).bz());
                }
                Object a2 = aVar.a(arrayList, cVar.bI());
                if (a2 == null) {
                    ar.k(fVar);
                } else {
                    ar.h(com.xunmeng.el.v8.c.a.e(a2), fVar);
                }
            }
        });
        this.b.cf().c.y(i, new b(aVar, (AnonymousClass1) null));
    }

    public void z(int i, final com.xunmeng.pinduoduo.lego.v8.g.b bVar) {
        an();
        this.b.bM().d(i, bVar);
        this.b.cf().c.x(i, new com.xunmeng.pinduoduo.m2.m2function.k() { // from class: com.xunmeng.pinduoduo.lego.v8.view.InternalLegoView.6
            @Override // com.xunmeng.pinduoduo.m2.m2function.k
            public void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
                int m = ar.m(fVar);
                ArrayList arrayList = new ArrayList(m);
                for (int i2 = 0; i2 < m; i2++) {
                    arrayList.add(ar.n(i2, fVar).bz());
                }
                Object a2 = bVar.a(arrayList, cVar.bI());
                if (a2 == null) {
                    ar.k(fVar);
                } else {
                    ar.h(com.xunmeng.el.v8.c.a.e(a2), fVar);
                }
            }
        });
        this.b.cf().c.y(i, new b(bVar, (AnonymousClass1) null));
    }

    protected void A(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public void j(String str) throws Exception {
        am(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public void setConfig(n nVar) {
    }

    public void setListener(a aVar) {
        this.q = aVar;
    }

    public void setTopMatchParent(boolean z) {
        this.s = z;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.f
    public void f() {
        n();
    }

    public com.xunmeng.pinduoduo.lego.v8.core.c getLegoContext() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.m
    public String o() {
        return this.r;
    }
}
