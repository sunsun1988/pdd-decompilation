package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BottomNotice {
    @SerializedName("notice")
    private String notice;
    @SerializedName("notice_type")
    private int noticeType;
    @SerializedName("priority")
    private int priority;
    @SerializedName("type")
    private int type;

    public String getNotice() {
        return this.notice;
    }

    public int getNoticeType() {
        return this.noticeType;
    }

    public int getPriority() {
        return this.priority;
    }

    public int getType() {
        return this.type;
    }
}
