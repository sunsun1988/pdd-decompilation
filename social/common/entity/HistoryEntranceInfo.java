package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class HistoryEntranceInfo {
    @SerializedName("display_user_list")
    private List<User> displayUserList;

    public List<User> getDisplayUserList() {
        if (this.displayUserList == null) {
            this.displayUserList = new ArrayList(0);
        }
        return this.displayUserList;
    }

    public void setDisplayUserList(List<User> list) {
        this.displayUserList = list;
    }
}
