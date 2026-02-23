package com.xunmeng.pinduoduo.app_base_photo_browser.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PhotoBrowserItemConfig implements Parcelable {
    public static final Parcelable.Creator<PhotoBrowserItemConfig> CREATOR = new Parcelable.Creator<PhotoBrowserItemConfig>() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public PhotoBrowserItemConfig createFromParcel(Parcel parcel) {
            return new PhotoBrowserItemConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public PhotoBrowserItemConfig[] newArray(int i) {
            return new PhotoBrowserItemConfig[i];
        }
    };
    private int currentVideoTime;
    private String effectInfo;
    private int height;
    private String imgUrl;
    private boolean muteState = true;
    private String outputPath;
    private String videoUrl;
    private ViewAttrs viewAttrs;
    private int width;

    public void setCurrentTime(int i) {
        if (i < 0) {
            i = -1;
        }
        this.currentVideoTime = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.videoUrl);
        parcel.writeParcelable(this.viewAttrs, i);
        parcel.writeInt(this.currentVideoTime);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.effectInfo);
        parcel.writeString(this.outputPath);
    }

    public PhotoBrowserItemConfig() {
    }

    protected PhotoBrowserItemConfig(Parcel parcel) {
        this.imgUrl = parcel.readString();
        this.videoUrl = parcel.readString();
        this.viewAttrs = (ViewAttrs) parcel.readParcelable(ViewAttrs.class.getClassLoader());
        this.currentVideoTime = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.effectInfo = parcel.readString();
        this.outputPath = parcel.readString();
    }

    public PhotoBrowserItemConfig setEffectInfo(String str) {
        this.effectInfo = str;
        return this;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public PhotoBrowserItemConfig setImgUrl(String str) {
        this.imgUrl = str;
        return this;
    }

    public void setMuteState(boolean z) {
        this.muteState = z;
    }

    public PhotoBrowserItemConfig setOutputPath(String str) {
        this.outputPath = str;
        return this;
    }

    public PhotoBrowserItemConfig setVideoUrl(String str) {
        this.videoUrl = str;
        return this;
    }

    public PhotoBrowserItemConfig setViewAttrs(ViewAttrs viewAttrs) {
        this.viewAttrs = viewAttrs;
        return this;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public static Parcelable.Creator<PhotoBrowserItemConfig> getCREATOR() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCurrentVideoTime() {
        return this.currentVideoTime;
    }

    public String getEffectInfo() {
        return this.effectInfo;
    }

    public int getHeight() {
        return this.height;
    }

    public String getImgUrl() {
        return this.imgUrl;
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

    public int getWidth() {
        return this.width;
    }

    public boolean isMuteState() {
        return this.muteState;
    }
}
