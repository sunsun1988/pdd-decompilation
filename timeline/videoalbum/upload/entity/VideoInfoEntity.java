package com.xunmeng.pinduoduo.timeline.videoalbum.upload.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class VideoInfoEntity {
    private transient String albumType;
    private float duration;
    private transient String effectName;
    private String filter;
    @SerializedName("has_portrait")
    private boolean hasPortrait;
    @SerializedName("location_used")
    private boolean locationUsed;
    private String music;
    @SerializedName("pic_count")
    private int picCount;
    @SerializedName("pic_detail")
    private List<PicDetail> picDetailList;
    @SerializedName("similar_count")
    private int similarCount;
    private List<String> tags;
    @SerializedName("album_trace_id")
    private String traceId;
    private List<Integer> versionList;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class PicDetail {
        @SerializedName("height")
        private int height;
        @SerializedName("published")
        private boolean published;
        @SerializedName("self")
        private boolean self;
        @SerializedName("tags")
        private List<String> tags;
        @SerializedName("width")
        private int width;

        public String toString() {
            return "PicDetail{width=" + this.width + ", height=" + this.height + ", self=" + this.self + ", published=" + this.published + ", tags=" + this.tags + '}';
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setPublished(boolean z) {
            this.published = z;
        }

        public void setSelf(boolean z) {
            this.self = z;
        }

        public void setTags(List<String> list) {
            this.tags = list;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public List<String> getTags() {
            return this.tags;
        }

        public int getWidth() {
            return this.width;
        }

        public boolean isPublished() {
            return this.published;
        }

        public boolean isSelf() {
            return this.self;
        }
    }

    public void setDuration(long j) {
        this.duration = (float) j;
    }

    public String toString() {
        return "VideoInfoEntity{picCount=" + this.picCount + ", filter='" + this.filter + "', music='" + this.music + "', duration=" + this.duration + ", tags=" + this.tags + ", traceId='" + this.traceId + "', picDetailList=" + this.picDetailList + ", similarCount=" + this.similarCount + ", effectName='" + this.effectName + "', albumType='" + this.albumType + "', versionList=" + this.versionList + '}';
    }

    public void setAlbumType(String str) {
        this.albumType = str;
    }

    public void setEffectName(String str) {
        this.effectName = str;
    }

    public void setFilter(String str) {
        this.filter = str;
    }

    public void setHasPortrait(boolean z) {
        this.hasPortrait = z;
    }

    public void setLocationUsed(boolean z) {
        this.locationUsed = z;
    }

    public void setMusic(String str) {
        this.music = str;
    }

    public void setPicCount(int i) {
        this.picCount = i;
    }

    public void setPicDetailList(List<PicDetail> list) {
        this.picDetailList = list;
    }

    public void setSimilarCount(int i) {
        this.similarCount = i;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public void setVersionList(List<Integer> list) {
        this.versionList = list;
    }

    public String getAlbumType() {
        return this.albumType;
    }

    public float getDuration() {
        return this.duration;
    }

    public String getEffectName() {
        return this.effectName;
    }

    public String getFilter() {
        return this.filter;
    }

    public String getMusic() {
        return this.music;
    }

    public int getPicCount() {
        return this.picCount;
    }

    public List<PicDetail> getPicDetailList() {
        return this.picDetailList;
    }

    public int getSimilarCount() {
        return this.similarCount;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public List<Integer> getVersionList() {
        return this.versionList;
    }

    public boolean isHasPortrait() {
        return this.hasPortrait;
    }

    public boolean isLocationUsed() {
        return this.locationUsed;
    }
}
