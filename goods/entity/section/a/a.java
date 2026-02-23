package com.xunmeng.pinduoduo.goods.entity.section.a;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("show_type")

    /* renamed from: a  reason: collision with root package name */
    public int f15831a;
    @SerializedName("close_options")
    public int b;
    @SerializedName("display_time")
    public long c;
    @SerializedName("limit_type")
    public int d;
    @SerializedName("cover_options")
    public int e;
    @SerializedName("dismiss_trigger_refresh")
    public boolean f;
    @SerializedName("bottom_margin")
    public int g;
    @SerializedName("limit_scale")
    private int m;

    public boolean h() {
        if (this.m == 1) {
            return true;
        }
        return false;
    }

    public boolean i(int i) {
        if (this.f15831a == i) {
            return true;
        }
        return false;
    }

    public boolean j(int i) {
        if ((i & this.b) > 0) {
            return true;
        }
        return false;
    }

    public boolean k(int i) {
        if (this.d == i) {
            return true;
        }
        return false;
    }

    public boolean l(int i) {
        if ((i & this.e) > 0) {
            return true;
        }
        return false;
    }
}
