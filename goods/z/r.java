package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.z.n;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends n.a<GoodsEntity.GalleryEntity> implements l {
    public static r c() {
        return new r();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    /* renamed from: a */
    public n.a<GoodsEntity.GalleryEntity> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        GoodsEntity.GalleryEntity m = m(mVar.L.f());
        if (m != null) {
            return new r(m, str);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(333330).o().p();
    }

    private r() {
    }

    public r(GoodsEntity.GalleryEntity galleryEntity, String str) {
        super(galleryEntity, str);
    }
}
