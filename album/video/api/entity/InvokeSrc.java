package com.xunmeng.pinduoduo.album.video.api.entity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public enum InvokeSrc {
    MAGIC_PHOTO_PUBLISH("publish"),
    MAGIC_PHOTO_PREVIEW("preview"),
    ACTION_PUBLISH("publish"),
    ACTION_PREVIEW("preview");
    
    private String value;

    InvokeSrc(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
