package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.mall.entity.aq;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {
    @SerializedName("cell_title")

    /* renamed from: a  reason: collision with root package name */
    public String f17611a;
    @SerializedName("cell_detail_list")
    public List<a> b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("detail_type")

        /* renamed from: a  reason: collision with root package name */
        public int f17612a;
        @SerializedName("identifier")
        public String b;
        @SerializedName("copy_writing")
        public String c;
        @SerializedName("background_color")
        public String d;
        @SerializedName("script_color")
        public String e;
        @SerializedName("transparent_degree")
        public String f;

        public aq.a g() {
            String str = this.c;
            if (str == null) {
                return null;
            }
            return new aq.a(this.f17612a, str, this.d, this.e, this.f);
        }
    }
}
