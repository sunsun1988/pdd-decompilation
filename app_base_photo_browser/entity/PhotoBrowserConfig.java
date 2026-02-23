package com.xunmeng.pinduoduo.app_base_photo_browser.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PhotoBrowserConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<PhotoBrowserConfig> CREATOR = new Parcelable.Creator<PhotoBrowserConfig>() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public PhotoBrowserConfig createFromParcel(Parcel parcel) {
            return new PhotoBrowserConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public PhotoBrowserConfig[] newArray(int i) {
            return new PhotoBrowserConfig[i];
        }
    };
    private List<PhotoBrowserItemConfig> dataList;
    private int defaultDataIndex;
    private String effectBiz;
    private boolean enableDrag;
    private boolean enablePagerLoop;
    private boolean enableVideoAutoPlay;
    private boolean enableVideoLoop;
    private int errorDrawableResId;
    private String sceneId;
    private boolean showIndexTitle;
    private int transitionType;
    private String videoBusinessId;
    private String videoSubBusinessId;
    private List<ViewAttrs> viewAttrsList;

    public static PhotoBrowserConfig newInstance() {
        return new PhotoBrowserConfig();
    }

    public List<PhotoBrowserItemConfig> getDataList() {
        List<PhotoBrowserItemConfig> list = this.dataList;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public String getEffectBiz() {
        return StringUtil.opt(this.effectBiz, a.d);
    }

    public String getVideoBusinessId() {
        return StringUtil.opt(this.videoBusinessId, a.d);
    }

    public String getVideoSubBusinessId() {
        return StringUtil.opt(this.videoSubBusinessId, a.d);
    }

    public List<ViewAttrs> getViewAttrsList() {
        List<ViewAttrs> list = this.viewAttrsList;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enablePagerLoop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableVideoLoop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableVideoAutoPlay ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.defaultDataIndex);
        parcel.writeByte(this.enableDrag ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.dataList);
        parcel.writeTypedList(this.viewAttrsList);
        parcel.writeInt(this.transitionType);
        parcel.writeInt(this.errorDrawableResId);
        parcel.writeString(this.sceneId);
        parcel.writeString(this.videoBusinessId);
        parcel.writeString(this.videoSubBusinessId);
        parcel.writeString(this.effectBiz);
    }

    public PhotoBrowserConfig() {
        this.enablePagerLoop = false;
        this.enableVideoLoop = false;
        this.enableVideoAutoPlay = false;
        this.defaultDataIndex = 0;
        this.enableDrag = true;
        this.transitionType = 1;
        this.showIndexTitle = true;
    }

    protected PhotoBrowserConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.enablePagerLoop = false;
        this.enableVideoLoop = false;
        this.enableVideoAutoPlay = false;
        this.defaultDataIndex = 0;
        this.enableDrag = true;
        this.transitionType = 1;
        this.showIndexTitle = true;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enablePagerLoop = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableVideoLoop = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableVideoAutoPlay = z3;
        this.defaultDataIndex = parcel.readInt();
        this.enableDrag = parcel.readByte() != 0;
        this.dataList = parcel.createTypedArrayList(PhotoBrowserItemConfig.CREATOR);
        this.viewAttrsList = parcel.createTypedArrayList(ViewAttrs.CREATOR);
        this.transitionType = parcel.readInt();
        this.errorDrawableResId = parcel.readInt();
        this.sceneId = parcel.readString();
        this.videoBusinessId = parcel.readString();
        this.videoSubBusinessId = parcel.readString();
        this.effectBiz = parcel.readString();
    }

    public PhotoBrowserConfig setDataList(List<PhotoBrowserItemConfig> list) {
        this.dataList = list;
        return this;
    }

    public PhotoBrowserConfig setDefaultDataIndex(int i) {
        this.defaultDataIndex = i;
        return this;
    }

    public void setEffectBiz(String str) {
        this.effectBiz = str;
    }

    public PhotoBrowserConfig setEnableDrag(boolean z) {
        this.enableDrag = z;
        return this;
    }

    public PhotoBrowserConfig setEnablePagerLoop(boolean z) {
        this.enablePagerLoop = z;
        return this;
    }

    public PhotoBrowserConfig setEnableVideoAutoPlay(boolean z) {
        this.enableVideoAutoPlay = z;
        return this;
    }

    public PhotoBrowserConfig setEnableVideoLoop(boolean z) {
        this.enableVideoLoop = z;
        return this;
    }

    public void setErrorDrawableResId(int i) {
        this.errorDrawableResId = i;
    }

    public void setSceneId(String str) {
        this.sceneId = str;
    }

    public void setShowIndexTitle(boolean z) {
        this.showIndexTitle = z;
    }

    public PhotoBrowserConfig setTransitionType(int i) {
        this.transitionType = i;
        return this;
    }

    public void setVideoBusinessId(String str) {
        this.videoBusinessId = str;
    }

    public void setVideoSubBusinessId(String str) {
        this.videoSubBusinessId = str;
    }

    public PhotoBrowserConfig setViewAttrsList(List<ViewAttrs> list) {
        this.viewAttrsList = list;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDefaultDataIndex() {
        return this.defaultDataIndex;
    }

    public int getErrorDrawableResId() {
        return this.errorDrawableResId;
    }

    public String getSceneId() {
        return this.sceneId;
    }

    public int getTransitionType() {
        return this.transitionType;
    }

    public boolean isEnableDrag() {
        return this.enableDrag;
    }

    public boolean isEnablePagerLoop() {
        return this.enablePagerLoop;
    }

    public boolean isEnableVideoAutoPlay() {
        return this.enableVideoAutoPlay;
    }

    public boolean isEnableVideoLoop() {
        return this.enableVideoLoop;
    }

    public boolean isShowIndexTitle() {
        return this.showIndexTitle;
    }
}
