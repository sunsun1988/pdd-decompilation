package com.xunmeng.pinduoduo.aop_defensor;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {
    public static JSONObject a(String str) throws JSONException {
        return new JSONObject(b(str));
    }

    public static String b(String str) {
        if (str == null) {
            com.xunmeng.pinduoduo.aop_defensor.report.a.a(110, "new JSONObject(String) throw NullPointerException", new NullPointerException("new JSONObject(String) throw NullPointerException"));
            return "{}";
        }
        return str;
    }

    public static JSONArray c(String str) throws JSONException {
        return new JSONArray(d(str));
    }

    private static String d(String str) {
        if (str == null) {
            com.xunmeng.pinduoduo.aop_defensor.report.a.a(110, "new JsonArray(String) throw NullPointerException", new NullPointerException("new JsonArray(String) throw NullPointerException"));
            return "[]";
        }
        return str;
    }
}
