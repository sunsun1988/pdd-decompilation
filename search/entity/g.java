package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    @SerializedName("position")
    private int f;
    @SerializedName("bg_color")
    private String g;
    @SerializedName("rcmd_query_list")
    private List<l> h;
    @SerializedName("link")
    private String i;
    @SerializedName("display_items")
    private List<a> j;
    @SerializedName("type")
    private int k;
    @SerializedName("track_info")
    private b l;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("display_type")
        private int e;
        @SerializedName("font_color")
        private String f;
        @SerializedName("font_size")
        private int g;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String h;

        public String d() {
            String str = this.h;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public int a() {
            return this.e;
        }

        public String b() {
            return this.f;
        }

        public int c() {
            return this.g;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("q_opt")
        private int e;
        @SerializedName("qc_level")
        private int f;
        @SerializedName("requery")
        private String g;

        public int d() {
            int i = this.f;
            if (i == 1 && this.e == 0) {
                return 16;
            }
            if (i == 2) {
                return 32;
            }
            if (i == 0 && this.e == 1) {
                return 1;
            }
            return 0;
        }

        public int a() {
            return this.e;
        }

        public int b() {
            return this.f;
        }

        public String c() {
            return this.g;
        }
    }

    public List<a> a() {
        List<a> list = this.j;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public List<l> d() {
        List<l> list = this.h;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public int b() {
        return this.f;
    }

    public String c() {
        return this.g;
    }

    public b e() {
        return this.l;
    }
}
