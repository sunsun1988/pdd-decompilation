package com.xunmeng.pinduoduo.personal_center.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MonthCardInfo {
    @SerializedName("button_bg_color")
    private String buttonBgColor;
    @SerializedName("button_desc")
    private String buttonDesc;
    @SerializedName("button_sn")
    private String buttonSn;
    @SerializedName("button_txt_color")
    private String buttonTxtColor;
    @SerializedName("display")
    private Boolean display;
    @SerializedName("icon1_desc")
    private String icon1Desc;
    @SerializedName("icon1_url")
    private String icon1Url;
    @SerializedName("icon2_desc")
    private String icon2Desc;
    @SerializedName("icon2_url")
    private String icon2Url;
    @SerializedName("icon3_desc")
    private String icon3Desc;
    @SerializedName("icon3_url")
    private String icon3Url;
    @SerializedName("title_desc")
    private String titleDesc;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;

    public void clean() {
        this.url = com.pushsdk.a.d;
        this.titleDesc = com.pushsdk.a.d;
        this.buttonDesc = com.pushsdk.a.d;
        this.icon1Url = com.pushsdk.a.d;
        this.icon2Url = com.pushsdk.a.d;
        this.icon3Url = com.pushsdk.a.d;
        this.icon1Desc = com.pushsdk.a.d;
        this.icon2Desc = com.pushsdk.a.d;
        this.icon3Desc = com.pushsdk.a.d;
        this.buttonSn = com.pushsdk.a.d;
        this.buttonBgColor = com.pushsdk.a.d;
        this.buttonTxtColor = com.pushsdk.a.d;
        this.display = true;
    }

    public String getButtonBgColor() {
        String str = this.buttonBgColor;
        if (str == null) {
            return "#E02E24";
        }
        return str;
    }

    public String getButtonDesc() {
        String str = this.buttonDesc;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getButtonSn() {
        String str = this.buttonSn;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getButtonTxtColor() {
        String str = this.buttonTxtColor;
        if (str == null) {
            return "#FFFFFFFF";
        }
        return str;
    }

    public boolean getDisplay() {
        Boolean bool = this.display;
        if (bool != null) {
            return p.g(bool);
        }
        return true;
    }

    public String getIcon1Desc() {
        String str = this.icon1Desc;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getIcon1Url() {
        String str = this.icon1Url;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getIcon2Desc() {
        String str = this.icon2Desc;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getIcon2Url() {
        String str = this.icon2Url;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getIcon3Desc() {
        String str = this.icon3Desc;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getIcon3Url() {
        String str = this.icon3Url;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getTitleDesc() {
        String str = this.titleDesc;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getUrl() {
        String str = this.url;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }
}
