package com.xunmeng.pinduoduo.popup.entity.control;

import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LegoControl {
    @SerializedName("fs_template")
    private String fsTemplate = a.d;

    public String getFsTemplate() {
        String str = this.fsTemplate;
        if (str == null) {
            return a.d;
        }
        return str;
    }

    public void setFsTemplate(String str) {
        this.fsTemplate = str;
    }
}
