package com.xunmeng.pinduoduo.app_widget.stub.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_widget.stub.a.b;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TemplateEntity {
    @SerializedName("click_block_list")
    List<b> clickGridAreaList;
    @SerializedName("ext_info")
    JSONObject extInfo;
    @SerializedName("template_params")
    JsonElement params;
    @SerializedName("template_url")
    String url;

    public List<b> getClickGridAreaList() {
        return this.clickGridAreaList;
    }

    public JSONObject getExtInfo() {
        return this.extInfo;
    }

    public JsonElement getParams() {
        return this.params;
    }

    public String getUrl() {
        return this.url;
    }
}
