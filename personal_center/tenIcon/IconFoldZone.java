package com.xunmeng.pinduoduo.personal_center.tenIcon;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class IconFoldZone implements Serializable {
    @SerializedName("image")
    public String image;
    @SerializedName("link_url")
    public String link_url;
    @SerializedName("title")
    public String title;
    @SerializedName("track_info")
    public JsonObject trackInfo;

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.link_url) && !TextUtils.isEmpty(this.image)) {
            return true;
        }
        return false;
    }
}
