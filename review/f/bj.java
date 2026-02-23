package com.xunmeng.pinduoduo.review.f;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import uk.co.senab.photoview.d;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bj extends com.xunmeng.pinduoduo.app_base_photo_browser.c.b {
    public void b(final PhotoBrowserItemEntity photoBrowserItemEntity, PhotoBrowserConfig photoBrowserConfig, final com.xunmeng.pinduoduo.app_base_photo_browser.d.d dVar, final int i, final com.xunmeng.pinduoduo.app_base_photo_browser.b.b bVar) {
        if (photoBrowserItemEntity == null) {
            return;
        }
        if (photoBrowserItemEntity.isImageValid()) {
            GlideUtils.with(this.itemView.getContext()).load(photoBrowserItemEntity.getImgUrl()).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.review.f.bj.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    photoBrowserItemEntity.setImageLoadState(1);
                    bj.this.q.setVisibility(8);
                    bj.this.u(photoBrowserItemEntity);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    photoBrowserItemEntity.setImageLoadState(2);
                    bj.this.q.setVisibility(0);
                    bj.this.u(photoBrowserItemEntity);
                    return false;
                }
            }).error(photoBrowserConfig.getErrorDrawableResId()).into(this.q);
        } else {
            this.q.setVisibility(8);
        }
        boolean z = false;
        if (dVar != null) {
            z = dVar.onAnimationIn(i, this, photoBrowserItemEntity, bVar);
        }
        if (!z && v(photoBrowserItemEntity)) {
            w(photoBrowserItemEntity);
        } else {
            u(photoBrowserItemEntity);
        }
        this.q.setOnViewTapListener(new d.f() { // from class: com.xunmeng.pinduoduo.review.f.bj.2
            @Override // uk.co.senab.photoview.d.f
            public void onViewTap(View view, float f, float f2) {
                com.xunmeng.pinduoduo.app_base_photo_browser.d.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.onAnimationOut(i, bj.this, photoBrowserItemEntity, bVar);
                }
            }
        });
        this.q.setOnPhotoTapListener(new d.InterfaceC0967d() { // from class: com.xunmeng.pinduoduo.review.f.bj.3
            @Override // uk.co.senab.photoview.d.InterfaceC0967d
            public void e(View view, float f, float f2) {
                com.xunmeng.pinduoduo.app_base_photo_browser.d.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.onAnimationOut(i, bj.this, photoBrowserItemEntity, bVar);
                }
            }
        });
    }

    public static bj a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new bj(layoutInflater.inflate(R.layout.pdd_res_0x7f0c00b4, viewGroup, false));
    }

    public bj(View view) {
        super(view);
    }
}
