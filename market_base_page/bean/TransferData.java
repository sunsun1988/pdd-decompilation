package com.xunmeng.pinduoduo.market_base_page.bean;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TransferData {
    private String imprId;
    private String resourceType;
    private Boolean startSuccess;
    private String startType;
    private long timestamp;
    private String transferType;
    private String url;

    public boolean isStartSuccess() {
        Boolean bool = this.startSuccess;
        if (bool != null && p.g(bool)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "TransferData{url='" + this.url + "', transferType='" + this.transferType + "', startType='" + this.startType + "', startSuccess='" + this.startSuccess + "', timestamp='" + this.timestamp + "', resourceType='" + this.resourceType + '}';
    }

    public void setStartSuccess(Boolean bool) {
        this.startSuccess = bool;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String getImprId() {
        return this.imprId;
    }

    public String getResourceType() {
        return this.resourceType;
    }

    public Boolean getStartSuccess() {
        return this.startSuccess;
    }

    public String getStartType() {
        return this.startType;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getTransferType() {
        return this.transferType;
    }

    public String getUrl() {
        return this.url;
    }
}
