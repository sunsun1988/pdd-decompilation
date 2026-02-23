package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PublishBroadcastModuleData {
    @SerializedName("module_name")
    private String moduleName;
    @SerializedName("panel")
    private UgcEntity ugcEntity;

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public void setUgcEntity(UgcEntity ugcEntity) {
        this.ugcEntity = ugcEntity;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public UgcEntity getUgcEntity() {
        return this.ugcEntity;
    }
}
