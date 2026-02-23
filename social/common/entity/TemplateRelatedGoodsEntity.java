package com.xunmeng.pinduoduo.social.common.entity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TemplateRelatedGoodsEntity {
    private String goodsId;
    private String mallId;
    private String orientation;

    public static TemplateRelatedGoodsEntity patchTemplateRelatedGoodsEntity(String str, String str2, String str3) {
        TemplateRelatedGoodsEntity templateRelatedGoodsEntity = new TemplateRelatedGoodsEntity();
        templateRelatedGoodsEntity.setGoodsId(str);
        templateRelatedGoodsEntity.setMallId(str2);
        templateRelatedGoodsEntity.setOrientation(str3);
        return templateRelatedGoodsEntity;
    }

    public void setGoodsId(String str) {
        this.goodsId = str;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    public void setOrientation(String str) {
        this.orientation = str;
    }

    public String getGoodsId() {
        return this.goodsId;
    }

    public String getMallId() {
        return this.mallId;
    }

    public String getOrientation() {
        return this.orientation;
    }
}
