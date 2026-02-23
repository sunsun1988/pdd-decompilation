package com.xunmeng.pinduoduo.upload_base.entity;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.upload_base.interfaces.c;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UploadMessage extends a implements Serializable {
    public static com.android.efix.a efixTag = null;
    private static final long serialVersionUID = -2657474801539835094L;
    private int coverImageHeight;
    private int coverImageWidth;
    private String coverLocalPath;
    private String coverUrl;
    private int duration;
    private String imageId;
    private String musicId;
    private c progressCallback;
    private int status;
    private float videoSize;
    private String videoTime;

    public boolean equals(Object obj) {
        e c = d.c(new Object[]{obj}, this, efixTag, false, 17956);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return TextUtils.equals(this.imageId, ((UploadMessage) obj).imageId);
    }

    public int hashCode() {
        int i;
        int i2;
        e c = d.c(new Object[0], this, efixTag, false, 17957);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String str = this.imageId;
        if (str == null) {
            i = 0;
        } else {
            i = l.i(str);
        }
        int i3 = i * 31;
        if (this.content != null) {
            i2 = l.i(this.content);
        } else {
            i2 = 0;
        }
        return ((i3 + i2) * 31) + (this.url != null ? l.i(this.url) : 0);
    }

    public void setCoverImageHeight(int i) {
        this.coverImageHeight = i;
    }

    public void setCoverImageWidth(int i) {
        this.coverImageWidth = i;
    }

    public void setCoverLocalPath(String str) {
        this.coverLocalPath = str;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setImageId(String str) {
        this.imageId = str;
    }

    public void setMusicId(String str) {
        this.musicId = str;
    }

    public void setProgressCallback(c cVar) {
        this.progressCallback = cVar;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setVideoSize(float f) {
        this.videoSize = f;
    }

    public void setVideoTime(String str) {
        this.videoTime = str;
    }

    public int getCoverImageHeight() {
        return this.coverImageHeight;
    }

    public int getCoverImageWidth() {
        return this.coverImageWidth;
    }

    public String getCoverLocalPath() {
        return this.coverLocalPath;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getImageId() {
        return this.imageId;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public c getProgressCallback() {
        return this.progressCallback;
    }

    public int getStatus() {
        return this.status;
    }

    public float getVideoSize() {
        return this.videoSize;
    }

    public String getVideoTime() {
        return this.videoTime;
    }
}
