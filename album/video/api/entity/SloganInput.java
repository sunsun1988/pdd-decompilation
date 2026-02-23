package com.xunmeng.pinduoduo.album.video.api.entity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SloganInput {

    /* renamed from: a  reason: collision with root package name */
    private String f6294a;
    private String b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f6295a;
        public String b;

        public static Builder builder() {
            return new Builder();
        }

        public SloganInput build() {
            return new SloganInput(this);
        }

        public Builder setAvatar(String str) {
            this.f6295a = str;
            return this;
        }

        public Builder setNickname(String str) {
            this.b = str;
            return this;
        }

        public String getAvatar() {
            return this.f6295a;
        }

        public String getNickname() {
            return this.b;
        }
    }

    public SloganInput(Builder builder) {
        this.f6294a = builder.f6295a;
        this.b = builder.b;
    }

    public void setAvatar(String str) {
        this.f6294a = str;
    }

    public void setNickname(String str) {
        this.b = str;
    }

    public String getAvatar() {
        return this.f6294a;
    }

    public String getNickname() {
        return this.b;
    }
}
