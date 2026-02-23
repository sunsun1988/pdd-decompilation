package com.xunmeng.pinduoduo.goods.entity;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LocalGroup implements Serializable {
    private static final long serialVersionUID = 6503786911248290548L;
    private String gender;
    private boolean is_friend;
    private String group_order_id = com.pushsdk.a.d;
    private String goods_id = com.pushsdk.a.d;
    private String city_name = com.pushsdk.a.d;
    private String nickname = com.pushsdk.a.d;
    private String avatar = com.pushsdk.a.d;
    private String expire_time = com.pushsdk.a.d;
    private int require_num = 1;
    private String uin = com.pushsdk.a.d;

    public String getAvatar() {
        if (this.avatar == null) {
            this.avatar = com.pushsdk.a.d;
        }
        return this.avatar;
    }

    public String getGroup_order_id() {
        if (this.group_order_id == null) {
            this.group_order_id = com.pushsdk.a.d;
        }
        return this.group_order_id;
    }

    public boolean checkValid(long j) {
        if (getMills(com.xunmeng.pinduoduo.basekit.commonutil.b.b(getExpire_time())) > j) {
            return true;
        }
        return false;
    }

    private long getMills(long j) {
        if (j <= 31536000000L) {
            return j * 1000;
        }
        return j;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setCity_name(String str) {
        this.city_name = str;
    }

    public void setExpire_time(String str) {
        this.expire_time = str;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public void setGoods_id(String str) {
        this.goods_id = str;
    }

    public void setGroup_order_id(String str) {
        this.group_order_id = str;
    }

    public void setIs_friend(boolean z) {
        this.is_friend = z;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRequire_num(int i) {
        this.require_num = i;
    }

    public void setUin(String str) {
        this.uin = str;
    }

    public String getCity_name() {
        return this.city_name;
    }

    public String getExpire_time() {
        return this.expire_time;
    }

    public String getGender() {
        return this.gender;
    }

    public String getGoods_id() {
        return this.goods_id;
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getRequire_num() {
        return this.require_num;
    }

    public String getUin() {
        return this.uin;
    }

    public boolean isIs_friend() {
        return this.is_friend;
    }
}
