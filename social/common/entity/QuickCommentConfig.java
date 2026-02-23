package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class QuickCommentConfig {
    @SerializedName("can_pub")
    private boolean canPub;
    @SerializedName("quick_comments")
    private List<String> quickComment;

    public List<String> getQuickComment() {
        if (this.quickComment == null) {
            this.quickComment = new ArrayList(0);
        }
        return this.quickComment;
    }

    public void setCanPub(boolean z) {
        this.canPub = z;
    }

    public void setQuickComment(List<String> list) {
        this.quickComment = list;
    }

    public boolean isCanPub() {
        return this.canPub;
    }
}
