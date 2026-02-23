package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NeighborGroup {
    @SerializedName("neighbor_data")
    private LeibnizResponse data;
    @SerializedName("neighbor_status")
    private int neighborStatus = 1;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NeighborGroup)) {
            return false;
        }
        NeighborGroup neighborGroup = (NeighborGroup) obj;
        if (this.neighborStatus != neighborGroup.neighborStatus) {
            return false;
        }
        LeibnizResponse leibnizResponse = this.data;
        LeibnizResponse leibnizResponse2 = neighborGroup.data;
        if (leibnizResponse != null) {
            return leibnizResponse.equals(leibnizResponse2);
        }
        return leibnizResponse2 == null;
    }

    public int hashCode() {
        int i;
        int i2 = this.neighborStatus * 31;
        LeibnizResponse leibnizResponse = this.data;
        if (leibnizResponse != null) {
            i = leibnizResponse.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public boolean shouldRetry() {
        if (this.neighborStatus == 2) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "NeighborGroup{neighborStatus=" + this.neighborStatus + ", data=" + this.data + '}';
    }

    public void setData(LeibnizResponse leibnizResponse) {
        this.data = leibnizResponse;
    }

    public void setNeighborStatus(int i) {
        this.neighborStatus = i;
    }

    public LeibnizResponse getData() {
        return this.data;
    }

    public int getNeighborStatus() {
        return this.neighborStatus;
    }
}
