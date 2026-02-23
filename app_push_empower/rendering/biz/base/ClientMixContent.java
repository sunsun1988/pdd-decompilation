package com.xunmeng.pinduoduo.app_push_empower.rendering.biz.base;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ClientMixContent implements Serializable {
    @SerializedName("file_url")
    public String fileUrl;
    @SerializedName("params")
    public JsonElement params;
    @SerializedName("text_enhance_params")
    public JsonElement textEnhanceParams;

    public String toString() {
        return "ClientMixContent{'file_url':" + this.fileUrl + ";'params':" + this.params + ";'text_enhance_params':" + this.textEnhanceParams + "}";
    }

    public ClientMixContent(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        this.fileUrl = str;
        this.params = jsonElement;
        this.textEnhanceParams = jsonElement2;
    }
}
