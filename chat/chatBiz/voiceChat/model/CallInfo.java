package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CallInfo {
    public static final int MULTI_CHAT = 1;
    public static final int MULTI_VIDEO_CHAT = 3;
    public static final int SINGLE_CHAT = 0;
    public static final int UNKNOWN_CHAT = -1;
    public static final int VIDEO_CHAT = 2;
    public String bizSelfUid;
    public int chatTypeId;
    public transient boolean isCallIn;
    public String selfRoomUserId;
    public String target_avatar;
    public String target_conv_id;
    public String target_name;
    public int rtcCallType = 0;
    public int bizType = 1;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f10646a;
        public String b;
        public String c;
    }

    public static a createCallTargetUser(String str, String str2, String str3) {
        a aVar = new a();
        aVar.f10646a = str;
        aVar.b = str2;
        aVar.c = str3;
        return aVar;
    }

    public String getRtcDefinedService() {
        if (this.bizType == 2) {
            return "api/rtcim";
        }
        return "api/rtc-ctb/voip";
    }

    public boolean needLocalCamera() {
        if (this.bizType == 2) {
            return true;
        }
        return false;
    }

    public CallInfo() {
    }

    public CallInfo(a aVar) {
        this.target_conv_id = aVar.c;
        this.target_avatar = aVar.b;
        this.target_name = aVar.f10646a;
    }
}
