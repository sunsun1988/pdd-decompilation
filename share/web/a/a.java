package com.xunmeng.pinduoduo.share.web.a;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("cipher")

    /* renamed from: a  reason: collision with root package name */
    public String f20791a;
    @SerializedName("image_url")
    public String b;
    @SerializedName("share_code")
    public String c;
    @SerializedName("open_type")
    public int d;
    @SerializedName("paste_type")
    public int e;

    public static a f(JSONObject jSONObject) {
        return (a) JSONFormatUtils.fromJson(jSONObject, a.class);
    }

    public String toString() {
        try {
            return new Gson().toJson(this);
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }
}
