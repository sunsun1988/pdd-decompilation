package com.xunmeng.pinduoduo.share.web;

import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f20800a;

    public String e(String str) {
        return d(str, null);
    }

    public int g(String str) {
        return f(str, 0);
    }

    public JSONObject b(String str) {
        JSONObject jSONObject = this.f20800a;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optJSONObject(str);
    }

    public JSONArray c(String str) {
        JSONObject jSONObject = this.f20800a;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optJSONArray(str);
    }

    public String d(String str, String str2) {
        JSONObject jSONObject = this.f20800a;
        if (jSONObject != null) {
            return jSONObject.optString(str, str2);
        }
        return str2;
    }

    public int f(String str, int i) {
        JSONObject jSONObject = this.f20800a;
        if (jSONObject != null) {
            return jSONObject.optInt(str, i);
        }
        return i;
    }

    public boolean h(String str, boolean z) {
        JSONObject jSONObject = this.f20800a;
        if (jSONObject != null) {
            return jSONObject.optBoolean(str, z);
        }
        return z;
    }

    public String toString() {
        JSONObject jSONObject = this.f20800a;
        if (jSONObject == null) {
            return com.pushsdk.a.d;
        }
        return jSONObject.toString();
    }

    public t(JSONObject jSONObject) {
        this.f20800a = jSONObject;
    }
}
