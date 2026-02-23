package com.xunmeng.pinduoduo.arch.config.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ConfigBean implements Serializable {
    @SerializedName("configs")
    public Map<String, FullValue> configs;
}
