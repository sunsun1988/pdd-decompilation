package com.xunmeng.pinduoduo.app_badge.a;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.google.gson.g;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static final Gson f = com.xunmeng.pinduoduo.arch.foundation.c.c().g().b().get();

    public static <T> T a(String str, Class<T> cls) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                return (T) f.fromJson(str, (Class<Object>) cls);
            } catch (JsonSyntaxException e) {
                h(e);
                return (T) g(cls);
            }
        }
        return null;
    }

    public static <T> T b(JsonElement jsonElement, Class<T> cls) {
        if (cls != null && jsonElement != null) {
            try {
                return (T) f.fromJson(jsonElement, (Class<Object>) cls);
            } catch (JsonSyntaxException e) {
                h(e);
                return (T) g(cls);
            }
        }
        return null;
    }

    public static String c(Object obj) {
        try {
            return f.toJson(obj);
        } catch (Exception e) {
            h(e);
            return com.pushsdk.a.d;
        }
    }

    public static <T> List<T> e(g gVar, Class<T> cls) {
        ArrayList arrayList = new ArrayList(0);
        if (gVar != null && gVar.f() > 0) {
            int f2 = gVar.f();
            for (int i = 0; i < f2; i++) {
                Object b = b(gVar.g(i), cls);
                if (b != null) {
                    arrayList.add(b);
                }
            }
        }
        return arrayList;
    }

    private static <T> T g(Class<T> cls) {
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                h(e);
            } catch (InstantiationException e2) {
                h(e2);
            }
        }
        return null;
    }

    public static <T> List<T> d(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList(0);
        }
        try {
            return e((g) a(str, g.class), cls);
        } catch (Exception e) {
            PLog.logE("PDD.BadgeManagerV2.GsonUtil", Log.getStackTraceString(e), "0");
            return new ArrayList(0);
        }
    }

    private static void h(Throwable th) {
        Logger.logE("GsonUtil", Log.getStackTraceString(th), "0");
    }
}
