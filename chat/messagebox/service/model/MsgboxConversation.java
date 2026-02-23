package com.xunmeng.pinduoduo.chat.messagebox.service.model;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.base.c.s;
import com.xunmeng.pinduoduo.push.PushEntity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MsgboxConversation {
    private ConversationExt conversationExt = new ConversationExt();
    private long displayTime;
    private Long id;
    private boolean isTop;
    private String lastMsgCid;
    private String lastReadMsgCid;
    private String logo;
    private boolean markUnread;
    private String mentionId;
    private String mentionText;
    private String msgGroup;
    private String nickName;
    private String notificationId;
    private int remindType;
    private String summary;
    private int unreadCount;
    private long updateTime;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ConversationExt {
        public String setTopByUser;
    }

    public static MsgboxConversation geneMsgboxConversation(String str, MsgboxMessage msgboxMessage, int i) {
        PushEntity pushEntity;
        long timeStamp;
        s.a("PushMsgSDKConstant", "parse msg box conversation, " + f.e(msgboxMessage) + ", unreadCount: " + i);
        if (msgboxMessage == null || msgboxMessage.getDeleted() == 1 || (pushEntity = (PushEntity) f.a(msgboxMessage.getExtra(), PushEntity.class)) == null) {
            return null;
        }
        int msgGroup = msgboxMessage.getMsgGroup();
        String title = pushEntity.getTitle();
        if (pushEntity.getBox() != null && !TextUtils.isEmpty(pushEntity.getBox().summary)) {
            title = pushEntity.getBox().summary;
        }
        String str2 = title;
        if (pushEntity.getSend_time_ms() > 0) {
            timeStamp = pushEntity.getSend_time_ms();
        } else {
            timeStamp = msgboxMessage.getTimeStamp();
        }
        MsgboxConversation msgboxConversation = new MsgboxConversation(String.valueOf(msgGroup), str2, i, timeStamp, msgboxMessage.getNotificationId());
        msgboxConversation.setUpdateTime(timeStamp);
        msgboxConversation.setLastMsgCid(msgboxMessage.getCid());
        if (!TextUtils.isEmpty(msgboxMessage.getExtra())) {
            if (((JsonObject) f.a(msgboxMessage.getExtra(), JsonObject.class)).get("wallet_red_package") != null) {
                msgboxConversation.setMentionText("[待收款]");
                msgboxConversation.setMentionId(msgboxMessage.getNotificationId());
            } else {
                msgboxConversation.setMentionText(com.pushsdk.a.d);
                msgboxConversation.setMentionId(com.pushsdk.a.d);
            }
        }
        return msgboxConversation;
    }

    public int getAllUnreadCount() {
        int i = this.unreadCount;
        if (i >= 1) {
            return i;
        }
        if (this.markUnread) {
            return 1;
        }
        return i;
    }

    public void setConversationExt(ConversationExt conversationExt) {
        if (conversationExt == null) {
            return;
        }
        this.conversationExt = conversationExt;
    }

    public String toString() {
        return "MsgboxConversation{msgGroup='" + this.msgGroup + "', summary='" + this.summary + "', unreadCount=" + this.unreadCount + ", displayTime=" + this.displayTime + ", updateTime=" + this.updateTime + ", notificationId='" + this.notificationId + "', mentionText='" + this.mentionText + "', mentionId='" + this.mentionId + "', setUnread=" + this.markUnread + ", isTop=" + this.isTop + '}';
    }

    public MsgboxConversation() {
    }

    public MsgboxConversation(String str, String str2, int i, long j, String str3) {
        this.msgGroup = StringUtil.ifNullToEmpty(str);
        this.summary = str2;
        this.unreadCount = i;
        this.displayTime = j;
        this.notificationId = str3;
    }

    public void setDisplayTime(long j) {
        this.displayTime = j;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setLastMsgCid(String str) {
        this.lastMsgCid = str;
    }

    public void setLastReadMsgCid(String str) {
        this.lastReadMsgCid = str;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setMarkUnread(boolean z) {
        this.markUnread = z;
    }

    public void setMentionId(String str) {
        this.mentionId = str;
    }

    public void setMentionText(String str) {
        this.mentionText = str;
    }

    public void setMsgGroup(String str) {
        this.msgGroup = str;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setNotificationId(String str) {
        this.notificationId = str;
    }

    public void setRemindType(int i) {
        this.remindType = i;
    }

    public void setSummary(String str) {
        this.summary = str;
    }

    public void setTop(boolean z) {
        this.isTop = z;
    }

    public void setUnreadCount(int i) {
        this.unreadCount = i;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public ConversationExt getConversationExt() {
        return this.conversationExt;
    }

    public long getDisplayTime() {
        return this.displayTime;
    }

    public Long getId() {
        return this.id;
    }

    public String getLastMsgCid() {
        return this.lastMsgCid;
    }

    public String getLastReadMsgCid() {
        return this.lastReadMsgCid;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getMentionId() {
        return this.mentionId;
    }

    public String getMentionText() {
        return this.mentionText;
    }

    public String getMsgGroup() {
        return this.msgGroup;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getNotificationId() {
        return this.notificationId;
    }

    public int getRemindType() {
        return this.remindType;
    }

    public String getSummary() {
        return this.summary;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public boolean isMarkUnread() {
        return this.markUnread;
    }

    public boolean isTop() {
        return this.isTop;
    }
}
