package com.xunmeng.pinduoduo.social.common.search;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchFriendsEntity implements Serializable {
    private static final long serialVersionUID = 7588242675811447266L;
    private transient List<FriendInfo> filterFriendInfos;
    @SerializedName("filter_scid_list")
    private List<String> filterScidList;
    @SerializedName(alternate = {"friend_list"}, value = "list")
    private List<FriendInfo> fullFriendInfoList;
    @SerializedName("full_version")
    private String fullVersion;
    private transient List<FriendInfo> restFriendInfoList;
    @SerializedName("extra_user_info_list")
    private List<SelectorExtraUserInfo> unSelectItemList;

    public List<FriendInfo> getFriendInfoList() {
        List<FriendInfo> list = this.restFriendInfoList;
        if (list != null) {
            return list;
        }
        if (this.fullFriendInfoList == null) {
            ArrayList arrayList = new ArrayList(0);
            this.fullFriendInfoList = arrayList;
            return arrayList;
        }
        List<String> list2 = this.filterScidList;
        if (list2 != null && !list2.isEmpty()) {
            if (this.filterFriendInfos == null) {
                this.filterFriendInfos = new ArrayList();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.filterScidList);
                while (V.hasNext()) {
                    FriendInfo friendInfo = new FriendInfo();
                    friendInfo.setScid((String) V.next());
                    this.filterFriendInfos.add(friendInfo);
                }
            }
            HashSet hashSet = new HashSet(this.fullFriendInfoList);
            hashSet.removeAll(this.filterFriendInfos);
            ArrayList arrayList2 = new ArrayList(hashSet);
            this.restFriendInfoList = arrayList2;
            return arrayList2;
        }
        return this.fullFriendInfoList;
    }

    public List<FriendInfo> getFullFriendsList() {
        if (this.fullFriendInfoList == null) {
            this.fullFriendInfoList = new ArrayList(0);
        }
        return this.fullFriendInfoList;
    }

    public List<SelectorExtraUserInfo> getUnSelectItemList() {
        if (this.unSelectItemList == null) {
            this.unSelectItemList = new ArrayList(0);
        }
        return this.unSelectItemList;
    }

    public void setFilterScidList(List<String> list) {
        this.filterScidList = list;
    }

    public void setFriendInfoList(List<FriendInfo> list) {
        this.fullFriendInfoList = list;
    }

    public void setFullVersion(String str) {
        this.fullVersion = str;
    }

    public void setUnSelectItemList(List<SelectorExtraUserInfo> list) {
        this.unSelectItemList = list;
    }

    public List<String> getFilterScidList() {
        return this.filterScidList;
    }

    public String getFullVersion() {
        return this.fullVersion;
    }
}
