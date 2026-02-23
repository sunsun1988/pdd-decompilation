package com.xunmeng.pinduoduo.timeline.videoalbum.upload.entity;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UploadVideoInputBean {
    private static final String TAG = "UploadVideoInputBean";
    private int entranceSource;
    private int publishSceneId;
    private String publishSceneIdV2;

    public void setEntranceSource(int i) {
        this.entranceSource = i;
    }

    public void setPublishSceneId(int i) {
        this.publishSceneId = i;
    }

    public void setPublishSceneIdV2(String str) {
        this.publishSceneIdV2 = str;
    }

    public int getEntranceSource() {
        return this.entranceSource;
    }

    public int getPublishSceneId() {
        return this.publishSceneId;
    }

    public String getPublishSceneIdV2() {
        return this.publishSceneIdV2;
    }
}
