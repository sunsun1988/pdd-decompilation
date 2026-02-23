package com.xunmeng.pinduoduo.lego.v8.g;

import com.xunmeng.el.v8.core.Parser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z {
    private static final JSONObject d = new JSONObject();

    public static Parser.Node a(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        JSONObject jSONObject;
        Parser.Node node;
        Parser.Node node2;
        String string = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getString();
        String string2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).getString();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 2) {
            jSONObject = e((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2), cVar);
        } else {
            jSONObject = d;
        }
        JSONObject jSONObject2 = jSONObject;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 3) {
            node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 3);
        } else {
            node = null;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 4) {
            node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 4);
        } else {
            node2 = null;
        }
        cVar.bl().B(string, string2, jSONObject2, node, node2);
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node b(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        JSONObject jSONObject;
        String string = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getString();
        String string2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).getString();
        Object a2 = com.xunmeng.el.v8.c.a.a((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2));
        if (a2 instanceof JSONObject) {
            jSONObject = (JSONObject) a2;
        } else {
            jSONObject = d;
        }
        long d2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 3)).d();
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 4);
        cVar.bl().i(node);
        cVar.bl().C(string, string2, jSONObject, d2, node);
        return Parser.Node.undefinedNode();
    }

    public static void c(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Parser.Node node, Parser.Node node2) {
        if (cVar != null && node != null) {
            f(cVar, node, node2);
        }
    }

    private static void f(final com.xunmeng.pinduoduo.lego.v8.core.c cVar, final Parser.Node node, final Parser.Node node2) {
        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.g.z.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = com.xunmeng.pinduoduo.lego.v8.core.c.this;
                    if (cVar2 != null && node != null) {
                        cVar2.cf().q(node, node2);
                    }
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.lego.v8.core.c.this.bw().e("LegoV8.PinB", "PinBridgeHandler_invokeCallback invokeOnMain error", e);
                }
            }
        });
    }

    private static Parser.Node g(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Parser.Node node) {
        if (node.t != 6 && node.t != 5) {
            return node;
        }
        Parser.Node node2 = new Parser.Node();
        node2.t = node.t;
        if (node.t == 5) {
            List<Parser.Node> list = node.q;
            ArrayList arrayList = new ArrayList();
            node2.q = arrayList;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Parser.Node node3 = (Parser.Node) V.next();
                if (node3.t == 8) {
                    int ck = cVar.ck(node3);
                    arrayList.add(new Parser.Node("__aimi_function_" + ck));
                } else if (node3.t != 5 && node3.t != 6) {
                    arrayList.add(node3);
                } else {
                    arrayList.add(g(cVar, node3));
                }
            }
            return node2;
        }
        ArrayList arrayList2 = new ArrayList();
        node2.r = arrayList2;
        HashMap<Parser.Node, Parser.Node> hashMap = node.getHashMap();
        for (Parser.Node node4 : hashMap.keySet()) {
            if (node4.t == 8) {
                int ck2 = cVar.ck(node4);
                arrayList2.add(new Parser.Node("__aimi_function_" + ck2));
            } else if (node4.t != 5 && node4.t != 6) {
                arrayList2.add(node4);
            } else {
                arrayList2.add(g(cVar, node4));
            }
            Parser.Node node5 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, node4);
            if (node5.t == 8) {
                int ck3 = cVar.ck(node5);
                arrayList2.add(new Parser.Node("__aimi_function_" + ck3));
            } else if (node5.t != 5 && node5.t != 6) {
                arrayList2.add(node5);
            } else {
                arrayList2.add(g(cVar, node5));
            }
        }
        return node2;
    }

    private static JSONObject e(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object a2 = com.xunmeng.el.v8.c.a.a(g(cVar, node));
        if (a2 instanceof JSONObject) {
            return (JSONObject) a2;
        }
        return d;
    }
}
