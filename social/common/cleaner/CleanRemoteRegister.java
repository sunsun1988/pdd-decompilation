package com.xunmeng.pinduoduo.social.common.cleaner;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CleanRemoteRegister {
    @SerializedName("clean_configs")
    private List<Config> configs;
    @SerializedName("register_class_name")
    private List<String> registerClassName;

    public void setConfigs(List<Config> list) {
        this.configs = list;
    }

    public void setRegisterClassName(List<String> list) {
        this.registerClassName = list;
    }

    public List<Config> getConfigs() {
        return this.configs;
    }

    public List<String> getRegisterClassName() {
        return this.registerClassName;
    }
}
