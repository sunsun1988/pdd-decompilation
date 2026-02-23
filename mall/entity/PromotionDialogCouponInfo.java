package com.xunmeng.pinduoduo.mall.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PromotionDialogCouponInfo {
    private static final String TAG = "PromotionDialogCouponInfo";
    @SerializedName("dialog_title")
    public JsonElement dialogTitle;
    @SerializedName("promotion_cell_opt_gray")
    public JsonElement promotion_cell_opt_gray;
    @SerializedName("region_list")
    public com.google.gson.g regionList;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class DiscountAmountDesc implements Serializable {
        @SerializedName("bg_color")
        public String bgColor;
        @SerializedName("color")
        public String color;
        @SerializedName("display_type")
        public int displayType;
        @SerializedName("font")
        public int font;
        @SerializedName("link_url")
        public String linkUrl;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        public String text;
        @SerializedName("type")
        public int type;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Region {
        @SerializedName("region_promotion_list")
        public List<RegionPromotion> regionPromotionList;
        @SerializedName("region_title")
        public String regionTitle;
        @SerializedName("region_type")
        public int regionType;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class RegionPromotion implements Serializable {
        @SerializedName("activity_rule_vo")
        public JsonElement activityRuleVo;
        @SerializedName("batch_sn")
        public String batchSn;
        @SerializedName("brand_coupon_display")
        public String brandCouponDisplay;
        @SerializedName("button_clickable")
        public boolean buttonClickable;
        @SerializedName("button_desc")
        public String buttonDesc;
        @SerializedName("button_sub_desc")
        public String buttonSubDesc;
        @SerializedName("can_take_count")
        public int canTakeCount;
        @SerializedName("click_operation_type")
        public int clickOperationType;
        @SerializedName("current_amount")
        public long currentAmount;
        @SerializedName("detail_type")
        public int detailType;
        @SerializedName("discount")
        public int discount;
        @SerializedName("discount_amount_desc")
        public List<DiscountAmountDesc> discountAmountDesc;
        @SerializedName("ext_info")
        public ExtInfo extInfo;
        @SerializedName("is_member")
        public boolean isMember;
        @SerializedName("need_amount")
        public long needAmount;
        @SerializedName("remain_amount")
        public long remainAmount;
        @SerializedName("rich_rule_desc")
        public List<DiscountAmountDesc> richRuleDesc;
        @SerializedName("rule_entry_text")
        public JsonElement rule_entry_text;
        @SerializedName("rules_desc")
        public String rulesDesc;
        @SerializedName("send_amount")
        public long sendAmount;
        @SerializedName("tag_desc")
        public String tagDesc;
        @SerializedName("take_status")
        public long takeStatus;
        @SerializedName("time_rule_desc")
        public String timeRuleDesc;
        @SerializedName("title")
        public String title;
        @SerializedName("remain_time")
        public long remainTime = -1;
        @SerializedName("end_time")
        public long endTime = -1;
    }

    private List<Region> getRegionList() {
        try {
            com.google.gson.g gVar = this.regionList;
            if (gVar != null) {
                return JSONFormatUtils.fromJson2List(gVar.toString(), Region.class);
            }
        } catch (Throwable th) {
            Logger.e(TAG, th);
        }
        return new ArrayList();
    }

    public int getRegionPromotionIdx(String str) {
        List<RegionPromotion> list;
        if (this.regionList != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(getRegionList());
            int i = 0;
            while (V.hasNext()) {
                Region region = (Region) V.next();
                if (region != null && (list = region.regionPromotionList) != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V2.hasNext()) {
                        if (TextUtils.equals(((RegionPromotion) V2.next()).batchSn, str)) {
                            return i;
                        }
                        i++;
                    }
                    continue;
                }
            }
            return -1;
        }
        return -1;
    }

    public List<RegionPromotion> getSpecialTypeRegionPromotionList(int i) {
        if (this.regionList != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(getRegionList());
            while (V.hasNext()) {
                Region region = (Region) V.next();
                if (region != null && region.regionType == i) {
                    return region.regionPromotionList;
                }
            }
            return null;
        }
        return null;
    }
}
