package com.xunmeng.pinduoduo.classification.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BackSearchEntity {
    private String clickGoodsId;
    private boolean discardFlag;
    private long exposureIdx;

    public void setClickGoodsId(String str) {
        this.clickGoodsId = str;
    }

    public void setDiscardFlag(boolean z) {
        this.discardFlag = z;
    }

    public void setExposureIdx(long j) {
        this.exposureIdx = j;
    }

    public String getClickGoodsId() {
        return this.clickGoodsId;
    }

    public long getExposureIdx() {
        return this.exposureIdx;
    }

    public boolean isDiscardFlag() {
        return this.discardFlag;
    }
}
