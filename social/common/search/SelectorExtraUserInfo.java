package com.xunmeng.pinduoduo.social.common.search;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SelectorExtraUserInfo implements Serializable {
    @SerializedName("not_select_reason")
    private String notSelectReason;
    private String scid;
    private boolean selectable;
    @SerializedName("unselect_gray_style")
    private boolean unSelectGrayStyle;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectorExtraUserInfo)) {
            return false;
        }
        String str = this.scid;
        String str2 = ((SelectorExtraUserInfo) obj).scid;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.scid;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return 0;
    }

    public void setNotSelectReason(String str) {
        this.notSelectReason = str;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setSelectable(boolean z) {
        this.selectable = z;
    }

    public void setUnSelectGrayStyle(boolean z) {
        this.unSelectGrayStyle = z;
    }

    public String getNotSelectReason() {
        return this.notSelectReason;
    }

    public String getScid() {
        return this.scid;
    }

    public boolean isSelectable() {
        return this.selectable;
    }

    public boolean isUnSelectGrayStyle() {
        return this.unSelectGrayStyle;
    }
}
