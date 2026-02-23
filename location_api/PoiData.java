package com.xunmeng.pinduoduo.location_api;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PoiData {
    private String address;
    private String city;
    @SerializedName("city_id")
    private int cityId;
    private String district;
    @SerializedName("district_id")
    private int ditrictId;
    @SerializedName("outer_poi_id")
    private String outerPoiId;
    @SerializedName("poi_id")
    private String poiId;
    @SerializedName("poi_ticket")
    private String poiTicket;
    private String province;
    @SerializedName("province_id")
    private int provinceId;
    @SerializedName("thumb_address")
    private String thumbAddress;
    private String title;

    public void setOuterPoiId(String str) {
        this.outerPoiId = str;
    }

    public void setPoiId(String str) {
        this.poiId = str;
    }

    public String getAddress() {
        return this.address;
    }

    public String getCity() {
        return this.city;
    }

    public int getCityId() {
        return this.cityId;
    }

    public String getDistrict() {
        return this.district;
    }

    public int getDitrictId() {
        return this.ditrictId;
    }

    public String getOuterPoiId() {
        return this.outerPoiId;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public String getPoiTicket() {
        return this.poiTicket;
    }

    public String getProvince() {
        return this.province;
    }

    public int getProvinceId() {
        return this.provinceId;
    }

    public String getThumbAddress() {
        return this.thumbAddress;
    }

    public String getTitle() {
        return this.title;
    }
}
