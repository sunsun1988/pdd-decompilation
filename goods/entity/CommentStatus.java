package com.xunmeng.pinduoduo.goods.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentStatus {
    private boolean isOuterPositive;
    private String labelId;
    private String topReviewId;

    public CommentStatus(String str) {
        this(str, false);
    }

    public CommentStatus(String str, String str2) {
        this(str, false, str2);
    }

    public CommentStatus(String str, boolean z) {
        this(str, z, null);
    }

    public CommentStatus(String str, boolean z, String str2) {
        this.labelId = str;
        this.isOuterPositive = z;
        this.topReviewId = str2;
    }

    public String getLabelId() {
        return this.labelId;
    }

    public String getTopReviewId() {
        return this.topReviewId;
    }

    public boolean isOuterPositive() {
        return this.isOuterPositive;
    }
}
