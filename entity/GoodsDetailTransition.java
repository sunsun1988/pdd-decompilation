package com.xunmeng.pinduoduo.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsDetailTransition {
    private boolean isSingle;
    private boolean singleGroupCard;
    private int sourceChannel;

    public String getSourceChannel() {
        return String.valueOf(this.sourceChannel);
    }

    public GoodsDetailTransition(boolean z, boolean z2) {
        this.isSingle = z;
        this.singleGroupCard = z2;
    }

    public void setSingle(boolean z) {
        this.isSingle = z;
    }

    public void setSingleGroupCard(boolean z) {
        this.singleGroupCard = z;
    }

    public void setSourceChannel(int i) {
        this.sourceChannel = i;
    }

    public GoodsDetailTransition() {
    }

    public boolean isSingle() {
        return this.isSingle;
    }

    public boolean isSingleGroupCard() {
        return this.singleGroupCard;
    }
}
