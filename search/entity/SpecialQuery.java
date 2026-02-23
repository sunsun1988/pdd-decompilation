package com.xunmeng.pinduoduo.search.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SpecialQuery {
    @SerializedName("show_recharge")
    private boolean showRecharge;
    @SerializedName("active_page_url")
    private String webActivePageUrl;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpecialQuery specialQuery = (SpecialQuery) obj;
        return this.showRecharge == specialQuery.showRecharge && com.xunmeng.pinduoduo.basekit.util.q.a(this.webActivePageUrl, specialQuery.webActivePageUrl);
    }

    public int hashCode() {
        return com.xunmeng.pinduoduo.basekit.util.q.c(Boolean.valueOf(this.showRecharge), this.webActivePageUrl);
    }

    public void setWebActivePageUrl(String str) {
        this.webActivePageUrl = str;
    }

    public String getWebActivePageUrl() {
        return this.webActivePageUrl;
    }

    public boolean isShowRecharge() {
        return this.showRecharge;
    }
}
