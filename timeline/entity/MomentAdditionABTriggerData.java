package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentAdditionABTriggerData {
    private boolean isTracked;
    @SerializedName("pass_context")
    private String passContext;
    @SerializedName("type")
    private int type;

    public String toString() {
        return "MomentAdditionABTriggerData{type=" + this.type + ", passContext='" + this.passContext + "', isTracked=" + this.isTracked + '}';
    }

    public void setPassContext(String str) {
        this.passContext = str;
    }

    public void setTracked(boolean z) {
        this.isTracked = z;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getPassContext() {
        return this.passContext;
    }

    public int getType() {
        return this.type;
    }

    public boolean isTracked() {
        return this.isTracked;
    }
}
