package com.xunmeng.pinduoduo.sku.m;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    @SerializedName("mall_id")

    /* renamed from: a  reason: collision with root package name */
    public String f20945a;
    @SerializedName("store_id")
    public String b;
    @SerializedName("distance")
    public String c;
    @SerializedName("store_name")
    public String d;
    @SerializedName("store_address")
    public String e;
    @SerializedName("province_id")
    public String f;
    @SerializedName("city_id")
    public String g;
    @SerializedName("district_id")
    public String h;
    @SerializedName("fee")
    public long i;
    @SerializedName("srv_type")
    public int j;
    @SerializedName("selected")
    public boolean k;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return TextUtils.equals(this.f20945a, iVar.f20945a) && TextUtils.equals(this.b, iVar.b) && TextUtils.equals(this.d, iVar.d) && TextUtils.equals(this.e, iVar.e) && TextUtils.equals(this.f, iVar.f) && TextUtils.equals(this.g, iVar.g) && TextUtils.equals(this.h, iVar.h);
    }

    public int hashCode() {
        int i;
        String str = this.b;
        int i2 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.f20945a;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        }
        return i3 + i2;
    }

    public String toString() {
        return "SkuMallStoreInfo{mallId='" + this.f20945a + "', storeId='" + this.b + "', distance='" + this.c + "', mallName='" + this.d + "', storeAddress='" + this.e + "', province='" + this.f + "', city='" + this.g + "', district='" + this.h + "', selected=" + this.k + '}';
    }
}
