package com.xunmeng.pinduoduo.basekit.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        public static String a(com.google.gson.g gVar, int i) {
            if (gVar != null && i >= 0 && i < gVar.f()) {
                return l.b(gVar.g(i));
            }
            return null;
        }

        public static JsonObject b(com.google.gson.g gVar, int i) {
            if (gVar != null && i >= 0 && i < gVar.f()) {
                return l.a(gVar.g(i));
            }
            return null;
        }
    }

    public static JsonObject a(JsonElement jsonElement) {
        if (jsonElement != null && jsonElement.isJsonObject()) {
            return jsonElement.getAsJsonObject();
        }
        return null;
    }

    public static String b(JsonElement jsonElement) {
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsString();
        }
        return jsonElement.toString();
    }

    public static boolean c(JsonElement jsonElement) {
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().c()) {
            return jsonElement.getAsBoolean();
        }
        return false;
    }

    public static long d(JsonElement jsonElement) {
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().d()) {
            return jsonElement.getAsLong();
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(b(jsonElement));
    }

    public static int e(JsonElement jsonElement) {
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().d()) {
            return jsonElement.getAsInt();
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(b(jsonElement));
    }

    public static com.google.gson.g f(JsonElement jsonElement) {
        if (jsonElement != null && jsonElement.isJsonArray()) {
            return jsonElement.getAsJsonArray();
        }
        return null;
    }

    public static JsonObject g(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return null;
        }
        return a(jsonObject.get(str));
    }

    public static JsonObject h(JsonElement jsonElement, String str) {
        if (jsonElement instanceof JsonObject) {
            return g((JsonObject) jsonElement, str);
        }
        return null;
    }

    public static String i(JsonElement jsonElement, String str) {
        if (jsonElement instanceof JsonObject) {
            return j((JsonObject) jsonElement, str);
        }
        return null;
    }

    public static String j(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return null;
        }
        return b(jsonObject.get(str));
    }

    public static com.google.gson.g k(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return null;
        }
        return f(jsonObject.get(str));
    }

    public static com.google.gson.g l(JsonElement jsonElement, String str) {
        if (jsonElement instanceof JsonObject) {
            return k((JsonObject) jsonElement, str);
        }
        return null;
    }

    public static boolean m(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return false;
        }
        return c(jsonObject.get(str));
    }

    public static boolean n(JsonElement jsonElement, String str) {
        if (jsonElement instanceof JsonObject) {
            return m((JsonObject) jsonElement, str);
        }
        return false;
    }

    public static long o(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return 0L;
        }
        return d(jsonObject.get(str));
    }

    public static long p(JsonElement jsonElement, String str) {
        if (jsonElement instanceof JsonObject) {
            return o((JsonObject) jsonElement, str);
        }
        return 0L;
    }

    public static int q(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return 0;
        }
        return e(jsonObject.get(str));
    }

    public static int r(JsonElement jsonElement, String str) {
        if (jsonElement instanceof JsonObject) {
            return q((JsonObject) jsonElement, str);
        }
        return 0;
    }

    public static boolean s(JsonElement jsonElement, String str, boolean z) {
        if (jsonElement instanceof JsonObject) {
            return t((JsonObject) jsonElement, str, z);
        }
        return z;
    }

    public static boolean t(JsonObject jsonObject, String str, boolean z) {
        if (jsonObject != null) {
            return u(jsonObject.get(str), z);
        }
        return z;
    }

    public static boolean u(JsonElement jsonElement, boolean z) {
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().c()) {
            return jsonElement.getAsBoolean();
        }
        return z;
    }
}
