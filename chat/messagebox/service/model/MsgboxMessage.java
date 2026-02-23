package com.xunmeng.pinduoduo.chat.messagebox.service.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MsgboxMessage implements Serializable {
    private String cid;
    private int deleted;
    private Map<String, Object> ext;
    private String extra;
    private String msgFoldSign;
    private int msgGroup;
    private String msgId;
    private String notificationId;
    private String orderSn;
    private int status;
    private long timeStamp;
    private String uid;

    public void setExt(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.ext = map;
    }

    public String toString() {
        return "MsgboxMessage{notificationId='" + this.notificationId + "', extra='" + this.extra + "', msgId='" + this.msgId + "', status=" + this.status + ", timeStamp=" + this.timeStamp + ", uid='" + this.uid + "', msgGroup=" + this.msgGroup + ", cid='" + this.cid + "', orderSn='" + this.orderSn + "', msgFoldSign='" + this.msgFoldSign + "', deleted=" + this.deleted + ", ext=" + this.ext + '}';
    }

    public MsgboxMessage() {
        this.ext = new HashMap();
    }

    public MsgboxMessage(String str, String str2, String str3, int i, long j, String str4, int i2, String str5, String str6, String str7, Map<String, Object> map) {
        this.ext = new HashMap();
        this.notificationId = str;
        this.extra = str2;
        this.msgId = str3;
        this.status = i;
        this.timeStamp = j;
        this.uid = str4;
        this.msgGroup = i2;
        this.cid = str5;
        this.orderSn = str6;
        this.msgFoldSign = str7;
        this.ext = map;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setDeleted(int i) {
        this.deleted = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setMsgFoldSign(String str) {
        this.msgFoldSign = str;
    }

    public void setMsgGroup(int i) {
        this.msgGroup = i;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setNotificationId(String str) {
        this.notificationId = str;
    }

    public void setOrderSn(String str) {
        this.orderSn = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String getCid() {
        return this.cid;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public Map<String, Object> getExt() {
        return this.ext;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getMsgFoldSign() {
        return this.msgFoldSign;
    }

    public int getMsgGroup() {
        return this.msgGroup;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getNotificationId() {
        return this.notificationId;
    }

    public String getOrderSn() {
        return this.orderSn;
    }

    public int getStatus() {
        return this.status;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public String getUid() {
        return this.uid;
    }
}
