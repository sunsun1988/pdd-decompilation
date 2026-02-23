package com.xunmeng.pinduoduo.album.video.api.entity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FaceSwapConfigPayload {

    /* renamed from: a  reason: collision with root package name */
    private PlayType f6284a;
    private String b;

    public static PlayType transformPlayTypeForAlbumEngineServer(int i) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return PlayType.UNKNOWN;
                }
                return PlayType.FACESWAP_GAN;
            }
            return PlayType.FACESWAP_V3;
        }
        return PlayType.FACESWAP_V2;
    }

    public String toString() {
        return "FaceSwapConfigPayload{faceSwapType=" + this.f6284a + ", originUrl='" + this.b + "'}";
    }

    public FaceSwapConfigPayload() {
        this.f6284a = PlayType.UNKNOWN;
    }

    public FaceSwapConfigPayload(int i) {
        this.f6284a = PlayType.UNKNOWN;
        this.f6284a = transformSwapTypeToPlayType(i);
    }

    public FaceSwapConfigPayload(PlayType playType) {
        this.f6284a = PlayType.UNKNOWN;
        this.f6284a = playType;
    }

    public static PlayType transformSwapTypeToPlayType(int i) {
        return PlayType.transformFromInt(i);
    }

    public void setFaceSwapType(PlayType playType) {
        this.f6284a = playType;
    }

    public void setOriginUrl(String str) {
        this.b = str;
    }

    public PlayType getFaceSwapType() {
        return this.f6284a;
    }

    public String getOriginUrl() {
        return this.b;
    }
}
