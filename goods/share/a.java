package com.xunmeng.pinduoduo.goods.share;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("prefix")

    /* renamed from: a  reason: collision with root package name */
    public String f16165a;
    @SerializedName("price")
    public String b;
    @SerializedName("linePrice")
    public String c;
    @SerializedName("suffix")
    public String d;
    @SerializedName("promotionText")
    public String e;
    @SerializedName("openGroupText")
    public String f;
    @SerializedName("priceTag")
    public b g;
    @SerializedName("color")
    public int h;
    @SerializedName("descColor")
    public int i;
    @SerializedName("richPrefix")
    private List<s> l;
    @SerializedName("richPrice")
    private List<s> m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.share.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0674a {

        /* renamed from: a  reason: collision with root package name */
        public String f16166a;
        public List<s> b;
        public String c;
        public List<s> d;
        public String e;
        public String f;
        public String g;
        public String h;
        public b i;
        public int j;
        public int k;

        public static C0674a l() {
            return new C0674a();
        }

        public C0674a u(String str, String str2, int i, String str3, int i2) {
            this.i = new b(str, str2, i, str3, i2);
            return this;
        }

        public a x() {
            return new a(this);
        }

        public C0674a m(String str) {
            this.f16166a = str;
            return this;
        }

        public C0674a n(List<s> list) {
            this.b = list;
            return this;
        }

        public C0674a o(String str) {
            this.c = str;
            return this;
        }

        public C0674a p(List<s> list) {
            this.d = list;
            return this;
        }

        public C0674a q(String str) {
            this.e = str;
            return this;
        }

        public C0674a r(String str) {
            this.f = str;
            return this;
        }

        public C0674a s(String str) {
            this.g = str;
            return this;
        }

        public C0674a t(String str) {
            this.h = str;
            return this;
        }

        public C0674a v(int i) {
            this.j = i;
            return this;
        }

        public C0674a w(int i) {
            this.k = i;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("prefixText")

        /* renamed from: a  reason: collision with root package name */
        public String f16167a;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        public String b;
        @SerializedName("clickUrl")
        public String c;
        @SerializedName("color")
        public int d;
        @SerializedName("empty")
        public boolean e;
        @SerializedName("hiddenArrow")
        private int g;

        public boolean f() {
            if (this.g == 1) {
                return true;
            }
            return false;
        }

        public b(String str, String str2, int i, String str3, int i2) {
            this.f16167a = str;
            this.b = str2;
            this.d = i;
            this.c = str3;
            this.g = i2;
            this.e = TextUtils.isEmpty(str2);
        }
    }

    private a(C0674a c0674a) {
        this.f16165a = c0674a.f16166a;
        this.l = c0674a.b;
        this.b = c0674a.c;
        this.m = c0674a.d;
        this.d = c0674a.f;
        this.c = c0674a.e;
        this.e = c0674a.g;
        this.f = c0674a.h;
        this.g = c0674a.i;
        this.h = c0674a.j;
        this.i = c0674a.k;
    }

    public List<s> j() {
        return this.l;
    }

    public List<s> k() {
        return this.m;
    }
}
