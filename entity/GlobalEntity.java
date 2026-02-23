package com.xunmeng.pinduoduo.entity;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.push.PushEntity;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GlobalEntity {
    public static final int TYPE_ADD_FRIEND = 3;
    public static final int TYPE_APP_DAREN_CHAT = 7;
    public static final int TYPE_APP_LOGISTICS = 6;
    public static final int TYPE_APP_PUSH = 5;
    public static final int TYPE_DOCTOR_CHAT = 9;
    public static final int TYPE_FRIEND = 2;
    public static final int TYPE_GROUP_ORDER = 4;
    public static final int TYPE_LOGISTICS_NEW_CHAT = 10;
    public static final int TYPE_MAICAI_CHAT = 11;
    public static final int TYPE_MALL = 1;
    public static final int TYPE_MOMENTS_CHAT = 8;
    private static final long serialVersionUID = -1728011491188885019L;
    private String bizContent;
    private JsonObject extra;
    private String logo;
    private String msg;
    private String name;
    private String notificationId;
    private Map<String, Object> params;
    private PushEntity pushEntity;
    private long sendTime;
    private int type;
    private String uid;

    public String toString() {
        return "GlobalEntity{uid='" + this.uid + "', type='" + this.type + "', logo='" + this.logo + "', name='" + this.name + "', msg='" + this.msg + "', bizContent='" + this.bizContent + "'}";
    }

    public void setBizContent(String str) {
        this.bizContent = str;
    }

    public void setExtra(JsonObject jsonObject) {
        this.extra = jsonObject;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNotificationId(String str) {
        this.notificationId = str;
    }

    public void setParams(Map<String, Object> map) {
        this.params = map;
    }

    public void setPushEntity(PushEntity pushEntity) {
        this.pushEntity = pushEntity;
    }

    public void setSendTime(long j) {
        this.sendTime = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String getBizContent() {
        return this.bizContent;
    }

    public JsonObject getExtra() {
        return this.extra;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getName() {
        return this.name;
    }

    public String getNotificationId() {
        return this.notificationId;
    }

    public Map<String, Object> getParams() {
        return this.params;
    }

    public PushEntity getPushEntity() {
        return this.pushEntity;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }
}
