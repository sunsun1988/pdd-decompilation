package com.xunmeng.pinduoduo.album.video.api.entity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ImageProcessOutput {

    /* renamed from: a  reason: collision with root package name */
    private String f6287a;
    private String b;
    private PlayType c;
    private String d;
    private boolean e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f6288a;
        public String b;
        public PlayType c = PlayType.UNKNOWN;
        public String d;
        public boolean e;

        public static Builder builder() {
            return new Builder();
        }

        public ImageProcessOutput build() {
            return new ImageProcessOutput(this);
        }

        public Builder setBosGrayResult(boolean z) {
            this.e = z;
            return this;
        }

        public Builder setFaceSwapType(PlayType playType) {
            this.c = playType;
            return this;
        }

        public Builder setOriginUrl(String str) {
            this.d = str;
            return this;
        }

        public Builder setPath(String str) {
            this.b = str;
            return this;
        }

        public Builder setUrl(String str) {
            this.f6288a = str;
            return this;
        }

        public PlayType getFaceSwapType() {
            return this.c;
        }

        public String getOriginUrl() {
            return this.d;
        }

        public String getPath() {
            return this.b;
        }

        public String getUrl() {
            return this.f6288a;
        }

        public boolean isBosGrayResult() {
            return this.e;
        }
    }

    public String toString() {
        return "ImageProcessOutput{url='" + this.f6287a + "', path='" + this.b + "', faceSwapType=" + this.c + ", originUrl='" + this.d + "', bosGrayResult=" + this.e + '}';
    }

    public ImageProcessOutput(Builder builder) {
        this.c = PlayType.UNKNOWN;
        if (builder != null) {
            this.f6287a = builder.f6288a;
            this.b = builder.b;
            this.d = builder.d;
            this.c = builder.c;
            this.e = builder.e;
        }
    }

    public void setBosGrayResult(boolean z) {
        this.e = z;
    }

    public void setFaceSwapType(PlayType playType) {
        this.c = playType;
    }

    public void setOriginUrl(String str) {
        this.d = str;
    }

    public void setPath(String str) {
        this.b = str;
    }

    public void setUrl(String str) {
        this.f6287a = str;
    }

    public PlayType getFaceSwapType() {
        return this.c;
    }

    public String getOriginUrl() {
        return this.d;
    }

    public String getPath() {
        return this.b;
    }

    public String getUrl() {
        return this.f6287a;
    }

    public boolean isBosGrayResult() {
        return this.e;
    }
}
