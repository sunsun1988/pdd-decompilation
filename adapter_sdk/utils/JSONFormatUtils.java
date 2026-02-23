package com.xunmeng.pinduoduo.adapter_sdk.utils;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class JSONFormatUtils {
    public static <T> List<T> fromEmbeddedList(String str, String str2, Type type) throws Throwable {
        return com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.a(str, str2, type);
    }

    public static <T> T fromJson(JsonElement jsonElement, Class<T> cls) {
        return (T) com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson(jsonElement, cls);
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson(str, cls);
    }

    public static <T> T fromJson(JSONObject jSONObject, Class<T> cls) {
        return (T) com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson(jSONObject, cls);
    }

    public static <T> List<T> fromJson2List(String str, Class<T> cls) {
        return com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson2List(str, cls);
    }

    public static Gson getGson() {
        return com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.getGson();
    }

    public static <T> T json2Map(String str, TypeToken<T> typeToken) {
        return (T) com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.c(str, typeToken);
    }

    public static <T> T json2Map(JSONObject jSONObject, TypeToken<T> typeToken) {
        return (T) com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.b(jSONObject, typeToken);
    }

    public static HashMap<String, String> json2Map(JSONObject jSONObject) {
        return com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.json2Map(jSONObject);
    }

    public static JSONArray jsonElementToJSONArray(JsonElement jsonElement) {
        return com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.d(jsonElement);
    }

    public static JSONObject jsonElementToJSONObject(JsonElement jsonElement) {
        return com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.jsonElementToJSONObject(jsonElement);
    }

    public static String toJson(Object obj) {
        return com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.toJson(obj);
    }
}
