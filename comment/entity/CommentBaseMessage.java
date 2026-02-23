package com.xunmeng.pinduoduo.comment.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.upload_base.entity.a;
import com.xunmeng.pinduoduo.upload_base.interfaces.c;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentBaseMessage extends a implements Serializable {
    private static final long serialVersionUID = -2657474801539835094L;
    private int coverImageHeight;
    private int coverImageWidth;
    private String coverLocalPath;
    private String coverUrl;
    private int duration;
    public String effectInfo;
    private String imageId;
    public String motionId;
    public String motionType;
    private String musicId;
    public String songId;
    private int status;
    public String stickerInfo;
    public int uploadErrorCode;
    public String uploadErrorMsg;
    public c uploadProgressCallback;
    private float videoSize;
    private String videoTime;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return TextUtils.equals(this.imageId, ((CommentBaseMessage) obj).imageId);
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.imageId;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = l.i(str);
        }
        int i4 = i * 31;
        if (this.content != null) {
            i2 = l.i(this.content);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        if (this.url != null) {
            i3 = l.i(this.url);
        }
        return i5 + i3;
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
