package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PropertyExtraSection {
    @SerializedName("images")
    private List<Images> images;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Images {
        @SerializedName("height")
        private float height;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        private String url;
        @SerializedName("width")
        private float width;

        public void setHeight(float f) {
            this.height = f;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setWidth(float f) {
            this.width = f;
        }

        public float getHeight() {
            return this.height;
        }

        public String getUrl() {
            return this.url;
        }

        public float getWidth() {
            return this.width;
        }
    }

    public void setImages(List<Images> list) {
        this.images = list;
    }

    public List<Images> getImages() {
        return this.images;
    }
}
