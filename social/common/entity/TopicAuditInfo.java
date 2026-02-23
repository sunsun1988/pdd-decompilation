package com.xunmeng.pinduoduo.social.common.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TopicAuditInfo {
    @SerializedName("out_id")
    private String outId;
    @SerializedName("post_audit_status")
    private int postAuditStatus;
    @SerializedName("post_type")
    private int postType;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return TextUtils.equals(this.outId, ((TopicAuditInfo) obj).getOutId());
        }
        return false;
    }

    public int hashCode() {
        String str = this.outId;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return 0;
    }

    public void setOutId(String str) {
        this.outId = str;
    }

    public void setPostAuditStatus(int i) {
        this.postAuditStatus = i;
    }

    public void setPostType(int i) {
        this.postType = i;
    }

    public String getOutId() {
        return this.outId;
    }

    public int getPostAuditStatus() {
        return this.postAuditStatus;
    }

    public int getPostType() {
        return this.postType;
    }
}
