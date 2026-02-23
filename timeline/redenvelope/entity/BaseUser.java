package com.xunmeng.pinduoduo.timeline.redenvelope.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BaseUser {
    public String avatar;
    @SerializedName("display_name")
    public String displayName;
    public int gender;
    @SerializedName("is_lucky")
    public boolean isLucky;
    @SerializedName("user_info_url")
    public String jumpUrl;
    public String scid;
    public boolean self;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseUser baseUser = (BaseUser) obj;
        return this.self == baseUser.self && q.a(this.scid, baseUser.scid) && q.a(this.displayName, baseUser.displayName) && q.a(this.avatar, baseUser.avatar);
    }

    public int hashCode() {
        return q.c(this.scid, Boolean.valueOf(this.self), this.displayName, this.avatar);
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public void setLucky(boolean z) {
        this.isLucky = z;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setSelf(boolean z) {
        this.self = z;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getGender() {
        return this.gender;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getScid() {
        return this.scid;
    }

    public boolean isLucky() {
        return this.isLucky;
    }

    public boolean isSelf() {
        return this.self;
    }
}
