package com.xunmeng.pinduoduo.chat.datasdk.sdk.model;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class UserInfo {
    private String avatar;
    private boolean isFriend;
    private String nickNamePinyin;
    private String nickname;
    private String remarkName;
    private String remarkNamePinyin;
    private String uid;

    public String getDisplayName() {
        if (!TextUtils.isEmpty(this.remarkName)) {
            return this.remarkName;
        }
        return this.nickname;
    }

    public String toString() {
        return "UserInfo{uid='" + this.uid + "', nickname='" + this.nickname + "', remarkName='" + this.remarkName + "', avatar='" + this.avatar + "', nickNamePinyin='" + this.nickNamePinyin + "', remarkNamePinyin='" + this.remarkNamePinyin + "', isFriend=" + this.isFriend + '}';
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setFriend(boolean z) {
        this.isFriend = z;
    }

    public void setNickNamePinyin(String str) {
        this.nickNamePinyin = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setPinyin(String str) {
        this.remarkNamePinyin = str;
    }

    public void setRemarkName(String str) {
        this.remarkName = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getNickNamePinyin() {
        return this.nickNamePinyin;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getPinyin() {
        return this.remarkNamePinyin;
    }

    public String getRemarkName() {
        return this.remarkName;
    }

    public String getUid() {
        return this.uid;
    }

    public boolean isFriend() {
        return this.isFriend;
    }
}
