package com.xunmeng.pinduoduo.lego.v8.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    public static Object a(Object obj, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (obj == null) {
            return Parser.Node.undefinedNode();
        }
        if (obj instanceof com.google.gson.j) {
            return Parser.Node.undefinedNode();
        }
        if (obj instanceof JsonObject) {
            ArrayList arrayList = new ArrayList();
            JsonObject jsonObject = (JsonObject) obj;
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                String obj2 = entry.getKey().toString();
                entry.getValue();
                arrayList.add(new Parser.Node(obj2));
                arrayList.add((Parser.Node) a(jsonObject.get(obj2), cVar));
            }
            return Parser.Node.a((List<Parser.Node>) arrayList);
        }
        if (obj instanceof com.google.gson.g) {
            com.google.gson.g gVar = (com.google.gson.g) obj;
            Parser.Node node = new Parser.Node();
            node.t = 5;
            node.q = new ArrayList();
            for (int i = 0; i < gVar.f(); i++) {
                node.q.add((Parser.Node) a(gVar.g(i), cVar));
            }
            return node;
        }
        com.google.gson.l lVar = (com.google.gson.l) obj;
        if (lVar.e()) {
            return new Parser.Node(lVar.getAsString());
        }
        if (lVar.d()) {
            return b(lVar, cVar);
        }
        if (lVar.c()) {
            if (lVar.getAsBoolean()) {
                return new Parser.Node(true);
            }
            return new Parser.Node(false);
        }
        return Parser.Node.undefinedNode();
    }

    private static Parser.Node b(com.google.gson.l lVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Number asNumber = lVar.getAsNumber();
        if (com.xunmeng.pinduoduo.m2.core.a.W() && (asNumber instanceof Long)) {
            long longValue = asNumber.longValue();
            if (Math.abs(longValue) > 10000000000000000L && cVar != null) {
                cVar.bz().f(cVar, cVar.bI(), 111404, "json_parse_error");
                PLog.logI("LegoModelUtil", "parse long error data is " + longValue, "0");
            }
        }
        if (cVar != null && cVar.dj()) {
            if (asNumber instanceof Long) {
                return new Parser.Node(asNumber.longValue());
            }
            return new Parser.Node(asNumber.doubleValue());
        }
        return new Parser.Node(lVar.getAsDouble());
    }
}
