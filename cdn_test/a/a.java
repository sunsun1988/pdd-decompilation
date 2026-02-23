package com.xunmeng.pinduoduo.cdn_test.a;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.k;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    @SerializedName("ticket")

    /* renamed from: a  reason: collision with root package name */
    public String f8941a;
    @SerializedName("result")
    public JsonObject b;

    public a(String str, String str2) {
        this.f8941a = str;
        this.b = new JsonObject();
        try {
            this.b = new k().a(str2).getAsJsonObject();
        } catch (Exception unused) {
        }
    }
}
