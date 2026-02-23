package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    @SerializedName("section_title")
    private String g;
    @SerializedName("section_navi_url")
    private String h;
    @SerializedName("section_navi_text")
    private String i;
    @SerializedName("list")
    private List<c> j;
    private transient boolean k;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.g;
        if (str == null ? dVar.g != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, dVar.g)) {
            return false;
        }
        String str2 = this.h;
        if (str2 == null ? dVar.h != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, dVar.h)) {
            return false;
        }
        String str3 = this.i;
        if (str3 == null ? dVar.i != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, dVar.i)) {
            return false;
        }
        List<c> list = this.j;
        List<c> list2 = dVar.j;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        String str = this.g;
        int i4 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i5 = i * 31;
        String str2 = this.h;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.i;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i7 = (i6 + i3) * 31;
        List<c> list = this.j;
        if (list != null) {
            i4 = list.hashCode();
        }
        return i7 + i4;
    }

    public void b(boolean z) {
        this.k = z;
    }

    public boolean a() {
        return this.k;
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.i;
    }

    public List<c> f() {
        return this.j;
    }
}
