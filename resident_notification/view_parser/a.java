package com.xunmeng.pinduoduo.resident_notification.view_parser;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.resident_notification.view_parser.i;
import com.xunmeng.pinduoduo.resident_notification.view_parser.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(JsonElement jsonElement, c cVar) {
        return b(jsonElement, cVar, null);
    }

    private static boolean e(JsonElement jsonElement) {
        return (jsonElement == null || jsonElement.isJsonNull() || !jsonElement.isJsonObject()) ? false : true;
    }

    private static void c(List<String> list, Map<String, String> map, JsonElement jsonElement) {
        try {
            JSONObject jSONObject = new JSONObject(jsonElement.toString());
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (list.contains(next)) {
                    String optString = jSONObject.optString(next, com.pushsdk.a.d);
                    if (!TextUtils.isEmpty(optString)) {
                        map.put(next, optString);
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("Pdd.DataParser", e);
        }
    }

    private static boolean d(String str) {
        List fromJson2List = JSONFormatUtils.fromJson2List(str, i.class);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) <= 0) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fromJson2List);
        while (V.hasNext()) {
            i iVar = (i) V.next();
            if (iVar != null) {
                i.a b = iVar.b();
                if (!TextUtils.isEmpty(b.f19694a) || !TextUtils.isEmpty(b.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static String f(String str, int i, j jVar) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(JSONFormatUtils.fromJson2List(str, i.class));
        String str2 = com.pushsdk.a.d;
        while (V.hasNext()) {
            i iVar = (i) V.next();
            if (iVar != null && !TextUtils.isEmpty(iVar.a())) {
                i.a b = iVar.b();
                if (!TextUtils.isEmpty(b.f19694a) || !TextUtils.isEmpty(b.b)) {
                    jVar.z(new j.a(i, com.xunmeng.pinduoduo.aop_defensor.l.m(iVar.a()) + i), iVar);
                }
                str2 = str2 + iVar.a();
                i += com.xunmeng.pinduoduo.aop_defensor.l.m(iVar.a());
            }
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(JsonElement jsonElement, c cVar, JsonElement jsonElement2) {
        String n;
        if (!cVar.a()) {
            return true;
        }
        if (!e(jsonElement)) {
            return false;
        }
        if (cVar instanceof f) {
            n = ((f) cVar).d();
        } else {
            n = ((j) cVar).n();
        }
        List<String> g = g(n);
        if (g != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g) > 0) {
            HashMap hashMap = new HashMap();
            if (e(jsonElement2) && AbTest.instance().isFlowControl("ab_allow_text_enhance_5570", true)) {
                c(g, hashMap, jsonElement2);
            }
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(jsonElement.toString());
                Iterator<String> keys = a2.keys();
                int i = 0;
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (g.contains(next)) {
                        if (cVar instanceof f) {
                            String d = ((f) cVar).d();
                            ((f) cVar).c = d.replace("${" + next + "}", a2.optString(next));
                        } else if (cVar instanceof j) {
                            String n2 = ((j) cVar).n();
                            String optString = a2.optString(next);
                            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, next);
                            if (!TextUtils.isEmpty(str) && d(str)) {
                                ((j) cVar).g = true;
                                optString = f(str, n2.indexOf("${" + next + "}"), (j) cVar);
                            }
                            ((j) cVar).c = n2.replace("${" + next + "}", optString);
                        }
                        i++;
                    }
                }
                if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(g)) {
                    return true;
                }
                return false;
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return false;
    }

    private static List<String> g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int indexOf = str.indexOf("${");
        int indexOf2 = str.indexOf("}", indexOf);
        while (indexOf != -1 && indexOf2 != -1) {
            int i = indexOf + 2;
            if (i < indexOf2) {
                arrayList.add(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, indexOf2));
            }
            indexOf = str.indexOf("${", indexOf2);
            indexOf2 = str.indexOf("}", indexOf);
        }
        return arrayList;
    }
}
