package com.xunmeng.pinduoduo.profile.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NicknameEntity {
    @SerializedName("biz_code")
    private int bizCode;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    private String content;

    public String getContent() {
        if (this.content == null) {
            this.content = com.pushsdk.a.d;
        }
        return this.content;
    }

    public int getBizCode() {
        return this.bizCode;
    }
}
