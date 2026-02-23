package com.xunmeng.pinduoduo.image_search.api.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class JumpProps {
    private String ext;
    private String goodsId;
    private int imageHeight;
    private int imageWidth;
    private boolean needImageRotation;
    private String prUrl;
    private String saveFilePath;
    private String sceneId;
    private String searchMet;
    private boolean showErrorToast = true;
    private boolean showTransition;
    private String source;

    public JumpProps setImageDimension(int i, int i2) {
        this.imageWidth = i;
        this.imageHeight = i2;
        return this;
    }

    public JumpProps setExt(String str) {
        this.ext = str;
        return this;
    }

    public JumpProps setGoodsId(String str) {
        this.goodsId = str;
        return this;
    }

    public JumpProps setNeedImageRotation(boolean z) {
        this.needImageRotation = z;
        return this;
    }

    public JumpProps setPrUrl(String str) {
        this.prUrl = str;
        return this;
    }

    public JumpProps setSaveFilePath(String str) {
        this.saveFilePath = str;
        return this;
    }

    public JumpProps setSceneId(String str) {
        this.sceneId = str;
        return this;
    }

    public JumpProps setSearchMet(String str) {
        this.searchMet = str;
        return this;
    }

    public JumpProps setShowErrorToast(boolean z) {
        this.showErrorToast = z;
        return this;
    }

    public JumpProps setShowTransition(boolean z) {
        this.showTransition = z;
        return this;
    }

    public JumpProps setSource(String str) {
        this.source = str;
        return this;
    }

    public String getExt() {
        return this.ext;
    }

    public String getGoodsId() {
        return this.goodsId;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public String getPrUrl() {
        return this.prUrl;
    }

    public String getSaveFilePath() {
        return this.saveFilePath;
    }

    public String getSceneId() {
        return this.sceneId;
    }

    public String getSearchMet() {
        return this.searchMet;
    }

    public String getSource() {
        return this.source;
    }

    public boolean isNeedImageRotation() {
        return this.needImageRotation;
    }

    public boolean isShowErrorToast() {
        return this.showErrorToast;
    }

    public boolean isShowTransition() {
        return this.showTransition;
    }
}
