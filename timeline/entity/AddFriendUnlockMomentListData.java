package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AddFriendUnlockMomentListData implements Serializable {
    private static final String TAG = "AddFriendUnlockMomentsListData";
    @SerializedName("unlock_info_list")
    private List<AddFriendUnlockMomentsData> addFriendUnlockMomentsData;

    public List<AddFriendUnlockMomentsData> getAddFriendUnlockMomentsData() {
        List<AddFriendUnlockMomentsData> list = this.addFriendUnlockMomentsData;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public String toString() {
        return "AddFriendUnlockMomentsListData{addFriendUnlockMomentsData=" + this.addFriendUnlockMomentsData + '}';
    }

    public void setAddFriendUnlockMomentsData(List<AddFriendUnlockMomentsData> list) {
        this.addFriendUnlockMomentsData = list;
    }
}
