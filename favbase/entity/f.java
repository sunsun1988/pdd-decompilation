package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    @SerializedName("bg_color")
    public String b;
    @SerializedName("border")
    public int c;
    @SerializedName("width")
    public int d;
    @SerializedName("height")
    public int e;
    @SerializedName("end_time")
    public long g;
    @SerializedName("color")
    public String h;
    @SerializedName("font")
    public int i;
    @SerializedName("bold")
    public int j;
    @SerializedName("flex_shrink")
    public int k;
    @SerializedName("text_overflow")
    public String l;
    @SerializedName("radius")
    public int m;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String n;
    @SerializedName("prefix")
    public a o;
    @SerializedName("suffix")
    public a p;
    @SerializedName("need_hide")
    private int s;
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    public int f15062a = -1;
    @SerializedName("txt")
    public String f = com.pushsdk.a.d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("txt")

        /* renamed from: a  reason: collision with root package name */
        public String f15063a;
        @SerializedName("color")
        public String b;
        @SerializedName("font")
        public int c;
    }

    public boolean q() {
        if (this.s == 1) {
            return true;
        }
        return false;
    }

    public String r() {
        return null;
    }
}
