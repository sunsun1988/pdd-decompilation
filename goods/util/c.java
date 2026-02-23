package com.xunmeng.pinduoduo.goods.util;

import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static <T> T a(Object obj, Class<T> cls) {
        if (obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (Exception e) {
            Logger.logE("ClassHelper", "e =" + e, "0");
            a.d(a.f16196a, "init data is error", Arrays.toString(Thread.currentThread().getStackTrace()));
            return null;
        }
    }

    public static <T> List<T> b(JsonElement jsonElement, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            if (!jsonElement.isJsonArray()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Fr", "0");
                return arrayList;
            }
            com.google.gson.g asJsonArray = jsonElement.getAsJsonArray();
            if (asJsonArray != null && asJsonArray.f() != 0) {
                int f = asJsonArray.f();
                for (int i = 0; i < f; i++) {
                    Object fromJson = JSONFormatUtils.fromJson(asJsonArray.g(i), cls);
                    if (fromJson != null) {
                        arrayList.add(fromJson);
                    }
                }
                return arrayList;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073FQ", "0");
            return arrayList;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Fl", "0");
        return arrayList;
    }
}
