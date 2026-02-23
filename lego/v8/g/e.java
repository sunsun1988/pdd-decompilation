package com.xunmeng.pinduoduo.lego.v8.g;

import android.net.Uri;
import com.xunmeng.el.v8.core.Parser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static Parser.Node b(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 2) {
            return Parser.Node.undefinedNode();
        }
        Parser.Node node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
        if (node.getHashMap().containsKey(node2)) {
            return new Parser.Node(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.L(node.getHashMap(), node2)).toString());
        }
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node c(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 3) {
            return Parser.Node.undefinedNode();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(node.getHashMap(), new Parser.Node(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).toString()), new Parser.Node(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2)).toString()));
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node d(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getHashMap().containsKey((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1))) {
            return new Parser.Node(1L);
        }
        return new Parser.Node(0L);
    }

    public static Parser.Node e(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < 3) {
            return Parser.Node.undefinedNode();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(node.getHashMap(), new Parser.Node(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).toString()), new Parser.Node(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2)).toString()));
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node f(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i = 0;
        StringBuilder sb = new StringBuilder();
        HashMap<Parser.Node, Parser.Node> hashMap = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getHashMap();
        for (Parser.Node node : hashMap.keySet()) {
            if (i > 0) {
                sb.append("&");
            }
            sb.append(node.toString());
            sb.append("=");
            sb.append(Uri.encode(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, node)).toString(), com.pushsdk.a.d));
            i++;
        }
        return new Parser.Node(sb.toString());
    }

    public static Parser.Node a(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return Parser.Node.undefinedNode();
        }
        Parser.Node node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (node.t == 6) {
            return Parser.Node.newMapNode(node.getHashMap());
        }
        String string = node.getString();
        if (string != null && com.xunmeng.pinduoduo.aop_defensor.l.m(string) != 0) {
            int indexOf = string.indexOf("?");
            if (indexOf >= 0) {
                string = com.xunmeng.pinduoduo.aop_defensor.i.a(string, indexOf + 1);
            }
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(string, "&");
            ArrayList arrayList = new ArrayList();
            for (String str : k) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
                    int indexOf2 = str.indexOf("=");
                    if (indexOf2 > 0) {
                        arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf2)));
                        arrayList.add(new Parser.Node(Uri.decode(com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf2 + 1))));
                    } else {
                        arrayList.add(new Parser.Node(str));
                        arrayList.add(new Parser.Node(com.pushsdk.a.d));
                    }
                }
            }
            return Parser.Node.a((List<Parser.Node>) arrayList);
        }
        return Parser.Node.b();
    }
}
