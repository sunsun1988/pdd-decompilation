package com.xunmeng.pinduoduo.deprecated.chat.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.BaseFloor;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CouponInfo extends BaseFloor implements BaseInfo {
    public static final int COUPON_STATUS_CAN_GET = 0;
    public static final int COUPON_STATUS_EXPIRED = 3;
    public static final int COUPON_STATUS_GOT = 1;
    public static final int COUPON_STATUS_INVALID = 2;
    public static final int COUPON_STATUS_RUN_OUT = 4;
    private static SimpleDateFormat format = new SimpleDateFormat("yyyy.M.d", Locale.getDefault());
    @SerializedName("coupon_type")
    private int couponType;
    private int discount;
    @SerializedName("expired_end_date")
    private long expiredEndTime;
    @SerializedName("expired_start_date")
    private long expiredStartTime;
    private int status;
    @SerializedName("use_expired_date")
    private String useExpiredDate;

    public int getStatus() {
        int i = this.status;
        if (i != 0) {
            return i;
        }
        if (missingTimestamp()) {
            if (TextUtils.isEmpty(this.useExpiredDate)) {
                return this.status;
            }
            if (TimeStamp.getRealLocalTimeV2() >= DateUtil.stringToLong(this.useExpiredDate, BotDateUtil.FORMAT_DATE_2)) {
                return 3;
            }
        }
        if (this.expiredEndTime < System.currentTimeMillis() / 1000) {
            return 3;
        }
        return this.status;
    }

    protected boolean missingTimestamp() {
        if (this.expiredStartTime != 0 && this.expiredEndTime != 0) {
            return false;
        }
        return true;
    }

    public boolean isExpiredOrInvalid() {
        if (getStatus() != 3 && getStatus() != 2) {
            return false;
        }
        return true;
    }

    public int getCouponType() {
        return this.couponType;
    }

    public int getDiscount() {
        return this.discount;
    }
}
