package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IconTag;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    @SerializedName("long_thumb_url")
    private String A;
    @SerializedName("hd_width")
    private int B;
    @SerializedName("hd_height")
    private int C;
    @SerializedName("mall_id")
    private String D;
    @SerializedName("tag_list")
    private List<Goods.TagEntity> E;
    @SerializedName("icon_list")
    private List<IconTag> F;
    @SerializedName("price_section")
    private b G;
    @SerializedName("watermark")
    private w H;
    @SerializedName("back_info")
    private JsonElement I;
    @SerializedName("p_rec")
    private JsonElement J;
    @SerializedName("near_group_list")

    /* renamed from: a  reason: collision with root package name */
    public List<a> f7392a;
    @SerializedName("goods_id")
    private String t;
    @SerializedName("goods_biz_type")
    private int u;
    @SerializedName("goods_name")
    private String v;
    @SerializedName("goods_url")
    private String w;
    @SerializedName("thumb_url")
    private String x;
    @SerializedName("mall_name")
    private String y;
    @SerializedName("hd_url")
    private String z;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {
        @SerializedName("price_prefix")
        private String d;
        @SerializedName("price")
        private long e;
        @SerializedName("price_suffix")
        private String f;
        @SerializedName("price_type")
        private int g;
        @SerializedName("price_info")
        private String h;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.e != bVar.e) {
                return false;
            }
            String str = this.d;
            if (str == null ? bVar.d != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, bVar.d)) {
                return false;
            }
            String str2 = this.f;
            String str3 = bVar.f;
            if (str2 != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str2, str3);
            }
            return str3 == null;
        }

        public int hashCode() {
            int i;
            String str = this.d;
            int i2 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            long j = this.e;
            int i3 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            String str2 = this.f;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            }
            return i3 + i2;
        }

        public String a() {
            return this.d;
        }

        public String b() {
            return this.f;
        }

        public long c() {
            return this.e;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.t;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str, cVar.t);
        }
        if (this.u != cVar.u) {
            return false;
        }
        if (str == null ? cVar.t != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, cVar.t)) {
            return false;
        }
        String str2 = this.v;
        if (str2 == null ? cVar.v != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, cVar.v)) {
            return false;
        }
        String str3 = this.w;
        if (str3 == null ? cVar.w != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, cVar.w)) {
            return false;
        }
        String str4 = this.x;
        if (str4 == null ? cVar.x != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, cVar.x)) {
            return false;
        }
        String str5 = this.D;
        if (str5 == null ? cVar.D != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str5, cVar.D)) {
            return false;
        }
        List<Goods.TagEntity> list = this.E;
        if (list == null ? cVar.E != null : !list.equals(cVar.E)) {
            return false;
        }
        b bVar = this.G;
        if (bVar == null ? cVar.G != null : !bVar.equals(cVar.G)) {
            return false;
        }
        JsonElement jsonElement = this.I;
        if (jsonElement == null ? cVar.I != null : !jsonElement.equals(cVar.I)) {
            return false;
        }
        JsonElement jsonElement2 = this.J;
        JsonElement jsonElement3 = cVar.J;
        if (jsonElement2 != null) {
            return jsonElement2.equals(jsonElement3);
        }
        return jsonElement3 == null;
    }

    public String d() {
        w wVar = this.H;
        if (wVar != null) {
            return wVar.a();
        }
        return com.pushsdk.a.d;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str = this.t;
        int i9 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i10 = ((i * 31) + this.u) * 31;
        String str2 = this.v;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i11 = (i10 + i2) * 31;
        String str3 = this.w;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i12 = (i11 + i3) * 31;
        String str4 = this.x;
        if (str4 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i4 = 0;
        }
        int i13 = (i12 + i4) * 31;
        String str5 = this.D;
        if (str5 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
        } else {
            i5 = 0;
        }
        int i14 = (i13 + i5) * 31;
        List<Goods.TagEntity> list = this.E;
        if (list != null) {
            i6 = list.hashCode();
        } else {
            i6 = 0;
        }
        int i15 = (i14 + i6) * 31;
        b bVar = this.G;
        if (bVar != null) {
            i7 = bVar.hashCode();
        } else {
            i7 = 0;
        }
        int i16 = (i15 + i7) * 31;
        JsonElement jsonElement = this.I;
        if (jsonElement != null) {
            i8 = com.xunmeng.pinduoduo.aop_defensor.l.q(jsonElement);
        } else {
            i8 = 0;
        }
        int i17 = (i16 + i8) * 31;
        JsonElement jsonElement2 = this.J;
        if (jsonElement2 != null) {
            i9 = com.xunmeng.pinduoduo.aop_defensor.l.q(jsonElement2);
        }
        return i17 + i9;
    }

    public void e(b bVar) {
        this.G = bVar;
    }

    public void f(List<Goods.TagEntity> list) {
        this.E = list;
    }

    public void g(JsonElement jsonElement) {
        this.I = jsonElement;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class a {
        @SerializedName("avatar")
        private String b;

        public String a() {
            return this.b;
        }
    }

    public List<IconTag> b() {
        return this.F;
    }

    public String c() {
        return this.y;
    }

    public b h() {
        return this.G;
    }

    public JsonElement i() {
        return this.J;
    }

    public String j() {
        return this.t;
    }

    public String k() {
        return this.v;
    }

    public String l() {
        return this.w;
    }

    public List<Goods.TagEntity> m() {
        return this.E;
    }

    public String n() {
        return this.x;
    }

    public JsonElement o() {
        return this.I;
    }

    public String p() {
        return this.z;
    }

    public String q() {
        return this.A;
    }

    public int r() {
        return this.B;
    }

    public int s() {
        return this.C;
    }
}
