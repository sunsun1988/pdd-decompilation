package com.xunmeng.pinduoduo.an.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    @SerializedName("owner")

    /* renamed from: a  reason: collision with root package name */
    String f6421a;
    @SerializedName("snrCnt")
    int b;
    @SerializedName("accCnt")
    int c;
    @SerializedName("hit")
    int d;

    public static g i(String str) {
        return (g) JSONFormatUtils.fromJson(str, g.class);
    }

    public String toString() {
        return "{owner='" + this.f6421a + "', snrCnt=" + this.b + ", accCnt=" + this.c + ", hit=" + this.d + '}';
    }

    public String e() {
        return this.f6421a;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.d;
    }
}
