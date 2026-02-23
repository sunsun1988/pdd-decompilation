package com.xunmeng.pinduoduo.chat.mallsdk.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsServiceEntity implements Serializable {
    @SerializedName("dialog_type")
    private String dialogType;
    @SerializedName("icon_url")
    private String iconUrl;
    private int id;
    private String type;

    public String getDialogType() {
        return this.dialogType;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getId() {
        return this.id;
    }

    public String getType() {
        return this.type;
    }
}
