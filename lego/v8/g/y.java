package com.xunmeng.pinduoduo.lego.v8.g;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y {
    public static Parser.Node a(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.e.a.b().o(cVar.bI(), list.get(0).getString());
        return Parser.Node.undefinedNode();
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.e.a.b().o(cVar.bI(), ar.n(0, fVar).aO());
        ar.k(fVar);
    }

    public static Parser.Node c(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.e.a.b().p(cVar.bI(), list.get(0).getString());
        return Parser.Node.undefinedNode();
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.e.a.b().p(cVar.bI(), ar.n(0, fVar).aO());
        ar.k(fVar);
    }

    public static Parser.Node e(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        Parser.Node node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
        if (node.l instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().q(((com.xunmeng.pinduoduo.lego.v8.component.a) node.l).getView(), node2.getString(), cVar.bI());
        }
        return Parser.Node.undefinedNode();
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        View findViewById;
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().q(((com.xunmeng.pinduoduo.lego.v8.component.a) n.az).getView(), n2.aO(), cVar.bI());
        } else if (n.aF == 7) {
            Context bI = cVar.bI();
            if ((bI instanceof Activity) && (findViewById = ((Activity) bI).getWindow().getDecorView().findViewById(16908290)) != null) {
                com.xunmeng.pinduoduo.lego.v8.e.a.b().q(findViewById, n2.aO(), cVar.bI());
            }
        }
        ar.k(fVar);
    }
}
