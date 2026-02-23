package com.xunmeng.pinduoduo.timeline.share.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsShareEntity {
    private JsonObject extra;
    private String id;
    @SerializedName("is_silence")
    private boolean isSilence;
    @SerializedName("pass_through")
    private JsonObject passThrough;
    @SerializedName("pxq_friends_info")
    private MomentsShareChatInfo pxqFriendsInfo;
    @SerializedName("thumb_url")
    private String thumbUrl;
    private String title;
    private int type;

    public JsonObject getExtra() {
        if (this.extra == null) {
            this.extra = new JsonObject();
        }
        return this.extra;
    }

    public JsonObject getPassThrough() {
        if (this.passThrough == null) {
            this.passThrough = new JsonObject();
        }
        return this.passThrough;
    }

    public MomentsShareChatInfo getPxqFriendsInfo() {
        if (this.pxqFriendsInfo == null) {
            this.pxqFriendsInfo = new MomentsShareChatInfo();
        }
        return this.pxqFriendsInfo;
    }

    public void setExtra(JsonObject jsonObject) {
        this.extra = jsonObject;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setPassThrough(JsonObject jsonObject) {
        this.passThrough = jsonObject;
    }

    public void setPxqFriendsInfo(MomentsShareChatInfo momentsShareChatInfo) {
        this.pxqFriendsInfo = momentsShareChatInfo;
    }

    public void setSilence(boolean z) {
        this.isSilence = z;
    }

    public void setThumbUrl(String str) {
        this.thumbUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getId() {
        return this.id;
    }

    public String getThumbUrl() {
        return this.thumbUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public boolean isSilence() {
        return this.isSilence;
    }
}
