package com.xunmeng.pinduoduo.common_upgrade.upgrade.bean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    @SerializedName("patchVersion")
    private long d;
    @SerializedName("reportActionRecord")
    private List<Integer> e = new ArrayList();

    public long a() {
        return this.d;
    }

    public List<Integer> c() {
        return this.e;
    }

    public void b(long j) {
        this.d = j;
    }
}
