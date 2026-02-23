package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoInfoEntity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatVideoInfoEntity extends VideoInfoEntity {
    @SerializedName("duration_ms")
    private long durationMs;
    @SerializedName("expire_time")
    private long expireTime;
    @SerializedName("speak_start_time")
    private int speakStartTime;
    @SerializedName("thumb_data")
    private String thumbData;

    public void setDurationMs(long j) {
        this.durationMs = j;
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
    }

    public void setSpeakStartTime(int i) {
        this.speakStartTime = i;
    }

    public void setThumbData(String str) {
        this.thumbData = str;
    }

    public long getDurationMs() {
        return this.durationMs;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public int getSpeakStartTime() {
        return this.speakStartTime;
    }

    public String getThumbData() {
        return this.thumbData;
    }
}
