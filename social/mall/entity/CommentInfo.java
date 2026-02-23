package com.xunmeng.pinduoduo.social.mall.entity;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommentInfo {
    @SerializedName("comment_count")
    private int commentCount;
    @SerializedName("comment_list")
    private List<Comment> commentList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentInfo commentInfo = (CommentInfo) obj;
        if (this.commentCount != commentInfo.commentCount) {
            return false;
        }
        return j$$ExternalSynthetic0.m0(this.commentList, commentInfo.commentList);
    }

    public List<Comment> getCommentList() {
        if (this.commentList == null) {
            this.commentList = new ArrayList(0);
        }
        return this.commentList;
    }

    public int hashCode() {
        int i;
        int i2 = this.commentCount * 31;
        List<Comment> list = this.commentList;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public void setCommentList(List<Comment> list) {
        this.commentList = list;
    }

    public int getCommentCount() {
        return this.commentCount;
    }
}
