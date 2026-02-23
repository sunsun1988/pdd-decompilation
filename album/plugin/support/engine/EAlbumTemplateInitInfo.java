package com.xunmeng.pinduoduo.album.plugin.support.engine;

import com.xunmeng.effect.kirby.AlbumTemplateInitInfo;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EAlbumTemplateInitInfo {
    private String albumRenderPath;
    private int lottieIndex;
    private int recommendedImageCount;
    private float sloganOriginVideoDuration;
    private int userImageCount;

    public AlbumTemplateInitInfo toAlbumTemplateInitInfo() {
        AlbumTemplateInitInfo albumTemplateInitInfo = new AlbumTemplateInitInfo();
        albumTemplateInitInfo.setAlbumRenderPath(this.albumRenderPath);
        albumTemplateInitInfo.setUserImageCount(this.userImageCount);
        albumTemplateInitInfo.setRecommendedImageCount(this.recommendedImageCount);
        albumTemplateInitInfo.setLottieIndex(this.lottieIndex);
        albumTemplateInitInfo.setSloganOriginVideoDuration(this.sloganOriginVideoDuration);
        return albumTemplateInitInfo;
    }

    public void setAlbumRenderPath(String str) {
        this.albumRenderPath = str;
    }

    public void setLottieIndex(int i) {
        this.lottieIndex = i;
    }

    public void setRecommendedImageCount(int i) {
        this.recommendedImageCount = i;
    }

    public void setSloganOriginVideoDuration(float f) {
        this.sloganOriginVideoDuration = f;
    }

    public void setUserImageCount(int i) {
        this.userImageCount = i;
    }
}
