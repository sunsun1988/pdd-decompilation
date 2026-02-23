package com.xunmeng.pinduoduo.chat.biz.emotion.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.Emoticon;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AssociateGif {
    private String description;
    private String id;
    @SerializedName("img_info")
    private ImgInfo imgInfo;
    @SerializedName("resource_id")
    private String resourceId;

    public static Emoticon convertToEmoticon(AssociateGif associateGif) {
        Emoticon emoticon = new Emoticon();
        emoticon.setDescription("表情");
        emoticon.setResourceId(associateGif.getResourceId());
        emoticon.setId(associateGif.getId());
        if (associateGif.getImgInfo() != null) {
            Emoticon.ImgInfo imgInfo = new Emoticon.ImgInfo();
            imgInfo.setUrl(associateGif.getImgInfo().getUrl());
            imgInfo.setWidth(associateGif.getImgInfo().getWidth());
            imgInfo.setHeight(associateGif.getImgInfo().getHeight());
            imgInfo.setSize(associateGif.getImgInfo().getSize());
            emoticon.setImgInfo(imgInfo);
        }
        return emoticon;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ImgInfo {
        private int height;
        private int size;
        private String url;
        private int width;

        public void setHeight(int i) {
            this.height = i;
        }

        public void setSize(int i) {
            this.size = i;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public int getSize() {
            return this.size;
        }

        public String getUrl() {
            return this.url;
        }

        public int getWidth() {
            return this.width;
        }
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setImgInfo(ImgInfo imgInfo) {
        this.imgInfo = imgInfo;
    }

    public void setResourceId(String str) {
        this.resourceId = str;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.id;
    }

    public ImgInfo getImgInfo() {
        return this.imgInfo;
    }

    public String getResourceId() {
        return this.resourceId;
    }
}
