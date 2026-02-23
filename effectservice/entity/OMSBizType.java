package com.xunmeng.pinduoduo.effectservice.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public enum OMSBizType {
    INVALID(0),
    TYPE_FONT(34);
    
    private int bizType;

    OMSBizType(int i) {
        this.bizType = i;
    }

    public int getInt() {
        return this.bizType;
    }
}
