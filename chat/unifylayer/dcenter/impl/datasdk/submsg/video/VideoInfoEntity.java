package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoInfoEntity implements BaseInfo {
    private int duration;
    private String localPath;
    private Preview preview;
    private float size;
    private int status;
    @SerializedName("download_url")
    private String videoDownloadUrl;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class Preview {
        private Size size;
        private String url;

        public Size getSize() {
            if (this.size == null) {
                this.size = new Size(0, 0);
            }
            return this.size;
        }

        public Preview(String str, Size size) {
            this.url = str;
            this.size = size;
        }

        public void setSize(Size size) {
            this.size = size;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public Preview() {
        }

        public String getUrl() {
            return this.url;
        }
    }

    public Preview getPreview() {
        if (this.preview == null) {
            this.preview = new Preview();
        }
        return this.preview;
    }

    public String getVideoDownloadUrl() {
        if (this.videoDownloadUrl == null) {
            this.videoDownloadUrl = com.pushsdk.a.d;
        }
        return this.videoDownloadUrl;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setPreview(Preview preview) {
        this.preview = preview;
    }

    public void setSize(float f) {
        this.size = f;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setVideoDownloadUrl(String str) {
        this.videoDownloadUrl = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public float getSize() {
        return this.size;
    }

    public int getStatus() {
        return this.status;
    }
}
