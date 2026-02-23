package com.xunmeng.pinduoduo.album.video.api.entity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public enum PlayType {
    UNKNOWN(-100),
    SEGMENT_SERVER(0),
    SEGMENT_CLIENT(1),
    SEGMENT_DEGRADE(2),
    FACESWAP_V2(3),
    FACESWAP_V3(4),
    FACESWAP_GAN(5),
    FACESWAP_SERVER(6),
    FACESWAP_DEGRADE(7),
    SERVER(8),
    NO_ALGORITHM(10);
    
    int value;

    PlayType(int i) {
        this.value = i;
    }

    public static PlayType transformFromInt(int i) {
        PlayType[] values;
        for (PlayType playType : values()) {
            if (i == playType.getValue()) {
                return playType;
            }
        }
        return UNKNOWN;
    }

    public void setValue(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
