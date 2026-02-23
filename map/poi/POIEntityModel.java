package com.xunmeng.pinduoduo.map.poi;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class POIEntityModel {
    @SerializedName("direction_desc")
    private String directionDesc;
    @SerializedName("distance")
    private long distance;
    @SerializedName("distance_desc")
    private String distanceDesc;
    @SerializedName("location")
    private LocationModel location;
    @SerializedName("poi_info")
    private PoiInfoModel poiInfo;

    public int hashCode() {
        return q.c(getPoiInfo(), getLocation(), Long.valueOf(getDistance()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof POIEntityModel)) {
            return false;
        }
        return q.a(getPoiInfo(), ((POIEntityModel) obj).getPoiInfo());
    }

    public void setDirectionDesc(String str) {
        this.directionDesc = str;
    }

    public void setDistance(long j) {
        this.distance = j;
    }

    public void setDistanceDesc(String str) {
        this.distanceDesc = str;
    }

    public void setLocation(LocationModel locationModel) {
        this.location = locationModel;
    }

    public void setPoiInfo(PoiInfoModel poiInfoModel) {
        this.poiInfo = poiInfoModel;
    }

    public String getDirectionDesc() {
        return this.directionDesc;
    }

    public long getDistance() {
        return this.distance;
    }

    public String getDistanceDesc() {
        return this.distanceDesc;
    }

    public LocationModel getLocation() {
        return this.location;
    }

    public PoiInfoModel getPoiInfo() {
        return this.poiInfo;
    }
}
