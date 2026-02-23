package com.xunmeng.pinduoduo.address.lbs;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class Poi implements Serializable {
    private static final long serialVersionUID = -8391946744219451344L;
    private String address;
    private String city;
    private String city_id;
    private String district;
    private String district_id;
    private String province;
    private String province_id;
    private String thumb_address;
    private String title;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Poi)) {
            return false;
        }
        Poi poi = (Poi) obj;
        String str = this.title;
        if (str == null ? poi.title != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, poi.title)) {
            return false;
        }
        String str2 = this.address;
        if (str2 == null ? poi.address != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, poi.address)) {
            return false;
        }
        String str3 = this.province;
        if (str3 == null ? poi.province != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, poi.province)) {
            return false;
        }
        String str4 = this.city;
        if (str4 == null ? poi.city != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, poi.city)) {
            return false;
        }
        String str5 = this.district;
        if (str5 == null ? poi.district != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str5, poi.district)) {
            return false;
        }
        String str6 = this.province_id;
        if (str6 == null ? poi.province_id != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str6, poi.province_id)) {
            return false;
        }
        String str7 = this.city_id;
        if (str7 == null ? poi.city_id != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str7, poi.city_id)) {
            return false;
        }
        String str8 = this.district_id;
        if (str8 == null ? poi.district_id != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str8, poi.district_id)) {
            return false;
        }
        String str9 = this.thumb_address;
        String str10 = poi.thumb_address;
        if (str9 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str9, str10);
        }
        return str10 == null;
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
        String str = this.title;
        int i9 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i10 = i * 31;
        String str2 = this.address;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i11 = (i10 + i2) * 31;
        String str3 = this.province;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i12 = (i11 + i3) * 31;
        String str4 = this.city;
        if (str4 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i4 = 0;
        }
        int i13 = (i12 + i4) * 31;
        String str5 = this.district;
        if (str5 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
        } else {
            i5 = 0;
        }
        int i14 = (i13 + i5) * 31;
        String str6 = this.province_id;
        if (str6 != null) {
            i6 = com.xunmeng.pinduoduo.aop_defensor.l.i(str6);
        } else {
            i6 = 0;
        }
        int i15 = (i14 + i6) * 31;
        String str7 = this.city_id;
        if (str7 != null) {
            i7 = com.xunmeng.pinduoduo.aop_defensor.l.i(str7);
        } else {
            i7 = 0;
        }
        int i16 = (i15 + i7) * 31;
        String str8 = this.district_id;
        if (str8 != null) {
            i8 = com.xunmeng.pinduoduo.aop_defensor.l.i(str8);
        } else {
            i8 = 0;
        }
        int i17 = (i16 + i8) * 31;
        String str9 = this.thumb_address;
        if (str9 != null) {
            i9 = com.xunmeng.pinduoduo.aop_defensor.l.i(str9);
        }
        return i17 + i9;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setCity_id(String str) {
        this.city_id = str;
    }

    public void setDistrict(String str) {
        this.district = str;
    }

    public void setDistrict_id(String str) {
        this.district_id = str;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public void setProvince_id(String str) {
        this.province_id = str;
    }

    public void setThumb_address(String str) {
        this.thumb_address = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getAddress() {
        return this.address;
    }

    public String getCity() {
        return this.city;
    }

    public String getCity_id() {
        return this.city_id;
    }

    public String getDistrict() {
        return this.district;
    }

    public String getDistrict_id() {
        return this.district_id;
    }

    public String getProvince() {
        return this.province;
    }

    public String getProvince_id() {
        return this.province_id;
    }

    public String getThumb_address() {
        return this.thumb_address;
    }

    public String getTitle() {
        return this.title;
    }
}
