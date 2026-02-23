package com.xunmeng.pinduoduo.apm.message;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    @SerializedName("cpu_usage")

    /* renamed from: a  reason: collision with root package name */
    public long f6688a;
    @SerializedName(GestureAction.ACTION_START)
    public long b;
    @SerializedName(GestureAction.ACTION_END)
    public long c;

    public a(long j, long j2, long j3) {
        this.b = j;
        this.c = j2;
        this.f6688a = j3;
    }
}
