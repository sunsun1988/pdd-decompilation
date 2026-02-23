package com.xunmeng.pinduoduo.effectservice_cimpl.model;

import com.google.gson.Gson;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DeviceLevelConfig {
    public String bizType;
    public int level;
    public String testId;

    public String toString() {
        return new Gson().toJson(this);
    }

    public DeviceLevelConfig(int i, String str, String str2) {
        this.level = i;
        this.bizType = str;
        this.testId = str2;
    }
}
