package com.xunmeng.pinduoduo.an.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    @SerializedName("name")

    /* renamed from: a  reason: collision with root package name */
    String f6419a;
    @SerializedName("total")
    long b;
    @SerializedName("count")
    int c;

    public static c d(String str) {
        return (c) JSONFormatUtils.fromJson(str, c.class);
    }

    public String toString() {
        return "{name='" + this.f6419a + "', total=" + this.b + ", count=" + this.c + '}';
    }

    public c(String str) {
        this.f6419a = str;
    }

    public String e() {
        return this.f6419a;
    }

    public long f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }
}
