package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;

/* loaded from: classes5.dex */
public final /* synthetic */ class k implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final GoodsEntity.GoodsMessageEntity c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(GoodsEntity.GoodsMessageEntity goodsMessageEntity) {
        return new k(goodsMessageEntity);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.setLogoPreview((JsonObject) obj);
    }

    private k(GoodsEntity.GoodsMessageEntity goodsMessageEntity) {
        this.c = goodsMessageEntity;
    }
}
