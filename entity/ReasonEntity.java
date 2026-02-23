package com.xunmeng.pinduoduo.entity;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ReasonEntity implements Cloneable {
    private boolean isSelected;
    private String reason;
    private String type;

    public ReasonEntity(String str, String str2) {
        this.type = str;
        this.reason = str2;
        this.isSelected = false;
    }

    public Object clone() {
        try {
            return (ReasonEntity) super.clone();
        } catch (CloneNotSupportedException e) {
            ThrowableExtension.printStackTrace(e);
            ReasonEntity reasonEntity = new ReasonEntity(this.type, this.reason);
            reasonEntity.isSelected = this.isSelected;
            return reasonEntity;
        }
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public void setType(String str) {
        this.type = str;
    }

    public ReasonEntity() {
    }

    public String getReason() {
        return this.reason;
    }

    public String getType() {
        return this.type;
    }

    public boolean isSelected() {
        return this.isSelected;
    }
}
