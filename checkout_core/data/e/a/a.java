package com.xunmeng.pinduoduo.checkout_core.data.e.a;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("pay")
    private List<String> d;
    @SerializedName("prom")
    private List<String> e;
    @SerializedName("fulf")
    private List<String> f;
    @SerializedName("morgan")
    private List<String> g;

    public void a(List<String> list) {
        this.d = list;
    }

    public void b(List<String> list) {
        this.e = list;
    }

    public void c(List<String> list) {
        this.f = list;
    }
}
