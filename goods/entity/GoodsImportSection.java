package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsImportSection {
    @SerializedName("country_desc")
    private String countryDesc;
    @SerializedName("dialog_country_desc")
    private String dialogCountryDesc;
    @SerializedName("logistics_info")
    private LogisticsInfo logisticsInfo;
    @SerializedName("logistics_introduce")
    private JsonElement logisticsIntroduce;
    @SerializedName("show_style")
    private int showStyle;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class LogisticsInfo {
        @SerializedName("haitao_section_bg_color")
        private String bgColor;
        @SerializedName("desc")
        private String desc;
        @SerializedName("desc_rich")
        private List<l> descRich;
        @SerializedName("desc_show_vertical_line")
        private int descShowVerticalLine;
        @SerializedName("desc_vertical_line_color")
        private String descVerticalLineColor;
        @SerializedName("first_color")
        private String firstColor;
        @SerializedName("haitao_section_new_style")
        private int newStyle;
        @SerializedName("second_color")
        private String secondColor;
        @SerializedName("sub_desc")
        private String subDesc;
        @SerializedName("sub_desc_rich")
        private List<l> subDescRich;
        @SerializedName("trace")
        private List<LogisticsTrace> trace;
        @SerializedName("type")
        private int type;

        public boolean canShowDescVerticalLine() {
            if (this.descShowVerticalLine == 1) {
                return true;
            }
            return false;
        }

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        public static class LogisticsTrace {
            @SerializedName("country_icon")
            private int countryIcon;
            @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
            private String text;
            @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
            private String url;

            public int getCountryIcon() {
                return this.countryIcon;
            }

            public String getText() {
                return this.text;
            }

            public String getUrl() {
                return this.url;
            }
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getDesc() {
            return this.desc;
        }

        public List<l> getDescRich() {
            return this.descRich;
        }

        public String getDescVerticalLineColor() {
            return this.descVerticalLineColor;
        }

        public String getFirstColor() {
            return this.firstColor;
        }

        public int getNewStyle() {
            return this.newStyle;
        }

        public String getSecondColor() {
            return this.secondColor;
        }

        public String getSubDesc() {
            return this.subDesc;
        }

        public List<l> getSubDescRich() {
            return this.subDescRich;
        }

        public List<LogisticsTrace> getTrace() {
            return this.trace;
        }

        public int getType() {
            return this.type;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodsImportSection)) {
            return false;
        }
        GoodsImportSection goodsImportSection = (GoodsImportSection) obj;
        String str = this.countryDesc;
        if (str == null ? goodsImportSection.countryDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, goodsImportSection.countryDesc)) {
            return false;
        }
        String str2 = this.dialogCountryDesc;
        String str3 = goodsImportSection.dialogCountryDesc;
        if (str2 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.countryDesc;
        int i2 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.dialogCountryDesc;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        }
        return i3 + i2;
    }

    public String toString() {
        return "GoodsImportSection{countryDesc='" + this.countryDesc + "', dialogCountryDesc='" + this.dialogCountryDesc + "'}";
    }

    public String getCountryDesc() {
        return this.countryDesc;
    }

    public String getDialogCountryDesc() {
        return this.dialogCountryDesc;
    }

    public LogisticsInfo getLogisticsInfo() {
        return this.logisticsInfo;
    }

    public JsonElement getLogisticsIntroduce() {
        return this.logisticsIntroduce;
    }

    public int getShowStyle() {
        return this.showStyle;
    }
}
