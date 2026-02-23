package com.xunmeng.pinduoduo.chat.mallsdk.model;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallUserInfo {
    private String avatar;
    private String mallId;
    private String nickname;
    private String userId;

    public String toString() {
        return "MallUserInfo{mallId='" + this.mallId + "', userId='" + this.userId + "', nickname='" + this.nickname + "', avatar='" + this.avatar + "'}";
    }

    public MallUserInfo(String str, String str2, String str3, String str4) {
        this.mallId = str;
        this.userId = str2;
        this.nickname = str3;
        this.avatar = str4;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getMallId() {
        return this.mallId;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getUserId() {
        return this.userId;
    }
}
