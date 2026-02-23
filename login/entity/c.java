package com.xunmeng.pinduoduo.login.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    @SerializedName("path_list")
    private List<String> c;
    @SerializedName("pattern_list")
    private List<String> d;

    public List<String> a() {
        if (this.c == null) {
            this.c = new ArrayList(0);
        }
        return this.c;
    }

    public List<String> b() {
        if (this.d == null) {
            this.d = new ArrayList(0);
        }
        return this.d;
    }
}
