package com.xunmeng.pinduoduo.chat.base.legoBuiltIn;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private static final Map<Integer, String> h = new ConcurrentHashMap();
    private static final Map<Integer, String> i = new ConcurrentHashMap();

    public static String c(LegoBuiltInM2TemplateEnum legoBuiltInM2TemplateEnum) {
        if (legoBuiltInM2TemplateEnum == null) {
            return com.pushsdk.a.d;
        }
        if (a.b().f9042a) {
            a.b().f9042a = false;
            h.clear();
            i.clear();
        }
        if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
            String str = (String) m.b.a(com.xunmeng.pinduoduo.chat.api.debug.a.d(String.valueOf(legoBuiltInM2TemplateEnum.getId()))).g(f.f9048a).g(g.f9049a).g(h.f9050a).g(i.f9051a).b();
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return j(legoBuiltInM2TemplateEnum);
    }

    private static String j(LegoBuiltInM2TemplateEnum legoBuiltInM2TemplateEnum) {
        Map<Integer, String> map = i;
        if (!map.containsKey(Integer.valueOf(legoBuiltInM2TemplateEnum.getId()))) {
            l.I(map, Integer.valueOf(legoBuiltInM2TemplateEnum.getId()), legoBuiltInM2TemplateEnum.getTemplate());
            if (a.b().e() > legoBuiltInM2TemplateEnum.getSequence()) {
                String f = a.b().f(legoBuiltInM2TemplateEnum.getId());
                if (!TextUtils.isEmpty(f)) {
                    l.I(map, Integer.valueOf(legoBuiltInM2TemplateEnum.getId()), f);
                }
            }
        }
        if (map.containsKey(Integer.valueOf(legoBuiltInM2TemplateEnum.getId()))) {
            return (String) l.h(map, Integer.valueOf(legoBuiltInM2TemplateEnum.getId()));
        }
        return com.pushsdk.a.d;
    }

    public static LegoBuiltInM2TemplateEnum a(String str) {
        LegoBuiltInM2TemplateEnum[] valuesCustom;
        for (LegoBuiltInM2TemplateEnum legoBuiltInM2TemplateEnum : LegoBuiltInM2TemplateEnum.valuesCustom()) {
            if (l.R(com.xunmeng.pinduoduo.aop_defensor.i.a(legoBuiltInM2TemplateEnum.name(), l.m("LegoBuiltInTemplate_floor_")), str)) {
                return legoBuiltInM2TemplateEnum;
            }
        }
        return null;
    }

    public static String b(String str) {
        return c(a(str));
    }

    public static JsonObject d(LegoBuiltInM2TemplateEnum legoBuiltInM2TemplateEnum) {
        if (com.xunmeng.pinduoduo.chat.api.debug.a.a() && legoBuiltInM2TemplateEnum != null) {
            return (JsonObject) m.b.a(com.xunmeng.pinduoduo.chat.api.debug.a.d(String.valueOf(legoBuiltInM2TemplateEnum.getId()))).g(j.f9052a).g(k.f9053a).b();
        }
        return null;
    }
}
