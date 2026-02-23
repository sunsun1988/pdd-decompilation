package com.xunmeng.pinduoduo.comment.camera_video.bean;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoCodecTopConfig {
    @SerializedName("common_encode")
    private JsonObject commonEncodeConfig;
    @SerializedName("hw_h264_encode")
    public JsonObject hwH264EncodeConfig;
    @SerializedName("sw_h264_encode")
    public JsonObject softH264EncodeConfig;
    private final transient boolean software264CodecSwitch = com.xunmeng.pinduoduo.comment.utils.a.f();
    @SerializedName("encode_type")
    public int encodeType = 0;

    public boolean isUseSW264Encode() {
        if (this.encodeType == 1 && this.software264CodecSwitch) {
            return true;
        }
        return false;
    }

    public void mergeCommonConfig() {
        JsonObject jsonObject = this.commonEncodeConfig;
        if (jsonObject != null) {
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey())) {
                    JsonObject jsonObject2 = this.softH264EncodeConfig;
                    if (jsonObject2 != null && !jsonObject2.has(entry.getKey())) {
                        this.softH264EncodeConfig.add(entry.getKey(), entry.getValue());
                    }
                    JsonObject jsonObject3 = this.hwH264EncodeConfig;
                    if (jsonObject3 != null && !jsonObject3.has(entry.getKey())) {
                        this.hwH264EncodeConfig.add(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
    }

    public JsonObject getChosenConfig() {
        if (isUseSW264Encode()) {
            return this.softH264EncodeConfig;
        }
        return this.hwH264EncodeConfig;
    }

    public VideoCodecConfig getChosenConfigInstance() {
        if (isUseSW264Encode()) {
            return (VideoCodecConfig) JSONFormatUtils.fromJson(this.softH264EncodeConfig, b.class);
        }
        return (VideoCodecConfig) JSONFormatUtils.fromJson(this.hwH264EncodeConfig, a.class);
    }
}
