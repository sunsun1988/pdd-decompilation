package com.xunmeng.pinduoduo.pay_core.channel;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("front_env")

    /* renamed from: a  reason: collision with root package name */
    public String f18893a;
    @SerializedName("amount")
    public long b;
    @SerializedName("duoduo_additional")
    private Map<String, String> d;

    public void c(Map<String, String> map) {
        this.d = map;
    }
}
