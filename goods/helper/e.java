package com.xunmeng.pinduoduo.goods.helper;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private static Map<String, e> f = new HashMap(4);
    private static Map<String, String> g = new HashMap(10);
    private Map<String, String> h = new HashMap(10);
    private final String i;

    public static e d(String str) {
        e eVar = (e) l.h(f, str);
        if (eVar == null) {
            e eVar2 = new e(str);
            l.I(f, str, eVar2);
            return eVar2;
        }
        return eVar;
    }

    public String b(String str) {
        if (str == null) {
            return null;
        }
        return (String) l.h(this.h, str);
    }

    public List<String> c() {
        Set<String> a2;
        ArrayList arrayList = new ArrayList();
        if (com.xunmeng.pinduoduo.goods.a.c.h() && (a2 = f.a()) != null) {
            arrayList.addAll(a2);
            Logger.logI("LegoTemplateCache", "mmkv saved lego hashs: " + a2.toString(), "0");
        }
        if (g.isEmpty()) {
            return arrayList;
        }
        if (this.h.isEmpty()) {
            for (Map.Entry<String, String> entry : g.entrySet()) {
                String key = entry.getKey();
                l.I(this.h, key, entry.getValue());
                arrayList.add(key);
            }
        }
        Logger.logI("LegoTemplateCache", "request param lego hashes: " + arrayList, "0");
        return arrayList;
    }

    public void e() {
        this.h.clear();
        if (l.M(g) > 20) {
            g.clear();
        }
        f.remove(this.i);
    }

    private e(String str) {
        this.i = str;
    }

    public static void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            l.I(g, str, str2);
        }
    }
}
