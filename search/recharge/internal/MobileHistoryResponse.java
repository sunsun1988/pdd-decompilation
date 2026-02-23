package com.xunmeng.pinduoduo.search.recharge.internal;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MobileHistoryResponse {
    @SerializedName("address_records")
    private List<Record> addressRecords;
    @SerializedName("default_address_mobile")
    private String defaultAddressMobile;
    @SerializedName(Consts.ERRPR_CODE)
    private long errorCode;
    @SerializedName(Consts.ERROR_MSG)
    private String errorMsg;
    @SerializedName("latest_charge_mobile")
    private String latestChargeMobile;
    @SerializedName("records")
    private List<Record> records;
    private boolean success;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Record {
        private String mobile;
        private String name;
        @SerializedName("province_operator")
        private String provinceOperator;

        public void setMobile(String str) {
            this.mobile = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getMobile() {
            return this.mobile;
        }

        public String getName() {
            return this.name;
        }

        public String getProvinceOperator() {
            return this.provinceOperator;
        }
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public List<Record> getAddressRecords() {
        return this.addressRecords;
    }

    public String getDefaultAddressMobile() {
        return this.defaultAddressMobile;
    }

    public String getLatestChargeMobile() {
        return this.latestChargeMobile;
    }

    public List<Record> getRecords() {
        return this.records;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
