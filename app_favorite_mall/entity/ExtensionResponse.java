package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ExtensionResponse {
    @SerializedName("newTopStyle")
    public String newTopStyle;

    public static boolean showNewLiveUI(ExtensionResponse extensionResponse) {
        if (extensionResponse != null && com.xunmeng.pinduoduo.aop_defensor.l.R("true", extensionResponse.getNewTopStyle())) {
            return true;
        }
        return false;
    }

    public String getNewTopStyle() {
        return this.newTopStyle;
    }
}
