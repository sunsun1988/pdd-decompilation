package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TransparentInfo {
    @SerializedName("remind_user_infos")
    private List<RemindUser> remindUserList;
    @SerializedName("floating_layer_top_text")
    private String title;

    public List<RemindUser> getRemindUserList() {
        if (this.remindUserList == null) {
            this.remindUserList = new ArrayList(0);
        }
        return this.remindUserList;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class RemindUser {
        private String avatar;
        @SerializedName("display_name")
        private String displayName;
        @SerializedName("remind_reason")
        private String reasonRemind;
        private String scid;

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setDisplayName(String str) {
            this.displayName = str;
        }

        public void setReasonRemind(String str) {
            this.reasonRemind = str;
        }

        public void setScid(String str) {
            this.scid = str;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getReasonRemind() {
            return this.reasonRemind;
        }

        public String getScid() {
            return this.scid;
        }
    }

    public void setRemindUserList(List<RemindUser> list) {
        this.remindUserList = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getTitle() {
        return this.title;
    }
}
