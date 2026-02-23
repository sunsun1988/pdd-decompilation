package com.xunmeng.pinduoduo.mall.entity;

import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallDynamicViewEntity extends DynamicViewEntity {
    private int cardType;
    private int idx;
    private int viewHeight;
    private int viewWidth;

    public void setCardType(int i) {
        this.cardType = i;
    }

    public void setIdx(int i) {
        this.idx = i;
    }

    public void setViewHeight(int i) {
        this.viewHeight = i;
    }

    public void setViewWidth(int i) {
        this.viewWidth = i;
    }

    public int getCardType() {
        return this.cardType;
    }

    public int getIdx() {
        return this.idx;
    }

    public int getViewHeight() {
        return this.viewHeight;
    }

    public int getViewWidth() {
        return this.viewWidth;
    }
}
