package com.xunmeng.pinduoduo.social.mall.entity;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ConversationInfo {
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    private String content;
    @SerializedName("type")
    private int type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ConversationInfo conversationInfo = (ConversationInfo) obj;
        if (this.type != conversationInfo.type) {
            return false;
        }
        return j$$ExternalSynthetic0.m0(this.content, conversationInfo.content);
    }

    public int hashCode() {
        int i;
        int i2 = this.type * 31;
        String str = this.content;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getContent() {
        return this.content;
    }

    public int getType() {
        return this.type;
    }
}
