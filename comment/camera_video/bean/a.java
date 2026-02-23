package com.xunmeng.pinduoduo.comment.camera_video.bean;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends VideoCodecConfig {
    @SerializedName("high_profile_switch")
    private final boolean e = com.xunmeng.pinduoduo.comment.utils.a.d();
    @SerializedName("high_codec_profile")
    private final boolean f = false;
    @SerializedName("key_frame_interval")

    /* renamed from: a  reason: collision with root package name */
    public final int f13506a = 1;
    @SerializedName("bpp")
    public final float b = 0.25f;
    @SerializedName("bit_rate")
    public final int c = 0;

    public boolean d() {
        return false;
    }
}
