package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HistoryGroup {
    @SerializedName("button_desc")
    private String buttonDesc;
    @SerializedName("group_order_id")
    private String groupOrderId;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("member_info_list")
    private List<MemberInfo> memberInfoList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryGroup)) {
            return false;
        }
        HistoryGroup historyGroup = (HistoryGroup) obj;
        String str = this.groupOrderId;
        if (str == null ? historyGroup.groupOrderId != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, historyGroup.groupOrderId)) {
            return false;
        }
        List<MemberInfo> list = this.memberInfoList;
        List<MemberInfo> list2 = historyGroup.memberInfoList;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public int hashCode() {
        int i;
        String str = this.groupOrderId;
        int i2 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        List<MemberInfo> list = this.memberInfoList;
        if (list != null) {
            i2 = list.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        return "HistoryGroup{groupOrderId='" + this.groupOrderId + "', memberInfoList=" + this.memberInfoList + ", buttonDesc='" + this.buttonDesc + "', linkUrl='" + this.linkUrl + "'}";
    }

    public String getButtonDesc() {
        return this.buttonDesc;
    }

    public String getGroupOrderId() {
        return this.groupOrderId;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public List<MemberInfo> getMemberInfoList() {
        return this.memberInfoList;
    }
}
