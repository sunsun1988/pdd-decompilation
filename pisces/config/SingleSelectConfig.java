package com.xunmeng.pinduoduo.pisces.config;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SingleSelectConfig {
    @SerializedName("can_preview")
    public boolean canPreview = false;
    @SerializedName("can_reselect")
    public boolean canReSelect = false;

    public static SingleSelectConfig getInstance() {
        return new SingleSelectConfig();
    }

    public String toString() {
        return "SingleSelectStrategy{canPreview=" + this.canPreview + ", canReSelect=" + this.canReSelect + '}';
    }

    public SingleSelectConfig setCanPreview(boolean z) {
        this.canPreview = z;
        return this;
    }

    public SingleSelectConfig setCanReSelect(boolean z) {
        this.canReSelect = z;
        return this;
    }

    public boolean isCanPreview() {
        return this.canPreview;
    }

    public boolean isCanReSelect() {
        return this.canReSelect;
    }
}
