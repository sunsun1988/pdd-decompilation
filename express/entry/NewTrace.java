package com.xunmeng.pinduoduo.express.entry;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NewTrace {
    @SerializedName("address")
    public String address;
    @SerializedName("clearance_desc")
    public String clearanceDesc;
    @SerializedName("info")
    public String info;
    @SerializedName("track_jump")
    public TraceJump jump;
    @SerializedName("people")
    public String people;
    @SerializedName("remark")
    public String remark;
    @SerializedName("status")
    public String status;
    @SerializedName("time")
    public String time;
    @SerializedName("track_subscribe")
    private TrackEvent trackBtnEvent;
    @SerializedName("track_events")
    public List<TrackEvent> trackEvents;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class TrackEvent {
        public static int SEND_TIMEOUT_PHONE_ALARM = 6;
        public static int UPDATE_TIMEOUT_JUMP_CHAT = 5;
        @SerializedName("event_desc")
        private String eventDesc;
        @SerializedName("jump_desc")
        private String jumpDesc;
        @SerializedName("jump_url")
        private String jumpUrl;
        @SerializedName("msg_type")
        private int msgType;
        @SerializedName("phone")
        private String phone;
        @SerializedName("sub_desc")
        private String subDesc;
        @SerializedName("sub_type")
        private int subType;

        public String getEventDesc() {
            return StringUtil.getNonNullString(this.eventDesc);
        }

        public String getJumpDesc() {
            return StringUtil.getNonNullString(this.jumpDesc);
        }

        public String getJumpUrl() {
            return StringUtil.getNonNullString(this.jumpUrl);
        }

        public void setNewTrackEvent(TrackEvent trackEvent) {
            this.subType = trackEvent.subType;
            this.eventDesc = trackEvent.getSubDesc();
            this.jumpDesc = null;
            this.subDesc = null;
        }

        public void setEventDesc(String str) {
            this.eventDesc = str;
        }

        public void setJumpDesc(String str) {
            this.jumpDesc = str;
        }

        public void setPhone(String str) {
            this.phone = str;
        }

        public void setSubDesc(String str) {
            this.subDesc = str;
        }

        public int getMsgType() {
            return this.msgType;
        }

        public String getPhone() {
            return this.phone;
        }

        public String getSubDesc() {
            return this.subDesc;
        }

        public int getSubType() {
            return this.subType;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class TraceJump {
        public static final int TYPE_JUMP_PHONE = 1;
        public static final int TYPE_JUMP_URL = 0;
        @SerializedName("jump_desc")
        private String jumpDesc;
        @SerializedName("type")
        private int jumpType;
        @SerializedName("jump_url")
        private String jumpUrl;

        public void setJumpDesc(String str) {
            this.jumpDesc = str;
        }

        public void setJumpType(int i) {
            this.jumpType = i;
        }

        public void setJumpUrl(String str) {
            this.jumpUrl = str;
        }

        public String getJumpDesc() {
            return this.jumpDesc;
        }

        public int getJumpType() {
            return this.jumpType;
        }

        public String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    public void setTrackBtnEvent(TrackEvent trackEvent) {
        this.trackBtnEvent = trackEvent;
    }

    public TrackEvent getTrackBtnEvent() {
        return this.trackBtnEvent;
    }
}
