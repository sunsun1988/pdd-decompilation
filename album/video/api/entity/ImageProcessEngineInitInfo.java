package com.xunmeng.pinduoduo.album.video.api.entity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ImageProcessEngineInitInfo {

    /* renamed from: a  reason: collision with root package name */
    private String f6285a;
    private int b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        public int f6286a;
        public String b;

        public static Builder builder() {
            return new Builder();
        }

        public ImageProcessEngineInitInfo build() {
            return new ImageProcessEngineInitInfo(this);
        }

        public void setBiztype(String str) {
            this.b = str;
        }

        public void setSceneId(int i) {
            this.f6286a = i;
        }

        public String getBiztype() {
            return this.b;
        }

        public int getSceneId() {
            return this.f6286a;
        }
    }

    public ImageProcessEngineInitInfo(Builder builder) {
        this.f6285a = builder.b;
        this.b = builder.f6286a;
    }

    public void setBizType(String str) {
        this.f6285a = str;
    }

    public void setScene(int i) {
        this.b = i;
    }

    public String getBizType() {
        return this.f6285a;
    }

    public int getScene() {
        return this.b;
    }
}
