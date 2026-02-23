package com.xunmeng.pinduoduo.timeline.share.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsShareChatInfo {
    private JsonObject data;
    @SerializedName("forbidden_group_chat")
    private boolean forbiddenGroupChat;
    @SerializedName("show_create_group")
    private boolean showCreateGroup;
    private int type;

    public JsonObject getData() {
        if (this.data == null) {
            this.data = new JsonObject();
        }
        return this.data;
    }

    public void setData(JsonObject jsonObject) {
        this.data = jsonObject;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }
}
