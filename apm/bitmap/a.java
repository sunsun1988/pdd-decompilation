package com.xunmeng.pinduoduo.apm.bitmap;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    @SerializedName("start_ratio")

    /* renamed from: a  reason: collision with root package name */
    public double f6491a = 1.0d;
    @SerializedName("enable_native_alloc")
    public boolean b = false;
    @SerializedName("start_delay_time")
    public long c = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
    @SerializedName("monitor_interval_time")
    public long d = 5000;
}
