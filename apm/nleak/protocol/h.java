package com.xunmeng.pinduoduo.apm.nleak.protocol;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    @SerializedName("eventTime")

    /* renamed from: a  reason: collision with root package name */
    private Long f6705a;
    @SerializedName("soName")
    private String b;
    @SerializedName("soMemUsage")
    private Long c;

    public h(Long l, String str, Long l2) {
        this.f6705a = l;
        this.b = str;
        this.c = l2;
    }
}
