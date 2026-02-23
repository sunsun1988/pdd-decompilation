package com.xunmeng.pinduoduo.apm.common.utils;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final Gson f6563a = new Gson();
    private static final Gson j = new com.google.gson.e().b().i();

    public static <T> T d(String str, Class<T> cls) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                T t = (T) f6563a.fromJson(str, (Class<Object>) cls);
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                if (elapsedRealtime2 > 50 && Looper.getMainLooper() == Looper.myLooper()) {
                    com.xunmeng.pinduoduo.apm.common.b.g("Papm.JSONFormatUtils", str + " fromJson consume " + elapsedRealtime2);
                }
                return t;
            } catch (JsonSyntaxException e) {
                k(e);
                try {
                    return cls.newInstance();
                } catch (IllegalAccessException e2) {
                    k(e2);
                    return null;
                } catch (InstantiationException e3) {
                    k(e3);
                }
            } catch (Throwable th) {
                k(th);
                return null;
            }
        }
        return null;
    }

    public static <T> T e(JsonElement jsonElement, Class<T> cls) {
        if (cls != null && jsonElement != null) {
            try {
                return (T) f6563a.fromJson(jsonElement, (Class<Object>) cls);
            } catch (JsonSyntaxException e) {
                k(e);
                try {
                    return cls.newInstance();
                } catch (IllegalAccessException e2) {
                    k(e2);
                    return null;
                } catch (InstantiationException e3) {
                    k(e3);
                }
            } catch (Throwable th) {
                k(th);
                return null;
            }
        }
        return null;
    }

    public static HashMap<String, String> b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return (HashMap) h(jSONObject, new TypeToken<HashMap<String, String>>() { // from class: com.xunmeng.pinduoduo.apm.common.utils.JSONFormatUtils$1
            });
        }
        return null;
    }

    public static <T> T c(JSONObject jSONObject, Class<T> cls) {
        if (cls != null && jSONObject != null) {
            return (T) d(jSONObject.toString(), cls);
        }
        return null;
    }

    public static String f(Object obj) {
        try {
            return f6563a.toJson(obj);
        } catch (Throwable th) {
            k(th);
            return com.pushsdk.a.d;
        }
    }

    public static <T> List<T> g(String str, Class<T> cls) {
        com.google.gson.g gVar;
        ArrayList arrayList = new ArrayList(0);
        if (!TextUtils.isEmpty(str) && (gVar = (com.google.gson.g) d(str, com.google.gson.g.class)) != null && gVar.f() > 0) {
            int f = gVar.f();
            for (int i = 0; i < f; i++) {
                Object e = e(gVar.g(i), cls);
                if (e != null) {
                    arrayList.add(e);
                }
            }
        }
        return arrayList;
    }

    public static <T> T h(JSONObject jSONObject, TypeToken<T> typeToken) {
        if (jSONObject != null) {
            return (T) i(jSONObject.toString(), typeToken);
        }
        return null;
    }

    public static <T> T i(String str, TypeToken<T> typeToken) {
        if (str != null) {
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                T t = (T) j.fromJson(str, typeToken.getType());
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                if (elapsedRealtime2 > 50 && Looper.getMainLooper() == Looper.myLooper()) {
                    com.xunmeng.pinduoduo.apm.common.b.g("Papm.JSONFormatUtils", str + " json2Map consume " + elapsedRealtime2);
                }
                return t;
            } catch (Throwable th) {
                k(th);
                return null;
            }
        }
        return null;
    }

    private static void k(Throwable th) {
        com.xunmeng.pinduoduo.apm.common.b.g("Papm.JSONFormatUtils", Log.getStackTraceString(th));
    }
}
