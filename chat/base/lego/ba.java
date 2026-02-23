package com.xunmeng.pinduoduo.chat.base.lego;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ba {
    private static JsonObject e;
    private static JsonObject f;
    private static final Map<String, JsonObject> g = new ConcurrentHashMap();
    private static final Map<String, JsonObject> h = new ConcurrentHashMap();

    public static JsonObject a(String str, String str2) {
        String str3;
        try {
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            if (av.b().f9004a) {
                av.b().f9004a = false;
                e = null;
                f = null;
                g.clear();
                h.clear();
            }
            if (f == null) {
                String f2 = av.b().f();
                if (!TextUtils.isEmpty(f2)) {
                    f = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(f2, JsonObject.class);
                }
            }
            JsonObject jsonObject = f;
            if (jsonObject != null && !jsonObject.entrySet().isEmpty()) {
                if (!TextUtils.isEmpty(str)) {
                    str3 = str + "/" + str2;
                } else {
                    Iterator<Map.Entry<String, JsonElement>> it = f.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str4 = (String) m.b.a(it.next()).g(bh.f9019a).c(com.pushsdk.a.d);
                            if (str4.contains(str2)) {
                                str3 = str4;
                                break;
                            }
                        } else {
                            str3 = com.pushsdk.a.d;
                            break;
                        }
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    Map<String, JsonObject> map = h;
                    if (!map.containsKey(str3)) {
                        int i = i(str3);
                        if (i >= 0) {
                            JsonObject g2 = av.b().g(i);
                            int intValue = ((Integer) m.b.a(g2).g(bi.f9020a).g(bj.f9021a).g(bk.f9022a).c(-1)).intValue();
                            String str5 = (String) m.b.a(g2).g(bl.f9023a).g(bm.f9024a).c(com.pushsdk.a.d);
                            String str6 = (String) m.b.a(g2).g(bb.f9013a).g(bc.f9014a).c(com.pushsdk.a.d);
                            if (i == intValue && ((TextUtils.isEmpty(str) || TextUtils.equals(str, str5)) && TextUtils.equals(str2, str6))) {
                                if (g2 != null && !g2.entrySet().isEmpty()) {
                                    map.put(str3, g2);
                                }
                            }
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Rf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, Integer.valueOf(i), str5, str6, Integer.valueOf(intValue));
                        }
                        return null;
                    }
                }
                Map<String, JsonObject> map2 = h;
                if (map2.containsKey(str3)) {
                    return (JsonObject) com.xunmeng.pinduoduo.aop_defensor.l.h(map2, str3);
                }
            }
            return null;
        } catch (Exception e2) {
            PLog.logE("LegoTemplateCreator", "getM2LegoTemplate error: " + Log.getStackTraceString(e2), "0");
            return null;
        }
    }

    private static int i(String str) {
        Set<Map.Entry> set = (Set) m.b.a(f).g(bd.f9015a).b();
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(set)) {
            for (Map.Entry entry : set) {
                if (TextUtils.equals(str, (String) m.b.a(entry).g(be.f9016a).c(com.pushsdk.a.d))) {
                    return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(entry).g(bf.f9017a).g(bg.f9018a).c(-1));
                }
            }
        }
        return -1;
    }
}
