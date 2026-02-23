package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.timeline.b.at;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UgcEntity extends UgcBaseEntity implements Serializable {
    @SerializedName("extra_info")
    private UgcExtraInfo extraInfo;
    @SerializedName("extra_module")
    private List<UgcSubEntity> morePlayWays;
    @SerializedName("parent_title")
    private String parentTitle;
    @SerializedName("sub_layer")
    private UgcSubLayer subLayer;

    public int getMaxStarLimit() {
        UgcExtraInfo ugcExtraInfo = this.extraInfo;
        if (ugcExtraInfo != null) {
            return ugcExtraInfo.getMaxStarLimit();
        }
        return 0;
    }

    public List<UgcSubEntity> getMorePlayWays() {
        if (this.morePlayWays == null) {
            this.morePlayWays = new ArrayList();
        }
        at.d(this.morePlayWays);
        return this.morePlayWays;
    }

    public List<StarFriendEntity> getRecStarFriends() {
        UgcExtraInfo ugcExtraInfo = this.extraInfo;
        if (ugcExtraInfo != null) {
            return ugcExtraInfo.getRecStarFriendList();
        }
        return new ArrayList(0);
    }

    public boolean getStarFriendPush() {
        UgcExtraInfo ugcExtraInfo = this.extraInfo;
        if (ugcExtraInfo != null && ugcExtraInfo.isStarFriendPush()) {
            return true;
        }
        return false;
    }

    public List<StarFriendEntity> getStarFriends() {
        UgcExtraInfo ugcExtraInfo = this.extraInfo;
        if (ugcExtraInfo != null) {
            return ugcExtraInfo.getStarFriendList();
        }
        return new ArrayList(0);
    }

    public void setMaxStarLimit(int i) {
        UgcExtraInfo ugcExtraInfo = this.extraInfo;
        if (ugcExtraInfo != null) {
            ugcExtraInfo.setMaxStarLimit(i);
        }
    }

    public void setStarFriendPush(boolean z) {
        UgcExtraInfo ugcExtraInfo = this.extraInfo;
        if (ugcExtraInfo != null) {
            ugcExtraInfo.setStarFriendPush(z);
        }
    }

    public void setStarFriends(List<StarFriendEntity> list) {
        UgcExtraInfo ugcExtraInfo = this.extraInfo;
        if (ugcExtraInfo != null) {
            ugcExtraInfo.setStarFriendList(list);
        }
    }

    public void setExtraInfo(UgcExtraInfo ugcExtraInfo) {
        this.extraInfo = ugcExtraInfo;
    }

    public void setMorePlayWays(List<UgcSubEntity> list) {
        this.morePlayWays = list;
    }

    public void setParentTitle(String str) {
        this.parentTitle = str;
    }

    public void setSubLayer(UgcSubLayer ugcSubLayer) {
        this.subLayer = ugcSubLayer;
    }

    public UgcExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public String getParentTitle() {
        return this.parentTitle;
    }

    public UgcSubLayer getSubLayer() {
        return this.subLayer;
    }
}
