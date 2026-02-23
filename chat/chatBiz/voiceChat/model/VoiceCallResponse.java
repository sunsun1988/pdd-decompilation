package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.response.SuccessResponse;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class VoiceCallResponse extends SuccessResponse {
    public CallResult result;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class CallResult {
        String ring_timeout;
        String room_id;
        String room_name;
        String room_pin;
        @SerializedName("user_mapping")
        List<h> userMapping;
    }
}
