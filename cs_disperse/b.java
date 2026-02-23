package com.xunmeng.pinduoduo.cs_disperse;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    @SerializedName("time_list")

    /* renamed from: a  reason: collision with root package name */
    List<a> f13874a;
    @SerializedName("step_time_list")
    List<C0602b> b;
    @SerializedName("enable_ab_key")
    String c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    static class a {
        @SerializedName("time")

        /* renamed from: a  reason: collision with root package name */
        String f13875a;
        @SerializedName("interval_in_sec")
        int b;
        @SerializedName("ratio")
        int c;
        @SerializedName("delay_in_sec")
        int d;
        @SerializedName("duration_in_sec")
        int e;

        a() {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.cs_disperse.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    static class C0602b {
        @SerializedName("start_time")

        /* renamed from: a  reason: collision with root package name */
        String f13876a;
        @SerializedName("end_time")
        String b;
        @SerializedName("step_time_in_sec")
        int c;
        @SerializedName("interval_in_sec")
        int d;
        @SerializedName("ratio")
        int e;
        @SerializedName("delay_in_sec")
        int f;
        @SerializedName("duration_in_sec")
        int g;

        C0602b() {
        }
    }

    b() {
    }
}
