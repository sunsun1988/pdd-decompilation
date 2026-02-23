package com.xunmeng.pinduoduo.express.entry;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CabinetInfo {
    public boolean countDown;
    @SerializedName("result")
    public Result result;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class CnInOutBoundResponse {
        @SerializedName("address")
        private String address;
        @SerializedName("display")
        private String display;

        public CnInOutBoundResponse() {
        }

        public void setAddress(String str) {
            this.address = str;
        }

        public void setDisplay(String str) {
            this.display = str;
        }

        public String getAddress() {
            return this.address;
        }

        public String getDisplay() {
            return this.display;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Result {
        @SerializedName("address")
        public String address;
        @SerializedName("cnInOutBound")
        private CnInOutBoundResponse cnInOutBound;
        @SerializedName("code")
        public String code;
        @SerializedName("companyName")
        private String companyName;
        @SerializedName("contactPhone")
        private String contactPhone;
        @SerializedName("deliveryDisplay")
        private String delivery;
        @SerializedName("exchangeAndReturnTag")
        private b exchangeAndReturnTag;
        @SerializedName("needDisplayMobile")
        private boolean needDisplayMobile;
        @SerializedName("packageMergeResponse")
        private c packageMergeResponse;
        @SerializedName("scanCodeInfo")
        public ScanCodeInfo scanCodeInfo;
        @SerializedName("status")
        public int status;

        public String getCompanyName() {
            if (TextUtils.isEmpty(this.companyName)) {
                this.companyName = com.pushsdk.a.d;
            }
            return this.companyName;
        }

        public b getExchangeAndReturnTag() {
            if (com.xunmeng.pinduoduo.express.util.a.r()) {
                return this.exchangeAndReturnTag;
            }
            return null;
        }

        public void setCnInOutBound(CnInOutBoundResponse cnInOutBoundResponse) {
            this.cnInOutBound = cnInOutBoundResponse;
        }

        public void setCompanyName(String str) {
            this.companyName = str;
        }

        public void setContactPhone(String str) {
            this.contactPhone = str;
        }

        public void setDelivery(String str) {
            this.delivery = str;
        }

        public void setNeedDisplayMobile(boolean z) {
            this.needDisplayMobile = z;
        }

        public void setPackageMergeResponse(c cVar) {
            this.packageMergeResponse = cVar;
        }

        public CnInOutBoundResponse getCnInOutBound() {
            return this.cnInOutBound;
        }

        public String getContactPhone() {
            return this.contactPhone;
        }

        public String getDelivery() {
            return this.delivery;
        }

        public c getPackageMergeResponse() {
            return this.packageMergeResponse;
        }

        public boolean isNeedDisplayMobile() {
            return this.needDisplayMobile;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ScanCodeInfo {
        @SerializedName("scanCodeDisplay")
        public String scanCodeDisplay;
        @SerializedName("scanCode")
        public boolean showScan;

        public String toString() {
            return "ScanCodeInfo{showScan=" + this.showScan + ", scanCodeDisplay='" + this.scanCodeDisplay + "'}";
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)

        /* renamed from: a  reason: collision with root package name */
        public String f14791a;
        @SerializedName("color")
        public String b;
        @SerializedName("bold")
        public boolean c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("supportTag")

        /* renamed from: a  reason: collision with root package name */
        public String f14792a;
        @SerializedName("returnOrderCountTag")
        public String b;
        @SerializedName("jumpUrl")
        public String c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName("display")

        /* renamed from: a  reason: collision with root package name */
        public String f14793a;
        @SerializedName("jumpUrl")
        public String b;
        @SerializedName("jumpDesc")
        public String c;
        @SerializedName("displayV2")
        private List<a> e;

        public List<a> d() {
            return this.e;
        }
    }
}
