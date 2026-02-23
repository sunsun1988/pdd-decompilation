package com.xunmeng.pinduoduo.timeline.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.timeline.momentchat.c.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsProfileMessage extends MomentResp {
    private List<Message> messages;
    @SerializedName("remaining_times")
    private int remainingTimes;
    @SerializedName("show_bottom_ask_link")
    private boolean showBottomAskLink;
    @SerializedName("show_top_ask_link")
    private boolean showTopAskLink;
    @SerializedName("show_wait_for_reply")
    private boolean showWaitForReply;
    private boolean success;
    private String toast;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class Message {
        @SerializedName("chat_msg_type")
        private int chatMsgType = -1;
        private String content;
        @SerializedName("my_message")
        private boolean myMessage;
        @SerializedName("real_content")
        private String realContent;

        public String getContent() {
            if (b.a(this.chatMsgType) && !TextUtils.isEmpty(this.realContent)) {
                return this.realContent;
            }
            return this.content;
        }

        public void setChatMsgType(int i) {
            this.chatMsgType = i;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setMyMessage(boolean z) {
            this.myMessage = z;
        }

        public void setRealContent(String str) {
            this.realContent = str;
        }

        public int getChatMsgType() {
            return this.chatMsgType;
        }

        public String getRealContent() {
            return this.realContent;
        }

        public boolean isMyMessage() {
            return this.myMessage;
        }
    }

    public List<Message> getMessages() {
        if (this.messages == null) {
            this.messages = new ArrayList(0);
        }
        return this.messages;
    }

    public void setMessages(List<Message> list) {
        this.messages = list;
    }

    public void setRemainingTimes(int i) {
        this.remainingTimes = i;
    }

    public void setShowBottomAskLink(boolean z) {
        this.showBottomAskLink = z;
    }

    public void setShowTopAskLink(boolean z) {
        this.showTopAskLink = z;
    }

    public void setShowWaitForReply(boolean z) {
        this.showWaitForReply = z;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public void setToast(String str) {
        this.toast = str;
    }

    public int getRemainingTimes() {
        return this.remainingTimes;
    }

    public String getToast() {
        return this.toast;
    }

    public boolean isShowBottomAskLink() {
        return this.showBottomAskLink;
    }

    public boolean isShowTopAskLink() {
        return this.showTopAskLink;
    }

    public boolean isShowWaitForReply() {
        return this.showWaitForReply;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
