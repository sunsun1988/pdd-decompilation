package com.xunmeng.pinduoduo.fastjs.main;

import com.google.gson.Gson;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class CurrentCoreInfo {
    private String coreName;
    private String coreVersion;
    private String ua;

    public static CurrentCoreInfo getFromJson(String str) {
        return (CurrentCoreInfo) new Gson().fromJson(str, (Class<Object>) CurrentCoreInfo.class);
    }

    public String toJson() {
        return new Gson().toJson(this);
    }

    public String toString() {
        return "CurrentCoreInfo{ua='" + this.ua + "', coreName='" + this.coreName + "', coreVersion='" + this.coreVersion + "'}";
    }

    public String getCoreName() {
        return this.coreName;
    }

    public String getCoreVersion() {
        return this.coreVersion;
    }

    public String getUa() {
        return this.ua;
    }

    public void setCoreName(String str) {
        this.coreName = str;
    }

    public void setCoreVersion(String str) {
        this.coreVersion = str;
    }

    public void setUa(String str) {
        this.ua = str;
    }
}
