package com.xunmeng.pinduoduo.m2.m2function;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.v8.component.e;
import com.xunmeng.pinduoduo.lego.v8.core.ao;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.parser.FontStyle;
import com.xunmeng.pinduoduo.m2.core.BaseTValue;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.m2.core.bb;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class y {
    private static Typeface X;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<com.xunmeng.pinduoduo.lego.v8.core.c> f17290a;
        private final long b;
        private final com.xunmeng.pinduoduo.m2.core.ah c;
        private final String d;

        @Override // java.lang.Runnable
        public void run() {
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f17290a.get();
            if (cVar == null) {
                com.xunmeng.pinduoduo.lego.log.d.f("M2Lib", "M2Lib_setInterval returns: context == null");
                return;
            }
            cVar.T.postDelayed("M2Lib#setInterval", this.d, this, this.b);
            try {
                cVar.cf().c.Q(this.c, null);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.lego.log.d.d("M2Lib", "M2Lib_setInterval error", e);
            }
        }

        private a(com.xunmeng.pinduoduo.lego.v8.core.c cVar, long j, com.xunmeng.pinduoduo.m2.core.ah ahVar, String str) {
            this.f17290a = new WeakReference<>(cVar);
            this.b = j;
            this.c = ahVar;
            this.d = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<com.xunmeng.el.v8.core.f> f17291a;
        private final com.xunmeng.pinduoduo.m2.core.ah b;
        private final String c;

        @Override // java.lang.Runnable
        public void run() {
            String obj;
            com.xunmeng.el.v8.core.a aVar;
            com.xunmeng.el.v8.core.f fVar = this.f17291a.get();
            if (fVar == null) {
                com.xunmeng.pinduoduo.lego.log.d.f("M2Lib", "M2Lib_setTimeOut returns: context == null");
                return;
            }
            try {
                try {
                    try {
                        fVar.Q(this.b, null);
                        obj = toString();
                    } catch (Throwable th) {
                        try {
                            String obj2 = toString();
                            if (fVar.p != null && fVar.p.d != null) {
                                fVar.p.d.cm(obj2);
                            }
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                    return;
                }
            } catch (Exception e) {
                com.xunmeng.pinduoduo.lego.log.d.d("M2Lib", "M2Lib_setTimeOut error", e);
                obj = toString();
                if (fVar.p != null && fVar.p.d != null) {
                    aVar = fVar.p;
                } else {
                    return;
                }
            }
            if (fVar.p != null && fVar.p.d != null) {
                aVar = fVar.p;
                aVar.d.cm(obj);
            }
        }

        private b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, String str) {
            this.f17291a = new WeakReference<>(fVar);
            this.b = ahVar;
            this.c = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public String f17292a = com.pushsdk.a.d;
        public int b = -1;
        public int c = 0;
        public int d = 0;
    }

    public static void B(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.component.e eVar = (com.xunmeng.pinduoduo.lego.v8.component.e) ar.n(0, fVar).az;
        String aO = ar.n(1, fVar).aO();
        ArrayList arrayList = new ArrayList();
        for (int i = 2; i < ar.m(fVar); i++) {
            arrayList.add(ar.n(i, fVar).bz());
        }
        Parser.Node onDomAction = eVar.onDomAction(aO, arrayList);
        if (onDomAction == null) {
            ar.k(fVar);
        } else {
            ar.h(onDomAction.h(), fVar);
        }
    }

    public static void D(com.xunmeng.el.v8.core.f fVar) throws Exception {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.ax) {
            ar.h(bb.h(n, n2, fVar, n), fVar);
        } else {
            ar.f(n.X(BaseTValue.o(n2, fVar, n.D()), fVar), fVar);
        }
    }

    public static void K(com.xunmeng.el.v8.core.f fVar) {
        ar.h(ar.n(0, fVar), fVar);
    }

    public static void L(com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 5) {
            final ArrayList arrayList = new ArrayList();
            for (int i = 0; i < n.aJ; i++) {
                com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) n.aE[i];
                if (ahVar.aF == 5 && ahVar.aJ > 0) {
                    StringBuilder sb = new StringBuilder();
                    long bu = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[0]).bu();
                    sb.append("PDDLEGO-ASYNCLOG:[");
                    sb.append(bu);
                    sb.append("] ");
                    for (int i2 = 1; i2 < ahVar.aJ; i2++) {
                        sb.append(((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i2]).toString());
                        sb.append(" ");
                    }
                    arrayList.add(sb);
                }
            }
            com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.y.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                    while (V.hasNext()) {
                        cVar.bw().i("lego:", ((StringBuilder) V.next()).toString());
                    }
                }
            });
        }
    }

    public static void M(com.xunmeng.el.v8.core.f fVar) {
        ar.c(((Set) ar.n(0, fVar).az).size(), fVar);
    }

    public static void P(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (!(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a)) {
            com.xunmeng.pinduoduo.lego.log.d.f("M2Lib", "checkViewVisibility, invalid component");
            ar.k(fVar);
            return;
        }
        ar.f(Q(((com.xunmeng.pinduoduo.lego.v8.component.a) n.az).getView()), fVar);
    }

    public static boolean Q(View view) {
        if (view != null && Y(view)) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                if (!Y(view2)) {
                    return false;
                }
                int[] iArr2 = new int[2];
                view2.getLocationInWindow(iArr2);
                int measuredWidth2 = view2.getMeasuredWidth();
                int measuredHeight2 = view2.getMeasuredHeight();
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) || com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + measuredWidth > com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) + measuredWidth2 || com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) || com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + measuredHeight > com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) + measuredHeight2) {
                    return false;
                }
                parent = view2.getParent();
            }
            return true;
        }
        return false;
    }

    public static void R(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (!(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a)) {
            com.xunmeng.pinduoduo.lego.log.d.f("M2Lib", "printRNodeTree, invalid component");
            ar.k(fVar);
            return;
        }
        ar.e(S((com.xunmeng.pinduoduo.lego.v8.component.a) n.az).toString(), fVar);
    }

    public static void U(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 2) {
            com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
            bw.e("M2Lib", "startVideoPreload pageId.type != TYPE_STRING, is " + n.aF);
            ar.k(fVar);
            return;
        }
        String aO = n.aO();
        PLog.logI("M2Lib", "startVideoPreload pageId: " + aO, "0");
        com.xunmeng.pinduoduo.lego.dependency.a.g().at(aO);
        ar.k(fVar);
    }

    public static void V(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 2) {
            com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
            bw.e("M2Lib", "clearVideoPreload pageId.type != TYPE_STRING, is " + n.aF);
            ar.k(fVar);
            return;
        }
        String aO = n.aO();
        PLog.logI("M2Lib", "clearVideoPreload pageId: " + aO, "0");
        com.xunmeng.pinduoduo.lego.dependency.a.g().au(aO);
        ar.k(fVar);
    }

    public static void W(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 2) {
            com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
            bw.e("M2Lib", "stopVideoPreload pageId.type != TYPE_STRING, is " + n.aF);
            ar.k(fVar);
            return;
        }
        String aO = n.aO();
        PLog.logI("M2Lib", "stopVideoPreload pageId: " + aO, "0");
        com.xunmeng.pinduoduo.lego.dependency.a.g().av(aO);
        ar.k(fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        long j;
        com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(0, fVar));
        if (ar.m(fVar) == 2) {
            j = Double.valueOf(ar.n(1, fVar).br()).longValue();
        } else {
            j = 0;
        }
        long j2 = j;
        if (cVar.T == null) {
            cVar.T = com.xunmeng.pinduoduo.lego.a.i();
        }
        String cL = cVar.cL();
        b bVar = new b(fVar, aM, cL);
        String obj = bVar.toString();
        cVar.cn(obj, bVar);
        cVar.T.postDelayed("M2Lib#setTimeOut", cL, bVar, j2);
        ar.e(obj, fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String aO = ar.n(0, fVar).aO();
        if (cVar.T == null) {
            ar.k(fVar);
            return;
        }
        Object cl = cVar.cl(aO);
        if (cl instanceof Runnable) {
            cVar.T.removeCallbacks((Runnable) cl);
            cVar.cm(aO);
        }
        ar.k(fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        long j;
        com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(0, fVar));
        if (ar.m(fVar) == 2) {
            j = Double.valueOf(ar.n(1, fVar).br()).longValue();
        } else {
            j = 0;
        }
        long j2 = j;
        if (cVar.T == null) {
            cVar.T = com.xunmeng.pinduoduo.lego.a.i();
        }
        String cL = cVar.cL();
        a aVar = new a(cVar, j2, aM, cL);
        String obj = aVar.toString();
        cVar.cn(obj, aVar);
        cVar.T.postDelayed("M2Lib#setInterval", cL, aVar, j2);
        ar.e(obj, fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String aO = ar.n(0, fVar).aO();
        if (cVar.T == null) {
            ar.k(fVar);
            return;
        }
        Object cl = cVar.cl(aO);
        if (cl instanceof Runnable) {
            cVar.T.removeCallbacks((Runnable) cl);
            cVar.cm(aO);
        }
        ar.k(fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.view.c.a) {
            ((com.xunmeng.pinduoduo.lego.v8.view.c.a) n.az).e(ar.n(1, fVar).bt(), ar.m(fVar) > 2 ? ar.n(2, fVar).bq() : false);
        }
        ar.k(fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.view.c.a) {
            ((com.xunmeng.pinduoduo.lego.v8.view.c.a) n.az).f(ar.n(1, fVar).bt());
        }
        ar.k(fVar);
    }

    public static void r(final com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        final com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(0, fVar));
        com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.y.2
            @Override // java.lang.Runnable
            public void run() {
                final com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr = {new com.xunmeng.pinduoduo.m2.core.ah(com.xunmeng.pinduoduo.lego.dependency.a.g().t(com.xunmeng.pinduoduo.lego.v8.core.c.this.bI()))};
                com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.m2.m2function.y.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            fVar.Q(aM, ahVarArr);
                        } catch (Exception e) {
                            com.xunmeng.pinduoduo.lego.v8.utils.d bw = com.xunmeng.pinduoduo.lego.v8.core.c.this.bw();
                            bw.e("M2Lib", "Lego_antiContentM2[Exception]" + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        }
                    }
                });
            }
        });
    }

    public static void s(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.e(com.xunmeng.pinduoduo.lego.dependency.a.g().v(ar.n(0, fVar).toString(), ar.n(1, fVar).toString()), fVar);
    }

    public static void t(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.x) {
            ar.c(((com.xunmeng.pinduoduo.lego.v8.component.x) n.az).w(), fVar);
        } else {
            ar.c(0L, fVar);
        }
    }

    public static void u(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.x) {
            ar.c(((com.xunmeng.pinduoduo.lego.v8.component.x) n.az).x(), fVar);
        } else {
            ar.c(0L, fVar);
        }
    }

    public static void v(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.x) {
            ((com.xunmeng.pinduoduo.lego.v8.component.x) n.az).t();
        }
        ar.k(fVar);
    }

    public static void w(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.x) {
            ((com.xunmeng.pinduoduo.lego.v8.component.x) n.az).u();
        }
        ar.k(fVar);
    }

    public static void x(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.x) {
            ar.f(((com.xunmeng.pinduoduo.lego.v8.component.x) n.az).v(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void A(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String aO = ar.n(0, fVar).aO();
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(1, fVar);
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(cVar, true);
        if (n != null) {
            aVar.fS(n, cVar);
        }
        Node node = new Node(aO, aVar);
        if (cVar.bi(aO) == null) {
            try {
                Class<?> cls = Class.forName(aO);
                cVar.bh(aO, (e.a) cls.getDeclaredMethod("createComponentBuilder", new Class[0]).invoke(cls, new Object[0]));
                com.xunmeng.pinduoduo.lego.log.d.i("M2Lib", "createCustomElement %s, register ok", aO);
            } catch (Exception unused) {
                com.xunmeng.pinduoduo.lego.log.d.c("M2Lib", "createCustomElement %s, register fail, please check the class exist and proguard-keeped", aO);
                cVar.bz().f(cVar, cVar.bI(), 1002, com.xunmeng.pinduoduo.aop_defensor.h.h("createCustomElement %s, register fail, please check the class exist and proguard-keeped", aO));
            }
        }
        ar.j(node, fVar);
    }

    public static void F(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        try {
            ar.h(com.xunmeng.el.v8.c.a.e(new JSONObject()), fVar);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            fVar.C().f("获取组件实例计数失败", e);
            ar.k(fVar);
        }
    }

    public static void O(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.log.d.f("M2Lib", "disableRafPause");
        cVar.aP();
        ar.k(fVar);
    }

    public static JSONObject S(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        JSONObject jSONObject = new JSONObject();
        if (aVar == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("name", aVar.nodeName());
            jSONObject.put("width", aVar.getView().getMeasuredWidth());
            jSONObject.put("height", aVar.getView().getMeasuredHeight());
            jSONObject.put(LivePlayUrlEntity.PLUS_SIGN, aVar.getView().getX());
            jSONObject.put("y", aVar.getView().getY());
            jSONObject.put("attribute", aVar.getOriginNode().getAttributeModel().toString());
            List<com.xunmeng.pinduoduo.lego.v8.component.a> children = aVar.getChildren();
            if (children != null && !children.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(children);
                while (V.hasNext()) {
                    jSONArray.put(S((com.xunmeng.pinduoduo.lego.v8.component.a) V.next()));
                }
                jSONObject.put("children", jSONArray);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }

    public static void T(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Integer valueOf;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 5) {
            com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
            bw.e("M2Lib", "addVideoPreloadList list.type != TYPE_LIST, is " + n.aF);
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n2.aF != 2) {
            com.xunmeng.pinduoduo.lego.v8.utils.d bw2 = cVar.bw();
            bw2.e("M2Lib", "addVideoPreloadList pageId.type != TYPE_STRING, is " + n2.aF);
            ar.k(fVar);
            return;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append("addVideoPreloadList preloadSources size ");
        sb.append(n.aJ);
        for (int i = 0; i < n.aJ; i++) {
            Map<Object, com.xunmeng.pinduoduo.m2.core.ah> aQ = ((com.xunmeng.pinduoduo.m2.core.ah) n.aE[i]).aQ();
            com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, BaseFragment.EXTRA_KEY_PUSH_URL);
            Object obj = "is null";
            if (ahVar != null && ahVar.aF == 2) {
                com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "type");
                if (ahVar2 != null && ahVar2.by()) {
                    String aO = ahVar.aO();
                    int bt = ahVar2.bt();
                    c cVar2 = new c();
                    cVar2.f17292a = aO;
                    cVar2.b = bt;
                    sb.append("; ");
                    sb.append(i);
                    sb.append(", url: ");
                    sb.append(aO);
                    sb.append(", type: ");
                    sb.append(bt);
                    com.xunmeng.pinduoduo.m2.core.ah ahVar3 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "bitrate");
                    if (ahVar3 != null && ahVar3.by()) {
                        int bt2 = ahVar3.bt();
                        cVar2.c = bt2;
                        sb.append(", bitrate: ");
                        sb.append(bt2);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("addVideoPreloadList the ");
                        sb2.append(i);
                        sb2.append(" source bitrate is not integer, but ");
                        if (ahVar3 == null) {
                            valueOf = "is null";
                        } else {
                            valueOf = Integer.valueOf(ahVar3.aF);
                        }
                        sb2.append(valueOf);
                        PLog.logI("M2Lib", sb2.toString(), "0");
                    }
                    com.xunmeng.pinduoduo.m2.core.ah ahVar4 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aQ, "offset");
                    if (ahVar4 != null && ahVar4.by()) {
                        int bt3 = ahVar3.bt();
                        cVar2.d = bt3;
                        sb.append(", offset: ");
                        sb.append(bt3);
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("addVideoPreloadList the ");
                        sb3.append(i);
                        sb3.append(" source offset is not integer, but ");
                        if (ahVar4 != null) {
                            obj = Integer.valueOf(ahVar4.aF);
                        }
                        sb3.append(obj);
                        PLog.logI("M2Lib", sb3.toString(), "0");
                    }
                    arrayList.add(cVar2);
                } else {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw3 = cVar.bw();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("addVideoPreloadList the ");
                    sb4.append(i);
                    sb4.append(" source type is not integer, but ");
                    if (ahVar2 != null) {
                        obj = Integer.valueOf(ahVar2.aF);
                    }
                    sb4.append(obj);
                    bw3.e("M2Lib", sb4.toString());
                }
            } else {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw4 = cVar.bw();
                StringBuilder sb5 = new StringBuilder();
                sb5.append("addVideoPreloadList the ");
                sb5.append(i);
                sb5.append(" source url is not string, but ");
                if (ahVar != null) {
                    obj = Integer.valueOf(ahVar.aF);
                }
                sb5.append(obj);
                bw4.e("M2Lib", sb5.toString());
            }
        }
        PLog.logI("M2Lib", sb.toString(), "0");
        String aO2 = n2.aO();
        PLog.logI("M2Lib", "addVideoPreloadList pageId: " + aO2, "0");
        com.xunmeng.pinduoduo.lego.dependency.a.g().as(arrayList, aO2);
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) == 0) {
            ar.k(fVar);
        } else if (ar.n(0, fVar).aF == 7) {
            ar.k(fVar);
        } else {
            try {
                String aO = ar.n(0, fVar).aO();
                if (aO.startsWith("{")) {
                    ar.h(com.xunmeng.el.v8.c.a.e(new JSONObject(aO)), fVar);
                } else if (aO.startsWith("[")) {
                    ar.h(com.xunmeng.el.v8.c.a.e(new JSONArray(aO)), fVar);
                } else if (aO.startsWith("\"")) {
                    if (aO.endsWith("\"")) {
                        ar.h(com.xunmeng.el.v8.c.a.e(aO.substring(1, aO.length() - 1)), fVar);
                        return;
                    }
                    M2Error.f(fVar, 3, "JSON.parse: Unexpected end of JSON input" + fVar.v());
                } else {
                    double parseDouble = Double.parseDouble(aO);
                    if (parseDouble % 1.0d == 0.0d) {
                        ar.c((long) parseDouble, fVar);
                    } else {
                        ar.d(parseDouble, fVar);
                    }
                }
            } catch (Exception e) {
                M2Error.f(fVar, 3, "JSON.parse:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e) + fVar.v());
            }
        }
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i = 0;
        try {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (ar.m(fVar) == 3 && ar.n(2, fVar).bq()) {
                i = 2;
            }
            switch (n.aF) {
                case 1:
                    ar.e(com.xunmeng.el.v8.c.a.f(n, fVar).toString(), fVar);
                    return;
                case 2:
                    ar.e("\"" + n.aO() + "\"", fVar);
                    return;
                case 3:
                    ar.e(com.xunmeng.el.v8.c.a.f(n, fVar).toString(), fVar);
                    return;
                case 4:
                    ar.e(com.xunmeng.el.v8.c.a.f(n, fVar).toString(), fVar);
                    return;
                case 5:
                    if (i != 0) {
                        ar.e(((JSONArray) com.xunmeng.el.v8.c.a.f(n, fVar)).toString(i), fVar);
                        return;
                    } else {
                        ar.e(((JSONArray) com.xunmeng.el.v8.c.a.f(n, fVar)).toString(), fVar);
                        return;
                    }
                case 6:
                    if (i != 0) {
                        ar.e(((JSONObject) com.xunmeng.el.v8.c.a.f(n, fVar)).toString(i), fVar);
                        return;
                    } else {
                        ar.e(((JSONObject) com.xunmeng.el.v8.c.a.f(n, fVar)).toString(), fVar);
                        return;
                    }
                case 7:
                    ar.k(fVar);
                    return;
                default:
                    ar.e(com.xunmeng.el.v8.c.a.f(n, fVar).toString(), fVar);
                    return;
            }
        } catch (Exception e) {
            M2Error.f(fVar, 3, "JSON.stringify:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e) + fVar.v());
        }
    }

    public static void k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar == null) {
            ar.k(fVar);
        } else {
            ar.c(cVar.ci(ar.n(0, fVar).bt()), fVar);
        }
    }

    public static void n(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.c(0L, fVar);
    }

    public static void o(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str;
        Object obj;
        String str2;
        Object obj2;
        String str3;
        String sb;
        String encodedPath;
        String str4;
        String str5;
        String str6;
        if (ar.m(fVar) == 0) {
            ar.k(fVar);
            return;
        }
        if (com.xunmeng.pinduoduo.m2.core.a.x()) {
            String[] strArr = {"hash", "hostname", "host", "href", "origin", "pathname", "port", "protocol", "search"};
            String[] strArr2 = new String[9];
            Uri g = xmg.mobilebase.lego.a.j.g(ar.n(0, fVar).aO(), strArr2);
            HashMap hashMap = new HashMap();
            for (int i = 0; i < 9; i++) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, strArr[i], new com.xunmeng.pinduoduo.m2.core.ah(strArr2[i]));
            }
            ArrayList arrayList = new ArrayList();
            for (String str7 : g.getQueryParameterNames()) {
                arrayList.add(new com.xunmeng.pinduoduo.m2.core.ah(str7));
                arrayList.add(new com.xunmeng.pinduoduo.m2.core.ah(com.xunmeng.pinduoduo.aop_defensor.q.a(g, str7)));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "searchParams", com.xunmeng.pinduoduo.m2.core.ah.bc(arrayList, fVar));
            ar.g(hashMap, fVar);
            return;
        }
        String aO = ar.n(0, fVar).aO();
        Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(aO);
        if (TextUtils.isEmpty(a2.getEncodedFragment())) {
            str = com.pushsdk.a.d;
        } else {
            str = "#" + a2.getEncodedFragment();
        }
        String host = a2.getHost();
        int port = a2.getPort();
        if (port == -1) {
            obj = "search";
            str2 = host;
        } else {
            str2 = host + ":" + port;
            obj = "search";
        }
        String scheme = a2.getScheme();
        if (!TextUtils.isEmpty(scheme)) {
            obj2 = "protocol";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(scheme);
            str3 = ":";
            sb2.append("://");
            sb2.append(str2);
            sb = sb2.toString();
        } else {
            str3 = ":";
            obj2 = "protocol";
            sb = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(a2.getEncodedPath())) {
            encodedPath = "/";
        } else {
            encodedPath = a2.getEncodedPath();
        }
        String encodedQuery = a2.getEncodedQuery();
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "hash", new com.xunmeng.pinduoduo.m2.core.ah(str));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "host", new com.xunmeng.pinduoduo.m2.core.ah(str2));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "hostname", new com.xunmeng.pinduoduo.m2.core.ah(host));
        if (TextUtils.isEmpty(a2.getEncodedPath())) {
            aO = aO + "/";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "href", new com.xunmeng.pinduoduo.m2.core.ah(aO));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "origin", new com.xunmeng.pinduoduo.m2.core.ah(sb));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "pathname", new com.xunmeng.pinduoduo.m2.core.ah(encodedPath));
        if (port != -1) {
            str4 = String.valueOf(port);
        } else {
            str4 = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "port", new com.xunmeng.pinduoduo.m2.core.ah(str4));
        if (TextUtils.isEmpty(scheme)) {
            str5 = com.pushsdk.a.d;
        } else {
            str5 = scheme + str3;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, obj2, new com.xunmeng.pinduoduo.m2.core.ah(str5));
        if (TextUtils.isEmpty(encodedQuery)) {
            str6 = com.pushsdk.a.d;
        } else {
            str6 = "?" + encodedQuery;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, obj, new com.xunmeng.pinduoduo.m2.core.ah(str6));
        ArrayList arrayList2 = new ArrayList();
        for (String str8 : a2.getQueryParameterNames()) {
            arrayList2.add(new com.xunmeng.pinduoduo.m2.core.ah(str8));
            arrayList2.add(new com.xunmeng.pinduoduo.m2.core.ah(com.xunmeng.pinduoduo.aop_defensor.q.a(a2, str8)));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "searchParams", com.xunmeng.pinduoduo.m2.core.ah.bc(arrayList2, fVar));
        ar.g(hashMap2, fVar);
    }

    public static void z(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str = "tel:" + ar.n(0, fVar).aO();
        Intent intent = new Intent("android.intent.action.DIAL", com.xunmeng.pinduoduo.aop_defensor.r.a(str));
        Context bI = cVar.bI();
        if (bI != null) {
            try {
                if (fVar.ab()) {
                    fVar.j.a(fVar, "[dial] url:" + str);
                }
                com.xunmeng.pinduoduo.sa.aop.b.a(bI, intent, "com.xunmeng.pinduoduo.m2.m2function.p_2#y");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        ar.k(fVar);
    }

    public static void C(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        JSONObject cR = cVar.cR();
        if (cR == null) {
            ar.k(fVar);
        } else {
            ar.h(com.xunmeng.el.v8.c.a.e(cR), fVar);
        }
    }

    public static void E(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Map<String, Long> n;
        long cF = cVar.cF();
        ao aoVar = cVar.af;
        long j = aoVar.f16841a;
        long j2 = aoVar.b;
        long j3 = aoVar.c;
        long j4 = aoVar.f;
        long j5 = aoVar.g;
        long j6 = aoVar.d;
        long j7 = aoVar.e;
        com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr = new com.xunmeng.pinduoduo.m2.core.ah[22];
        for (int i = 0; i < 22; i++) {
            ahVarArr[i] = com.xunmeng.pinduoduo.m2.core.ah.bn();
        }
        ahVarArr[0] = new com.xunmeng.pinduoduo.m2.core.ah(cF);
        ahVarArr[3] = new com.xunmeng.pinduoduo.m2.core.ah(j);
        ahVarArr[9] = new com.xunmeng.pinduoduo.m2.core.ah(j2);
        ahVarArr[13] = new com.xunmeng.pinduoduo.m2.core.ah(j3);
        ahVarArr[14] = new com.xunmeng.pinduoduo.m2.core.ah(j4);
        ahVarArr[15] = new com.xunmeng.pinduoduo.m2.core.ah(aoVar.h);
        ahVarArr[16] = new com.xunmeng.pinduoduo.m2.core.ah(j6);
        ahVarArr[17] = new com.xunmeng.pinduoduo.m2.core.ah(j7);
        ahVarArr[18] = new com.xunmeng.pinduoduo.m2.core.ah(j5);
        ahVarArr[19] = new com.xunmeng.pinduoduo.m2.core.ah(aoVar.i);
        ahVarArr[20] = new com.xunmeng.pinduoduo.m2.core.ah(aoVar.j);
        com.xunmeng.pinduoduo.lego.v8.core.ae bp = cVar.bp();
        if (bp != null && (n = bp.n()) != null) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, Long> entry : n.entrySet()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new com.xunmeng.pinduoduo.m2.core.ah(entry.getKey()), new com.xunmeng.pinduoduo.m2.core.ah(com.xunmeng.pinduoduo.aop_defensor.p.c(entry.getValue())));
            }
            ahVarArr[21] = com.xunmeng.pinduoduo.m2.core.ah.ba(hashMap);
        }
        com.xunmeng.pinduoduo.m2.core.ah ahVar = new com.xunmeng.pinduoduo.m2.core.ah();
        ahVar.aF = 5;
        ahVar.ar = 21;
        ahVar.aE = ahVarArr;
        ahVar.aJ = 21;
        ar.h(ahVar, fVar);
    }

    public static void G(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i;
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(2, fVar);
        if (n.aF == 5 && n2.bw() && n3.bw()) {
            FontStyle a2 = com.xunmeng.pinduoduo.lego.v8.parser.y.a(n2.bt());
            int bt = n3.bt();
            if (a2 == FontStyle.ITALIC) {
                i = 2;
            } else {
                i = 0;
            }
            if (com.xunmeng.pinduoduo.lego.v8.parser.z.a(bt)) {
                i |= 1;
            }
            for (int i2 = 0; i2 < n.aJ; i2++) {
                String aO = ((com.xunmeng.pinduoduo.m2.core.ah) n.aE[i2]).aO();
                char c2 = 65535;
                int i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(aO);
                if (i3 != -1826767928) {
                    if (i3 != -737385400) {
                        if (i3 == 1544803905 && com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "default")) {
                            c2 = 0;
                        }
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "iconfont")) {
                        c2 = 1;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(aO, "walletfont")) {
                    c2 = 2;
                }
                if (c2 != 0) {
                    if (c2 != 1) {
                        if (c2 != 2) {
                            Typeface create = Typeface.create(Typeface.DEFAULT, i);
                            Typeface create2 = Typeface.create(aO, i);
                            if (create2 != create) {
                                ar.j(create2, fVar);
                                return;
                            }
                        } else {
                            Typeface a3 = com.xunmeng.pinduoduo.lego.dependency.a.g().a(cVar.bI());
                            if (a3 != null) {
                                ar.j(a3, fVar);
                                return;
                            }
                        }
                    } else {
                        if (X == null) {
                            try {
                                X = com.xunmeng.pinduoduo.lego.dependency.a.g().c(cVar.bI());
                            } catch (Exception e) {
                                ThrowableExtension.printStackTrace(e);
                            }
                        }
                        Typeface typeface = X;
                        if (typeface != null) {
                            ar.j(typeface, fVar);
                            return;
                        }
                    }
                } else {
                    ar.j(Typeface.create(Typeface.DEFAULT, i), fVar);
                    return;
                }
            }
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void H(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.aF == 9 && n2.bw()) {
            float b2 = com.xunmeng.pinduoduo.lego.v8.parser.d.b(n2.br(), fVar.K());
            Paint paint = new Paint();
            paint.setTypeface((Typeface) n.az);
            paint.setTextSize(b2);
            float ascent = paint.ascent();
            float descent = paint.descent();
            HashMap hashMap = new HashMap(4);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new com.xunmeng.pinduoduo.m2.core.ah("ascent"), new com.xunmeng.pinduoduo.m2.core.ah(com.xunmeng.pinduoduo.lego.v8.utils.b.z(cVar, ascent, fVar.Z())));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, new com.xunmeng.pinduoduo.m2.core.ah("descent"), new com.xunmeng.pinduoduo.m2.core.ah(com.xunmeng.pinduoduo.lego.v8.utils.b.z(cVar, descent, fVar.Z())));
            ar.h(com.xunmeng.pinduoduo.m2.core.ah.ba(hashMap), fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void I(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr;
        int m = ar.m(fVar);
        if (m == 0) {
            ar.k(fVar);
            return;
        }
        int i = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 2) {
            ar.k(fVar);
            return;
        }
        String aO = n.aO();
        String str = null;
        if (m > 1) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
            if (n2.bw()) {
                str = String.valueOf(n2.bt());
            } else if (n2.aF == 2) {
                str = n2.aO();
            }
            int i2 = m - 1;
            ahVarArr = new com.xunmeng.pinduoduo.m2.core.ah[i2];
            while (i < i2) {
                int i3 = i + 1;
                ahVarArr[i] = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(i3, fVar));
                i = i3;
            }
        } else {
            ahVarArr = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = "anonymous@" + com.xunmeng.pinduoduo.aop_defensor.l.i(aO);
        }
        ar.h(fVar.ag(aO, str, ahVarArr), fVar);
    }

    public static void J(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) == 0) {
            M2Error.f(fVar, 6, "no lib label");
            return;
        }
        int bt = ar.n(0, fVar).bt();
        String bq = cVar.bq(bt);
        if (TextUtils.isEmpty(bq)) {
            M2Error.f(fVar, 6, "bad template, label=" + bt);
            return;
        }
        ar.e(bq, fVar);
    }

    public static void N(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ar.e(cVar.at(), fVar);
    }

    private static boolean Y(View view) {
        if (!android.support.v4.view.u.ai(view) || view.getVisibility() != 0 || view.getAlpha() == 0.0f) {
            return false;
        }
        return true;
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        long w = cVar.by().w();
        if (Build.VERSION.SDK_INT >= 17) {
            double elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            double d = w;
            Double.isNaN(d);
            Double.isNaN(elapsedRealtimeNanos);
            ar.d((elapsedRealtimeNanos - (d * 1000000.0d)) / 1000000.0d, fVar);
            return;
        }
        ar.c(SystemClock.elapsedRealtime() - w, fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i = 0;
        if (com.xunmeng.pinduoduo.m2.core.a.u()) {
            com.xunmeng.pinduoduo.m2.core.ah aM = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(0, fVar));
            if (cVar != null) {
                i = xmg.mobilebase.lego.a.j.a(cVar, new xmg.mobilebase.lego.a.l(aM));
            }
            if (i > 0) {
                ar.c(i, fVar);
            } else {
                ar.k(fVar);
            }
        } else if (cVar == null) {
            ar.k(fVar);
        } else {
            final com.xunmeng.pinduoduo.m2.core.ah aM2 = com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(0, fVar));
            int ch = cVar.ch(new com.xunmeng.pinduoduo.lego.v8.core.d() { // from class: com.xunmeng.pinduoduo.m2.m2function.y.1
                @Override // com.xunmeng.pinduoduo.lego.v8.core.d
                public void c(long j) {
                    try {
                        com.xunmeng.pinduoduo.lego.v8.core.c.this.cf().o(aM2, new com.xunmeng.pinduoduo.m2.core.ah(j));
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }

                @Override // com.xunmeng.pinduoduo.lego.v8.core.d
                public void d() {
                }
            });
            if (ch > 0) {
                ar.c(ch, fVar);
            } else {
                ar.k(fVar);
            }
        }
    }

    public static void l(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        boolean z;
        double d;
        double d2;
        if (cVar.aE() != null) {
            z = cVar.aE().h();
        } else {
            z = true;
        }
        HashMap hashMap = new HashMap();
        boolean aF = cVar.aF();
        if (z) {
            double d3 = com.xunmeng.pinduoduo.lego.v8.utils.b.d(cVar);
            double e = com.xunmeng.pinduoduo.lego.v8.utils.b.e(cVar);
            if (aF) {
                d2 = Math.max(d3, e);
            } else {
                d2 = d3;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "width", new com.xunmeng.pinduoduo.m2.core.ah(d2));
            if (aF) {
                e = Math.min(d3, e);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "height", new com.xunmeng.pinduoduo.m2.core.ah(e));
        } else {
            double i = com.xunmeng.pinduoduo.lego.v8.utils.b.i(cVar);
            double k = com.xunmeng.pinduoduo.lego.v8.utils.b.k(cVar);
            if (aF) {
                d = Math.max(i, k);
            } else {
                d = i;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "width", new com.xunmeng.pinduoduo.m2.core.ah(d));
            if (aF) {
                k = Math.min(i, k);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "height", new com.xunmeng.pinduoduo.m2.core.ah(k));
        }
        ar.g(hashMap, fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String u = com.xunmeng.pinduoduo.lego.dependency.a.g().u();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "userAgent", new com.xunmeng.pinduoduo.m2.core.ah(u));
        ar.g(hashMap, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0050, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0052, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0060, code lost:
        if (r8.bottom != r7.y) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
        if (r7.x != r3.findViewById(16908290).getWidth()) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void y(com.xunmeng.el.v8.core.f r10, com.xunmeng.pinduoduo.lego.v8.core.c r11) {
        /*
            android.content.Context r0 = r11.bI()
            boolean r0 = r0 instanceof android.app.Activity
            r1 = 0
            if (r0 == 0) goto Lee
            android.content.Context r0 = r11.bI()
            android.app.Activity r0 = (android.app.Activity) r0
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 17
            r5 = 1
            r6 = 0
            if (r3 < r4) goto L69
            android.view.Window r3 = r0.getWindow()
            android.view.WindowManager r3 = r3.getWindowManager()
            android.view.Display r3 = r3.getDefaultDisplay()
            android.graphics.Point r7 = new android.graphics.Point
            r7.<init>()
            r3.getRealSize(r7)
            android.view.Window r3 = r0.getWindow()
            android.view.View r3 = r3.getDecorView()
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            r9 = 2
            int r8 = r8.orientation
            if (r9 != r8) goto L54
            r8 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r3 = r3.findViewById(r8)
            int r7 = r7.x
            int r3 = r3.getWidth()
            if (r7 == r3) goto L52
        L50:
            r3 = 1
            goto L63
        L52:
            r3 = 0
            goto L63
        L54:
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r3.getWindowVisibleDisplayFrame(r8)
            int r3 = r8.bottom
            int r7 = r7.y
            if (r3 == r7) goto L52
            goto L50
        L63:
            if (r3 != 0) goto L7b
            com.xunmeng.pinduoduo.m2.core.ar.c(r1, r10)
            return
        L69:
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r0)
            boolean r3 = r3.hasPermanentMenuKey()
            r7 = 4
            boolean r7 = android.view.KeyCharacterMap.deviceHasKey(r7)
            if (r3 != 0) goto Lea
            if (r7 == 0) goto L7b
            goto Lea
        L7b:
            java.lang.String r3 = android.os.Build.MANUFACTURER
            java.lang.String r7 = "Xiaomi"
            boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r3)
            if (r3 == 0) goto La6
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 <= r4) goto La6
            android.content.ContentResolver r3 = r0.getContentResolver()
            java.lang.String r4 = "force_fsg_nav_bar"
            int r3 = android.provider.Settings.Global.getInt(r3, r4, r6)
            if (r3 == 0) goto L97
            r3 = 1
            goto L98
        L97:
            r3 = 0
        L98:
            android.content.ContentResolver r4 = r0.getContentResolver()
            java.lang.String r7 = "hide_gesture_line"
            int r4 = android.provider.Settings.Global.getInt(r4, r7, r5)
            if (r4 == 0) goto La5
            r6 = 1
        La5:
            r6 = r6 & r3
        La6:
            if (r6 == 0) goto Lac
            com.xunmeng.pinduoduo.m2.core.ar.c(r1, r10)
            return
        Lac:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r3 = "navigation_bar_height"
            java.lang.String r4 = "dimen"
            java.lang.String r6 = "android"
            int r3 = r0.getIdentifier(r3, r4, r6)
            if (r3 <= 0) goto Le6
            int r0 = r0.getDimensionPixelSize(r3)
            com.xunmeng.pinduoduo.lego.service.n r1 = r11.aE()
            if (r1 == 0) goto Lce
            com.xunmeng.pinduoduo.lego.service.n r1 = r11.aE()
            boolean r5 = r1.h()
        Lce:
            if (r5 == 0) goto Ld9
            float r0 = (float) r0
            double r0 = com.xunmeng.pinduoduo.lego.v8.utils.b.w(r11, r0)
            com.xunmeng.pinduoduo.m2.core.ar.d(r0, r10)
            return
        Ld9:
            android.content.Context r11 = r11.bI()
            float r0 = (float) r0
            double r0 = com.xunmeng.pinduoduo.lego.v8.utils.b.v(r11, r0)
            com.xunmeng.pinduoduo.m2.core.ar.d(r0, r10)
            return
        Le6:
            com.xunmeng.pinduoduo.m2.core.ar.c(r1, r10)
            return
        Lea:
            com.xunmeng.pinduoduo.m2.core.ar.c(r1, r10)
            return
        Lee:
            com.xunmeng.pinduoduo.m2.core.ar.c(r1, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.y.y(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c):void");
    }

    public static void a() {
    }

    public static void f() {
    }
}
