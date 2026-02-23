package com.xunmeng.pinduoduo.social.topic.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicBanner {
    @SerializedName("activity_id")
    private String activityId;
    private String desc;
    @SerializedName("image_url")
    private String imageUrl;
    private transient boolean isCached;
    @SerializedName("track_info")
    private JsonElement trackInfo;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return q.a(this.activityId, ((TopicBanner) obj).activityId);
        }
        return false;
    }

    public int hashCode() {
        String str = this.activityId;
        if (str != null) {
            return l.i(str);
        }
        return 0;
    }

    public void setActivityId(String str) {
        this.activityId = str;
    }

    public void setCached(boolean z) {
        this.isCached = z;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setTrackInfo(JsonElement jsonElement) {
        this.trackInfo = jsonElement;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public JsonElement getTrackInfo() {
        return this.trackInfo;
    }

    public boolean isCached() {
        return this.isCached;
    }
}
