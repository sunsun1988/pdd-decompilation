package com.xunmeng.pinduoduo.app_base_ui.widget;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public enum ErrorState {
    NONE(0),
    LOADING(1),
    NETWORK_OFF(2),
    FAILED(3),
    EMPTY_DATA(4),
    NOT_FOUND(5),
    FUSING(6),
    BACK_PRE_PAGE(7),
    BLOCK(8),
    DOWN_GRADE(9),
    RISK(10),
    INVALID_LOG(11);
    
    private int mValue;

    ErrorState(int i) {
        this.mValue = i;
    }

    public int getValue() {
        return this.mValue;
    }
}
