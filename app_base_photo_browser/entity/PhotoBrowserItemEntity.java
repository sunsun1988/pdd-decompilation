package com.xunmeng.pinduoduo.app_base_photo_browser.entity;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PhotoBrowserItemEntity implements Serializable {
    private Bitmap currentBitmap;
    private String effectUrl;
    private Object extraInfo;
    private String imgUrl;
    private PhotoBrowserItemConfig itemConfig;
    private String outputPath;
    private String videoUrl;
    private ViewAttrs viewAttrs;
    private int imageLoadState = 0;
    private int currentVideoTime = -1;
    private boolean muteState = true;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PhotoBrowserItemEntity photoBrowserItemEntity = (PhotoBrowserItemEntity) obj;
        return q.a(this.imgUrl, photoBrowserItemEntity.imgUrl) && q.a(this.videoUrl, photoBrowserItemEntity.videoUrl);
    }

    public int hashCode() {
        return q.c(this.imgUrl, this.videoUrl);
    }

    public boolean isImageLoadStateSuccess() {
        if (this.imageLoadState == 2) {
            return true;
        }
        return false;
    }

    public boolean isImageValid() {
        return !TextUtils.isEmpty(this.imgUrl);
    }

    public boolean isVideoValid() {
        return !TextUtils.isEmpty(this.videoUrl);
    }

    public PhotoBrowserItemEntity setItemConfig(PhotoBrowserItemConfig photoBrowserItemConfig) {
        this.itemConfig = photoBrowserItemConfig;
        if (photoBrowserItemConfig != null) {
            setImgUrl(photoBrowserItemConfig.getImgUrl());
            setVideoUrl(photoBrowserItemConfig.getVideoUrl());
            setViewAttrs(photoBrowserItemConfig.getViewAttrs());
            setCurrentVideoTime(photoBrowserItemConfig.getCurrentVideoTime());
            setMuteState(photoBrowserItemConfig.isMuteState());
            setEffectUrl(photoBrowserItemConfig.getEffectInfo());
            setOutputPath(photoBrowserItemConfig.getOutputPath());
        }
        return this;
    }

    public PhotoBrowserItemEntity() {
    }

    public PhotoBrowserItemEntity(PhotoBrowserItemConfig photoBrowserItemConfig) {
        setItemConfig(photoBrowserItemConfig);
    }

    public boolean isImageAndVideoValid() {
        if (isVideoValid() && isImageValid()) {
            return true;
        }
        return false;
    }

    public void setCurrentBitmap(Bitmap bitmap) {
        this.currentBitmap = bitmap;
    }

    public void setCurrentVideoTime(int i) {
        this.currentVideoTime = i;
    }

    public void setEffectUrl(String str) {
        this.effectUrl = str;
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public PhotoBrowserItemEntity setImageLoadState(int i) {
        this.imageLoadState = i;
        return this;
    }

    public PhotoBrowserItemEntity setImgUrl(String str) {
        this.imgUrl = str;
        return this;
    }

    public void setMuteState(boolean z) {
        this.muteState = z;
    }

    public void setOutputPath(String str) {
        this.outputPath = str;
    }

    public PhotoBrowserItemEntity setVideoUrl(String str) {
        this.videoUrl = str;
        return this;
    }

    public PhotoBrowserItemEntity setViewAttrs(ViewAttrs viewAttrs) {
        this.viewAttrs = viewAttrs;
        return this;
    }

    public Bitmap getCurrentBitmap() {
        return this.currentBitmap;
    }

    public int getCurrentVideoTime() {
        return this.currentVideoTime;
    }

    public String getEffectUrl() {
        return this.effectUrl;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public int getImageLoadState() {
        return this.imageLoadState;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public PhotoBrowserItemConfig getItemConfig() {
        return this.itemConfig;
    }

    public String getOutputPath() {
        return this.outputPath;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public ViewAttrs getViewAttrs() {
        return this.viewAttrs;
    }

    public boolean isMuteState() {
        return this.muteState;
    }
}
