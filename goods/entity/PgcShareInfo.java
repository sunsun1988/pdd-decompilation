package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PgcShareInfo {
    @SerializedName("shareURL")
    private String ShareUrl;
    @SerializedName("message")
    private String message;
    @SerializedName("thumbnailURL")
    private String thumbUrl;
    @SerializedName("title")
    private String title;

    public static PgcShareInfo generateShareInfo(JSONObject jSONObject) {
        return (PgcShareInfo) JSONFormatUtils.fromJson(jSONObject, PgcShareInfo.class);
    }

    public String getMessage() {
        return this.message;
    }

    public String getShareUrl() {
        return this.ShareUrl;
    }

    public String getThumbUrl() {
        return this.thumbUrl;
    }

    public String getTitle() {
        return this.title;
    }
}
