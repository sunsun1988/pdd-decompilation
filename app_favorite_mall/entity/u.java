package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class u {
    @SerializedName("activity_sn")
    private String C;
    @SerializedName("gray_red_packet")
    private boolean D;
    @SerializedName("open_window")
    private boolean E;
    @SerializedName("red_packet_title")
    private String F;
    @SerializedName("link_url")
    private String G;
    @SerializedName("note")
    private String H;
    @SerializedName("un_follow_title")
    private String I;
    @SerializedName("follow_title")
    private String J;
    @SerializedName("sub_title")
    private String K;
    @SerializedName("sub_icon")
    private String L;
    private transient boolean M;
    private transient boolean N;
    private transient String O;
    private a P;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("footer_content")
        private String m;
        @SerializedName("footer_desc")
        private String n;
        @SerializedName("avatars")
        private List<String> o;
        @SerializedName("all_avatar_count")
        private int p;
        @SerializedName("max_show_avatar_count")
        private int q;
        @SerializedName("user_info_list")
        private List<r> r;

        public List<r> a() {
            if (this.r == null) {
                this.r = Collections.EMPTY_LIST;
            }
            return this.r;
        }

        public void b(List<r> list) {
            this.r = list;
        }

        public void d(String str) {
            this.n = str;
        }

        public void f(String str) {
            this.m = str;
        }

        public void h(List<String> list) {
            this.o = list;
        }

        public void j(int i) {
            this.p = i;
        }

        public void l(int i) {
            this.q = i;
        }

        public String c() {
            return this.n;
        }

        public String e() {
            return this.m;
        }

        public List<String> g() {
            return this.o;
        }

        public int i() {
            return this.p;
        }

        public int k() {
            return this.q;
        }
    }

    public void B(String str) {
        this.H = str;
    }

    public void b(String str) {
        this.I = str;
    }

    public void d(String str) {
        this.J = str;
    }

    public void f(String str) {
        this.K = str;
    }

    public void h(String str) {
        this.L = str;
    }

    public void j(boolean z) {
        this.M = z;
    }

    public void l(boolean z) {
        this.N = z;
    }

    public void n(String str) {
        this.O = str;
    }

    public void p(String str) {
        this.C = str;
    }

    public void r(boolean z) {
        this.D = z;
    }

    public void t(boolean z) {
        this.E = z;
    }

    public void v(String str) {
        this.F = str;
    }

    public void x(String str) {
        this.G = str;
    }

    public void z(a aVar) {
        this.P = aVar;
    }

    public String A() {
        return this.H;
    }

    public String a() {
        return this.I;
    }

    public String c() {
        return this.J;
    }

    public String e() {
        return this.K;
    }

    public String g() {
        return this.L;
    }

    public boolean i() {
        return this.M;
    }

    public boolean k() {
        return this.N;
    }

    public String m() {
        return this.O;
    }

    public String o() {
        return this.C;
    }

    public boolean q() {
        return this.D;
    }

    public boolean s() {
        return this.E;
    }

    public String u() {
        return this.F;
    }

    public String w() {
        return this.G;
    }

    public a y() {
        return this.P;
    }
}
