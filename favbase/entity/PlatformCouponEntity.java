package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PlatformCouponEntity {
    @SerializedName("coupon_list_link")
    private a linkItem;
    @SerializedName("extra_paragraphs")
    private List<ParagraphsBean> paragraphs;
    @SerializedName("pop_up_title")
    private String title;
    @SerializedName("universal_discounts")
    private List<UniversalDiscountsBean> universalDiscounts;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ParagraphsBean {
        @SerializedName("display_items")
        private List<BaseTextItemBean> displayItems;

        public List<BaseTextItemBean> getDisplayItems() {
            List<BaseTextItemBean> list = this.displayItems;
            if (list == null) {
                return Collections.emptyList();
            }
            return list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class UniversalDiscountsBean {
        @SerializedName("discount")
        private BaseTextItemBean discount;
        @SerializedName("promotion_id")
        private String promotionId;
        @SerializedName("promotion_type")
        private int promotionType;
        @SerializedName("rule_desc")
        private BaseTextItemBean ruleDesc;
        @SerializedName("sub_rule_desc")
        private BaseTextItemBean subRuleDesc;
        @SerializedName("time_desc")
        private BaseTextItemBean timeDesc;

        public String getPromotionId() {
            return StringUtil.getNonNullString(this.promotionId);
        }

        public BaseTextItemBean getDiscount() {
            return this.discount;
        }

        public int getPromotionType() {
            return this.promotionType;
        }

        public BaseTextItemBean getRuleDesc() {
            return this.ruleDesc;
        }

        public BaseTextItemBean getSubRuleDesc() {
            return this.subRuleDesc;
        }

        public BaseTextItemBean getTimeDesc() {
            return this.timeDesc;
        }
    }

    public List<ParagraphsBean> getParagraphs() {
        List<ParagraphsBean> list = this.paragraphs;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public String getTitle() {
        return StringUtil.getNonNullString(this.title);
    }

    public List<UniversalDiscountsBean> getUniversalDiscounts() {
        List<UniversalDiscountsBean> list = this.universalDiscounts;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public a getLinkItem() {
        return this.linkItem;
    }
}
