package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallBrandAuthInfo implements Serializable {
    private static final long serialVersionUID = 2268069978782081811L;
    public int authorize_type;
    public boolean is_authorize;
    @SerializedName("logo_list")
    public List<LogoInfo> logoList;
    public String mall_id;
    public String mall_name;
    @SerializedName("show_logo")
    public boolean showLogo;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class LogoInfo implements Serializable {
        @SerializedName("answer_url")
        public String answerUrl;
        @SerializedName("logo_height")
        public int logoHeight;
        @SerializedName("logo_url")
        public String logoUrl;
        @SerializedName("logo_width")
        public int logoWidth;

        public void setLogoHeight(int i) {
            this.logoHeight = i;
        }

        public void setLogoWidth(int i) {
            this.logoWidth = i;
        }

        public void setLogourl(String str) {
            this.logoUrl = str;
        }

        public int getLogoHeight() {
            return this.logoHeight;
        }

        public int getLogoWidth() {
            return this.logoWidth;
        }

        public String getLogourl() {
            return this.logoUrl;
        }
    }
}
