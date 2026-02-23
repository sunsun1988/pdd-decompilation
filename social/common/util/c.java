package com.xunmeng.pinduoduo.social.common.util;

import android.graphics.Color;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static boolean b(JsonElement jsonElement) {
        boolean z;
        boolean z2;
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && jsonElement.isJsonPrimitive()) {
            com.google.gson.l asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (a(asJsonPrimitive) || (asJsonPrimitive.e() && TextUtils.isEmpty(asJsonPrimitive.getAsString()))) {
                z2 = true;
                return !z || z2;
            }
        }
        z2 = false;
        if (z) {
        }
    }

    public static String e(JsonObject jsonObject, String str) {
        return f(jsonObject, str, null);
    }

    public static int g(JsonObject jsonObject, String str) {
        return h(jsonObject, str, 0);
    }

    public static boolean i(JsonObject jsonObject, String str) {
        return j(jsonObject, str, false);
    }

    public static boolean a(com.google.gson.l lVar) {
        if (lVar != null && !lVar.isJsonNull()) {
            return false;
        }
        return true;
    }

    public static boolean c(JsonObject jsonObject) {
        if (jsonObject != null && !jsonObject.isJsonNull()) {
            return false;
        }
        return true;
    }

    public static int m(String str, int i) {
        if (str != null && !TextUtils.isEmpty(str)) {
            try {
                return Color.parseColor(str);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return i;
            }
        }
        return i;
    }

    public static boolean d(JsonObject jsonObject, String str) {
        if (!c(jsonObject) && str != null && !TextUtils.isEmpty(str) && !b(jsonObject.get(str))) {
            return false;
        }
        return true;
    }

    public static String f(JsonObject jsonObject, String str, String str2) {
        if (!d(jsonObject, str)) {
            return jsonObject.get(str).getAsString();
        }
        return str2;
    }

    public static int h(JsonObject jsonObject, String str, int i) {
        if (!d(jsonObject, str)) {
            return jsonObject.get(str).getAsInt();
        }
        return i;
    }

    public static boolean j(JsonObject jsonObject, String str, boolean z) {
        if (!d(jsonObject, str)) {
            return jsonObject.get(str).getAsBoolean();
        }
        return z;
    }

    public static JsonObject k(JsonObject jsonObject, String str) {
        if (d(jsonObject, str)) {
            return null;
        }
        return jsonObject.getAsJsonObject(str);
    }

    public static com.google.gson.g l(JsonObject jsonObject, String str) {
        if (d(jsonObject, str)) {
            return null;
        }
        return jsonObject.getAsJsonArray(str);
    }

    public static JSONObject n(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (!jSONObject2.has(next)) {
                jSONObject2.put(next, obj);
            } else if (obj instanceof JSONObject) {
                n((JSONObject) obj, jSONObject2.getJSONObject(next));
            } else {
                jSONObject2.put(next, obj);
            }
        }
        return jSONObject2;
    }
}
