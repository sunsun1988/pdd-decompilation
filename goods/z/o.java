package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o extends n.a<GoodsEntity.GalleryEntity> implements l {
    public static o a() {
        return new o();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<GoodsEntity.GalleryEntity> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new o(m(mVar.L.e()), str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        GoodsEntity.GalleryEntity galleryEntity = (GoodsEntity.GalleryEntity) this.t;
        if (galleryEntity == null) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(96520).o().p();
        if (com.xunmeng.pinduoduo.goods.util.j.v() && galleryEntity.getSimilarWearText() != null && galleryEntity.getSimilarWearUrl() != null) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(7342087).o().p();
        }
    }

    private o() {
    }

    private o(GoodsEntity.GalleryEntity galleryEntity, String str) {
        super(galleryEntity, str);
    }
}
