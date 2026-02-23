package com.xunmeng.pinduoduo.traffic.monitor.entity;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SpinnerConfigInfo {
    private String fieldName;
    private String[] fieldValues;

    public SpinnerConfigInfo(String str, String[] strArr) {
        this.fieldName = str;
        this.fieldValues = strArr;
    }

    public void setFieldName(String str) {
        this.fieldName = str;
    }

    public void setFieldValues(String[] strArr) {
        this.fieldValues = strArr;
    }

    public String getFieldName() {
        return this.fieldName;
    }

    public String[] getFieldValues() {
        return this.fieldValues;
    }
}
