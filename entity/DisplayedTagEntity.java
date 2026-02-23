package com.xunmeng.pinduoduo.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DisplayedTagEntity {
    private int displayedTagType;
    private int switchDisplayedTagTypeAnim;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Builder {
        private int displayedTagType;
        private int switchDisplayedTagTypeAnim;

        public DisplayedTagEntity build() {
            return new DisplayedTagEntity(this);
        }

        private Builder() {
            this.displayedTagType = 0;
            this.switchDisplayedTagTypeAnim = 0;
        }

        public Builder setDisplayedTagType(int i) {
            this.displayedTagType = i;
            return this;
        }

        public Builder setSwitchDisplayedTagTypeAnim(int i) {
            this.switchDisplayedTagTypeAnim = i;
            return this;
        }
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    private DisplayedTagEntity(Builder builder) {
        this.displayedTagType = builder.displayedTagType;
        this.switchDisplayedTagTypeAnim = builder.switchDisplayedTagTypeAnim;
    }

    public void setDisplayedTagType(int i) {
        this.displayedTagType = i;
    }

    public void setSwitchDisplayedTagTypeAnim(int i) {
        this.switchDisplayedTagTypeAnim = i;
    }

    public int getDisplayedTagType() {
        return this.displayedTagType;
    }

    public int getSwitchDisplayedTagTypeAnim() {
        return this.switchDisplayedTagTypeAnim;
    }
}
