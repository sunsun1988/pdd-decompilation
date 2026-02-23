package com.xunmeng.pinduoduo.social.mall.entity;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Comment {
    @SerializedName("comment_sn")
    private String commentSn;
    @SerializedName("comment_time")
    private long commentTime;
    @SerializedName("conversation_info")
    private List<ConversationInfo> conversationInfoList;
    @SerializedName("from_user")
    private CommentUser fromUser;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Comment comment = (Comment) obj;
        if (this.commentTime != comment.commentTime || !j$$ExternalSynthetic0.m0(this.fromUser, comment.fromUser) || !j$$ExternalSynthetic0.m0(this.conversationInfoList, comment.conversationInfoList)) {
            return false;
        }
        return j$$ExternalSynthetic0.m0(this.commentSn, comment.commentSn);
    }

    public List<ConversationInfo> getConversationInfoList() {
        if (this.conversationInfoList == null) {
            this.conversationInfoList = new ArrayList(0);
        }
        return this.conversationInfoList;
    }

    public int hashCode() {
        int i;
        int i2;
        CommentUser commentUser = this.fromUser;
        int i3 = 0;
        if (commentUser != null) {
            i = commentUser.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        List<ConversationInfo> list = this.conversationInfoList;
        if (list != null) {
            i2 = list.hashCode();
        } else {
            i2 = 0;
        }
        long j = this.commentTime;
        int i5 = (((i4 + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.commentSn;
        if (str != null) {
            i3 = l.i(str);
        }
        return i5 + i3;
    }

    public void setCommentSn(String str) {
        this.commentSn = str;
    }

    public void setCommentTime(long j) {
        this.commentTime = j;
    }

    public void setConversationInfoList(List<ConversationInfo> list) {
        this.conversationInfoList = list;
    }

    public void setFromUser(CommentUser commentUser) {
        this.fromUser = commentUser;
    }

    public String getCommentSn() {
        return this.commentSn;
    }

    public long getCommentTime() {
        return this.commentTime;
    }

    public CommentUser getFromUser() {
        return this.fromUser;
    }
}
