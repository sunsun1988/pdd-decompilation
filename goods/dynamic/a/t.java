package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.service.video.a.a;
import com.xunmeng.pinduoduo.util.ItemFlex;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public void d(RecyclerView.ViewHolder viewHolder, int i, ItemFlex itemFlex, com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        GoodsViewModel ac;
        int i2;
        a.C0673a c0673a;
        if (!(viewHolder instanceof com.xunmeng.pinduoduo.goods.service.video.a.a)) {
            return;
        }
        com.xunmeng.pinduoduo.goods.service.video.a.a aVar = (com.xunmeng.pinduoduo.goods.service.video.a.a) viewHolder;
        int c = com.xunmeng.pinduoduo.goods.util.q.c(itemFlex, i, 16454912);
        if (productDetailFragment == null || (ac = productDetailFragment.ac()) == null) {
            return;
        }
        if (c >= 0 && mVar != null && c < com.xunmeng.pinduoduo.aop_defensor.l.u(mVar.L.f())) {
            GoodsEntity.GalleryEntity galleryEntity = (GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(mVar.L.f(), c);
            if (galleryEntity != null) {
                if (aVar.itemView.getTag(R.id.pdd_res_0x7f090827) instanceof a.C0673a) {
                    c0673a = (a.C0673a) aVar.itemView.getTag(R.id.pdd_res_0x7f090827);
                } else {
                    c0673a = new a.C0673a();
                    aVar.itemView.setTag(R.id.pdd_res_0x7f090827, c0673a);
                }
                c0673a.f16163a = galleryEntity.getId();
                c0673a.b = galleryEntity.getUrl();
                c0673a.c = galleryEntity.getVideo_url();
                c0673a.e = galleryEntity.getHeight();
                c0673a.d = galleryEntity.getWidth();
                PostcardExt X = productDetailFragment.X();
                if (X != null && X.isCardStyle()) {
                    ac.getNewLongVideoService().setAudioFocusPriority(X.getAudioFocusPriority());
                }
                ac.getNewLongVideoService().setVideo(c0673a, c, aVar);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("onBind, dataPos = ");
        sb.append(c);
        sb.append(", longVideoSize = ");
        if (mVar != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(mVar.L.f());
        } else {
            i2 = 0;
        }
        sb.append(i2);
        Logger.logE("VideoSectionBinder", sb.toString(), "0");
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return com.xunmeng.pinduoduo.goods.z.r.c();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        GoodsViewModel ac;
        ProductDetailFragment m = m();
        if (m != null && m.ac() != null && (ac = m.ac()) != null) {
            RecyclerView.ViewHolder createLongVideo = ac.getNewLongVideoService().createLongVideo(viewGroup, layoutInflater);
            ac.observeSceneEvent(new com.xunmeng.pinduoduo.goods.aa.c(ac.getNewLongVideoService()));
            return createLongVideo;
        }
        return null;
    }
}
