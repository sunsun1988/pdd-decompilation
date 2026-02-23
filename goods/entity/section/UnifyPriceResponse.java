package com.xunmeng.pinduoduo.goods.entity.section;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.goods.entity.BasePriceSection;
import com.xunmeng.pinduoduo.goods.entity.h;
import com.xunmeng.pinduoduo.goods.entity.l;
import com.xunmeng.pinduoduo.goods.entity.q;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class UnifyPriceResponse {
    @SerializedName("activity_group_module_card_style")
    private int activityGroupModuleCardStyle;
    @SerializedName("banner")
    private Banner banner;
    @SerializedName("color")
    private String color;
    private StringBuilder contentDescription;
    @SerializedName("desc_color")
    private String descColor;
    @SerializedName("desc_labels")
    private List<String> descLabels;
    @SerializedName("desc_labels_icon")
    private q descLabelsIcon;
    @SerializedName("first_desc_label")
    private String firstDescLabel;
    @SerializedName("imp_tracks")
    private List<h> impTracks;
    @SerializedName("is_elder")
    private int isElder;
    @SerializedName("is_normal")
    private int isNormal;
    @SerializedName("line_color")
    private String lineColor;
    @SerializedName("line_price")
    private String linePrice;
    @SerializedName("new_desc_labels")
    private List<l> newDescLabels;
    @SerializedName("new_first_desc_label")
    private l newFirstDescLabel;
    @SerializedName("prefix")
    private String prefix;
    @SerializedName("prefix_icon")
    private q prefixIcon;
    @SerializedName("prefix_rich")
    private List<BasePriceSection.AfterCouponTagRich> prefixRichList;
    @SerializedName("price")
    private String price;
    @SerializedName("bg_color")
    private String priceBgColor;
    @SerializedName("bg_url")
    private String priceBgUrl;
    @SerializedName("price_dynamic")
    private b priceDynamic;
    @SerializedName("price_rich")
    private List<BasePriceSection.AfterCouponTagRich> priceRichList;
    @SerializedName("price_tag")
    private PriceTag priceTag;
    @SerializedName("price_tag_hidden_enable")
    private int priceTagHiddenEnable;
    @SerializedName("sub_desc_rich_label")
    private List<l> subDescRichLabel;
    @SerializedName("suffix")
    private String suffix;
    @SerializedName("tag_bg_color")
    private String tagBgColor;
    @SerializedName("tag_color")
    private String tagColor;
    @SerializedName("tag_desc")
    private String tagDesc;
    @SerializedName("tag_desc_height")
    private int tagDescHeight;
    @SerializedName("tag_desc_rich")
    private List<l> tagDescRich;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class AfterCoupon {
        @SerializedName("bg_color")
        private String bgColor;
        @SerializedName("click_color")
        private String clickColor;
        @SerializedName("click_url")
        private String clickUrl;
        @SerializedName("color")
        private String color;
        private StringBuilder contentDescription;
        @SerializedName("tag_rich")
        private List<BasePriceSection.AfterCouponTagRich> tagRichList;

        public static boolean isValid(AfterCoupon afterCoupon) {
            if (afterCoupon == null) {
                return false;
            }
            List<BasePriceSection.AfterCouponTagRich> tagRichList = afterCoupon.getTagRichList();
            CollectionUtils.removeNull(tagRichList);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(tagRichList);
            while (V.hasNext()) {
                if (!TextUtils.isEmpty(((BasePriceSection.AfterCouponTagRich) V.next()).getTxt())) {
                    return true;
                }
            }
            return false;
        }

        public StringBuilder getContentDescription() {
            if (this.contentDescription == null) {
                this.contentDescription = new StringBuilder();
                List<BasePriceSection.AfterCouponTagRich> list = this.tagRichList;
                if (list != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        BasePriceSection.AfterCouponTagRich afterCouponTagRich = (BasePriceSection.AfterCouponTagRich) V.next();
                        if (afterCouponTagRich != null) {
                            this.contentDescription.append(afterCouponTagRich.getContentDescription());
                        }
                    }
                }
            }
            return this.contentDescription;
        }

        public List<BasePriceSection.AfterCouponTagRich> getTagRichList() {
            if (this.tagRichList == null) {
                this.tagRichList = Collections.emptyList();
            }
            return this.tagRichList;
        }

        public String toString() {
            return "AfterCoupon{tagRichList=" + this.tagRichList + ", clickUrl='" + this.clickUrl + "', color='" + this.color + "', bgColor='" + this.bgColor + "'}";
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getClickColor() {
            return this.clickColor;
        }

        public String getClickUrl() {
            return this.clickUrl;
        }

        public String getColor() {
            return this.color;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Banner {
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
        private a action;
        @SerializedName("alert_url")
        private String alertUrl;
        @SerializedName("bg_color")
        private String bgColor;
        @SerializedName("bg_url")
        private String bgUrl;
        @SerializedName("click_color")
        private String clickColor;
        @SerializedName("color")
        private String color;
        private StringBuilder contentDescription;
        @SerializedName("desc")
        private String desc;
        @SerializedName("desc_rear_icon")
        private String descRearIcon;
        @SerializedName("end_date")
        private long endDate;
        @SerializedName("end_time")
        private long endTime;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        private String icon;
        @SerializedName("min_width")
        private int minWidth;
        @SerializedName("time_bg_color")
        private String timeBgColor;
        @SerializedName("time_color")
        private String timeColor;
        @SerializedName("time_desc")
        private String timeDesc;
        @SerializedName("time_right_margin")
        private int timeRightMargin;
        @SerializedName("time_top_margin")
        private int timeTopMargin;
        @SerializedName("title")
        private String title;

        public StringBuilder getContentDescription() {
            if (this.contentDescription == null) {
                this.contentDescription = new StringBuilder();
                if (!TextUtils.isEmpty(this.title)) {
                    this.contentDescription.append(this.title);
                }
                if (!TextUtils.isEmpty(this.desc)) {
                    this.contentDescription.append(this.desc);
                }
                if (!TextUtils.isEmpty(this.timeDesc)) {
                    this.contentDescription.append(this.timeDesc);
                }
            }
            return this.contentDescription;
        }

        public a getAction() {
            return this.action;
        }

        public String getAlertUrl() {
            return this.alertUrl;
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getBgUrl() {
            return this.bgUrl;
        }

        public String getClickColor() {
            return this.clickColor;
        }

        public String getColor() {
            return this.color;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getDescRearIcon() {
            return this.descRearIcon;
        }

        public long getEndDate() {
            return this.endDate;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public String getIcon() {
            return this.icon;
        }

        public int getMinWidth() {
            return this.minWidth;
        }

        public String getTimeBgColor() {
            return this.timeBgColor;
        }

        public String getTimeColor() {
            return this.timeColor;
        }

        public String getTimeDesc() {
            return this.timeDesc;
        }

        public int getTimeRightMargin() {
            return this.timeRightMargin;
        }

        public int getTimeTopMargin() {
            return this.timeTopMargin;
        }

        public String getTitle() {
            return this.title;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class PriceTag {
        @SerializedName("bg_color")
        private String bgColor;
        @SerializedName("click_bg_color")
        private String clickBgColor;
        @SerializedName("click_color")
        private String clickColor;
        @SerializedName("click_track")
        private JsonElement clickTrack;
        @SerializedName("click_url")
        private String clickUrl;
        @SerializedName("color")
        private String color;
        @SerializedName("first_txt")
        private String firstTxt;
        @SerializedName("hidden_arrow")
        private int hiddenArrow;
        @SerializedName("medium_font")
        private int mediumFont;
        @SerializedName("prefix_txt")
        private String prefixTxt;
        @SerializedName("style")
        private int style;
        @SerializedName("txt")
        private String txt;

        public static boolean isValid(PriceTag priceTag) {
            if (priceTag != null && !TextUtils.isEmpty(priceTag.getTxt())) {
                return true;
            }
            return false;
        }

        public String getContentDescription() {
            String str = this.txt;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public boolean isChatBubbleStyle() {
            if (this.style == 1) {
                return true;
            }
            return false;
        }

        public boolean isFakeBold() {
            if (this.mediumFont == 1) {
                return true;
            }
            return false;
        }

        public boolean isHiddenArrow() {
            if (this.hiddenArrow == 1) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "PriceTag{mediumFont=" + this.mediumFont + ", txt='" + this.txt + "', color='" + this.color + "', clickUrl='" + this.clickUrl + "', clickColor='" + this.clickColor + "', bgColor='" + this.bgColor + "', clickBgColor='" + this.clickBgColor + "', clickTrack=" + this.clickTrack + '}';
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getClickBgColor() {
            return this.clickBgColor;
        }

        public String getClickColor() {
            return this.clickColor;
        }

        public JsonElement getClickTrack() {
            return this.clickTrack;
        }

        public String getClickUrl() {
            return this.clickUrl;
        }

        public String getColor() {
            return this.color;
        }

        public String getFirstTxt() {
            return this.firstTxt;
        }

        public String getPrefixTxt() {
            return this.prefixTxt;
        }

        public String getTxt() {
            return this.txt;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("before_coupon_price")

        /* renamed from: a  reason: collision with root package name */
        private String f15829a;
        @SerializedName("after_coupon_price")
        private String b;
    }

    public StringBuilder getContentDescription() {
        if (this.contentDescription == null) {
            StringBuilder sb = new StringBuilder();
            this.contentDescription = sb;
            PriceTag priceTag = this.priceTag;
            if (priceTag != null) {
                sb.append(priceTag.getContentDescription());
            }
            if (!TextUtils.isEmpty(this.prefix)) {
                this.contentDescription.append(this.prefix);
            } else {
                List<BasePriceSection.AfterCouponTagRich> list = this.prefixRichList;
                if (list != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        BasePriceSection.AfterCouponTagRich afterCouponTagRich = (BasePriceSection.AfterCouponTagRich) V.next();
                        if (afterCouponTagRich != null) {
                            this.contentDescription.append(afterCouponTagRich.getContentDescription());
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(this.price)) {
                this.contentDescription.append(this.price);
            } else {
                List<BasePriceSection.AfterCouponTagRich> list2 = this.priceRichList;
                if (list2 != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V2.hasNext()) {
                        BasePriceSection.AfterCouponTagRich afterCouponTagRich2 = (BasePriceSection.AfterCouponTagRich) V2.next();
                        if (afterCouponTagRich2 != null) {
                            this.contentDescription.append(afterCouponTagRich2.getContentDescription());
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(this.suffix)) {
                this.contentDescription.append(this.suffix);
            }
            if (!TextUtils.isEmpty(this.tagDesc)) {
                this.contentDescription.append(this.tagDesc);
            }
            List<String> list3 = this.descLabels;
            if (list3 != null) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list3);
                while (V3.hasNext()) {
                    String str = (String) V3.next();
                    if (!TextUtils.isEmpty(str)) {
                        this.contentDescription.append(str);
                    }
                }
            }
            Banner banner = this.banner;
            if (banner != null) {
                this.contentDescription.append((CharSequence) banner.getContentDescription());
            }
        }
        return this.contentDescription;
    }

    public List<String> getDescLabels() {
        if (this.descLabels == null) {
            this.descLabels = Collections.emptyList();
        }
        return this.descLabels;
    }

    public List<h> getImpTracks() {
        if (this.impTracks == null) {
            this.impTracks = Collections.emptyList();
        }
        return this.impTracks;
    }

    public List<BasePriceSection.AfterCouponTagRich> getPrefixRichList() {
        if (this.prefixRichList == null) {
            this.prefixRichList = Collections.emptyList();
        }
        return this.prefixRichList;
    }

    public List<BasePriceSection.AfterCouponTagRich> getPriceRichList() {
        if (this.priceRichList == null) {
            this.priceRichList = Collections.emptyList();
        }
        return this.priceRichList;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("action_type")
        private String d;
        @SerializedName("action_param")
        private JsonElement e;
        @SerializedName("_track_dict")
        private h f;

        public h a() {
            return this.f;
        }

        public String b() {
            return this.d;
        }

        public JsonElement c() {
            return this.e;
        }
    }

    public int getActivityGroupModuleCardStyle() {
        return this.activityGroupModuleCardStyle;
    }

    public Banner getBanner() {
        return this.banner;
    }

    public String getColor() {
        return this.color;
    }

    public String getDescColor() {
        return this.descColor;
    }

    public q getDescLabelsIcon() {
        return this.descLabelsIcon;
    }

    public String getFirstDescLabel() {
        return this.firstDescLabel;
    }

    public int getIsNormal() {
        return this.isNormal;
    }

    public String getLineColor() {
        return this.lineColor;
    }

    public String getLinePrice() {
        return this.linePrice;
    }

    public List<l> getNewDescLabels() {
        return this.newDescLabels;
    }

    public l getNewFirstDescLabel() {
        return this.newFirstDescLabel;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public q getPrefixIcon() {
        return this.prefixIcon;
    }

    public String getPrice() {
        return this.price;
    }

    public String getPriceBgColor() {
        return this.priceBgColor;
    }

    public String getPriceBgUrl() {
        return this.priceBgUrl;
    }

    public b getPriceDynamic() {
        return this.priceDynamic;
    }

    public PriceTag getPriceTag() {
        return this.priceTag;
    }

    public int getPriceTagHiddenEnable() {
        return this.priceTagHiddenEnable;
    }

    public List<l> getSubDescRichLabel() {
        return this.subDescRichLabel;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public String getTagBgColor() {
        return this.tagBgColor;
    }

    public String getTagColor() {
        return this.tagColor;
    }

    public String getTagDesc() {
        return this.tagDesc;
    }

    public int getTagDescHeight() {
        return this.tagDescHeight;
    }

    public List<l> getTagDescRich() {
        return this.tagDescRich;
    }

    public int isElder() {
        return this.isElder;
    }
}
