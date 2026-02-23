package com.xunmeng.pinduoduo.lego.v8.view.b;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.el.v8.core.f;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.lego.v8.core.al;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.b.a;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static Parser.Node a(ArrayList<Parser.Node> arrayList, f fVar, c cVar) {
        JSONObject jSONObject;
        Parser.Node node = (Parser.Node) l.z(arrayList, 0);
        if (!(node.l instanceof Node)) {
            cVar.bw().e("LegoV8.pop", "node0.objectValue is not Node : " + node.l);
            return Parser.Node.undefinedNode();
        }
        float f = 0.0f;
        if (l.v(arrayList) > 2) {
            f = (float) ((Parser.Node) l.z(arrayList, 2)).c();
        }
        Parser.Node node2 = null;
        if (l.v(arrayList) > 3) {
            jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.a((Parser.Node) l.z(arrayList, 3));
        } else {
            jSONObject = null;
        }
        if (l.v(arrayList) > 1) {
            node2 = (Parser.Node) l.z(arrayList, 1);
        }
        g(cVar, (Node) node.l, f, jSONObject, node2);
        return Parser.Node.undefinedNode();
    }

    public static void b(f fVar, c cVar) {
        JSONObject jSONObject;
        ah ahVar;
        ah n = ar.n(0, fVar);
        if (!(n.az instanceof Node)) {
            cVar.bw().e("LegoV8.pop", "node0.objectValue is not Node : " + n.az);
            ar.k(fVar);
            return;
        }
        int m = ar.m(fVar);
        float f = 0.0f;
        if (m > 2) {
            f = (float) ar.n(2, fVar).br();
        }
        ah ahVar2 = null;
        if (m > 3) {
            jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(3, fVar), null);
        } else {
            jSONObject = null;
        }
        if (m > 1) {
            ahVar = ar.n(1, fVar);
        } else {
            ahVar = null;
        }
        Node node = (Node) n.az;
        if (ahVar != null) {
            ahVar2 = ah.aM(ahVar);
        }
        g(cVar, node, f, jSONObject, ahVar2);
        ar.k(fVar);
    }

    public static Parser.Node e(List<Parser.Node> list, f fVar, c cVar) {
        float c = (float) ((Parser.Node) l.y(list, 0)).c();
        a aC = cVar.aC();
        if (aC != null && aC.isShowing()) {
            aC.c(c);
        }
        return Parser.Node.undefinedNode();
    }

    public static void f(f fVar, c cVar) {
        float br = (float) ar.n(0, fVar).br();
        a aC = cVar.aC();
        if (aC != null && aC.isShowing()) {
            aC.c(br);
        }
        ar.k(fVar);
    }

    private static void g(final c cVar, Node node, float f, JSONObject jSONObject, final Object obj) {
        al alVar = new al();
        alVar.a(cVar);
        com.xunmeng.pinduoduo.lego.v8.component.a d = alVar.d(node);
        a aC = cVar.aC();
        if (aC == null) {
            aC = new a(cVar.bI(), f);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.lego.v8.view.b.a_2");
            cVar.aB(aC);
        } else {
            aC.c(f);
        }
        if (jSONObject != null) {
            aC.a(jSONObject.optBoolean("overlay_status_bar", true));
            aC.b(jSONObject.optBoolean("overlay_navigation_bar", true));
        }
        if (obj != null) {
            aC.f(new a.InterfaceC0706a() { // from class: com.xunmeng.pinduoduo.lego.v8.view.b.b.1
                @Override // com.xunmeng.pinduoduo.lego.v8.view.b.a.InterfaceC0706a
                public boolean a() {
                    boolean bq;
                    try {
                        if (obj instanceof Parser.Node) {
                            bq = ((Parser.Node) cVar.cf().k((Parser.Node) obj, new JSONObject())).toBool();
                        } else {
                            bq = cVar.cf().n((ah) obj, new JSONObject()).bq();
                        }
                        return bq;
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                        return false;
                    }
                }
            });
        } else {
            aC.f(null);
        }
        aC.d(d);
        if (!h(cVar.bI())) {
            aC.show();
        }
    }

    private static boolean h(Context context) {
        boolean z = context instanceof Activity;
        if (z && ((Activity) context).isFinishing()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073NR", "0");
            return true;
        } else if (Build.VERSION.SDK_INT < 17 || !z || !((Activity) context).isDestroyed() || !com.xunmeng.pinduoduo.lego.dependency.a.g().d("ab_lego_fix_popup_6390", false)) {
            return false;
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073NS", "0");
            return true;
        }
    }

    public static Parser.Node c(ArrayList<Parser.Node> arrayList, f fVar, c cVar) {
        a aC = cVar.aC();
        if (aC != null && aC.isShowing() && !h(cVar.bI())) {
            aC.dismiss();
        }
        return Parser.Node.undefinedNode();
    }

    public static void d(f fVar, c cVar) {
        a aC = cVar.aC();
        if (aC != null && aC.isShowing() && !h(cVar.bI())) {
            aC.dismiss();
        }
        ar.k(fVar);
    }
}
