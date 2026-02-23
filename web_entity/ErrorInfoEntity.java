package com.xunmeng.pinduoduo.web_entity;

import com.xunmeng.pinduoduo.meepo.core.model.ErrorViewContent;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ErrorInfoEntity {
    private String errorType;
    private ErrorViewContent params;
    private int style;

    public void setErrorType(String str) {
        this.errorType = str;
    }

    public void setParams(ErrorViewContent errorViewContent) {
        this.params = errorViewContent;
    }

    public void setStyle(int i) {
        this.style = i;
    }

    public String getErrorType() {
        return this.errorType;
    }

    public ErrorViewContent getParams() {
        return this.params;
    }

    public int getStyle() {
        return this.style;
    }
}
