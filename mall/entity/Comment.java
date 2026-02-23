package com.xunmeng.pinduoduo.mall.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Comment {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class PicturesEntity {
        public int height;
        public String url;
        public int width;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PicturesEntity)) {
                return false;
            }
            PicturesEntity picturesEntity = (PicturesEntity) obj;
            if (this.width != picturesEntity.width || this.height != picturesEntity.height) {
                return false;
            }
            String str = this.url;
            String str2 = picturesEntity.url;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            int i;
            String str = this.url;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            return (((i * 31) + this.width) * 31) + this.height;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class VideoEntity {
        @SerializedName("cover_image_url")
        private String coverImageUrl;
        @SerializedName(Consts.DURATION)
        private int duration;
        @SerializedName("height")
        private int height;
        @SerializedName("size")
        private long size;
        @SerializedName("transcode_url")
        private String transcodedUrl;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        private String url;
        @SerializedName("width")
        private int width;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoEntity)) {
                return false;
            }
            VideoEntity videoEntity = (VideoEntity) obj;
            if (this.width != videoEntity.width || this.height != videoEntity.height || !TextUtils.equals(this.url, videoEntity.url)) {
                return false;
            }
            return TextUtils.equals(this.transcodedUrl, videoEntity.transcodedUrl);
        }

        public int hashCode() {
            int i;
            String str = this.url;
            int i2 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            int i3 = i * 31;
            String str2 = this.transcodedUrl;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            }
            return ((((i3 + i2) * 31) + getWidth()) * 31) + getHeight();
        }

        public void setDuration(int i) {
            this.duration = i;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setSize(long j) {
            this.size = j;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public String getCoverImageUrl() {
            return this.coverImageUrl;
        }

        public int getHeight() {
            return this.height;
        }

        public long getSize() {
            return this.size;
        }

        public String getTranscodedUrl() {
            return this.transcodedUrl;
        }

        public String getUrl() {
            return this.url;
        }

        public int getWidth() {
            return this.width;
        }
    }
}
