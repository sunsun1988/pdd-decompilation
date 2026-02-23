package com.xunmeng.pinduoduo.timeline.extension.badge.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class EntranceInteraction {
    @SerializedName("remind_count")
    private int remindCount;
    @SerializedName("remind_list")
    private List<UserBrief> remindList;
    @SerializedName("remind_type_list")
    private List<Integer> remindTypeList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EntranceInteraction entranceInteraction = (EntranceInteraction) obj;
        if (this.remindCount != entranceInteraction.remindCount) {
            return false;
        }
        List<UserBrief> list = this.remindList;
        List<UserBrief> list2 = entranceInteraction.remindList;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public List<Integer> getRemindTypeList() {
        if (this.remindTypeList == null) {
            this.remindTypeList = new ArrayList(0);
        }
        return this.remindTypeList;
    }

    public int hashCode() {
        int i;
        int i2 = this.remindCount;
        int i3 = (i2 ^ (i2 >>> 32)) * 31;
        List<UserBrief> list = this.remindList;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public void setRemindCount(int i) {
        this.remindCount = i;
    }

    public void setRemindList(List<UserBrief> list) {
        this.remindList = list;
    }

    public void setRemindTypeList(List<Integer> list) {
        this.remindTypeList = list;
    }

    public int getRemindCount() {
        return this.remindCount;
    }

    public List<UserBrief> getRemindList() {
        return this.remindList;
    }
}
