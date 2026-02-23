package com.xunmeng.pinduoduo.app_base_photo_browser.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_photo_browser.d.d;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import uk.co.senab.photoview.PhotoView;
import uk.co.senab.photoview.d;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends SimpleHolder<PhotoBrowserItemEntity> {

    /* renamed from: a  reason: collision with root package name */
    private Animation f6972a;
    public final ViewGroup p;
    public PhotoView q;
    public final ImageView r;

    public void u(PhotoBrowserItemEntity photoBrowserItemEntity) {
        this.r.clearAnimation();
        l.U(this.r, 8);
    }

    public void w(PhotoBrowserItemEntity photoBrowserItemEntity) {
        l.U(this.r, 0);
        this.r.startAnimation(x());
    }

    public Animation x() {
        if (this.f6972a == null) {
            this.f6972a = AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.pdd_res_0x7f01002c);
        }
        return this.f6972a;
    }

    public b(View view) {
        super(view);
        this.p = (ViewGroup) findById(R.id.pdd_res_0x7f090071);
        this.q = (PhotoView) findById(R.id.pdd_res_0x7f090ae1);
        this.r = (ImageView) findById(R.id.pdd_res_0x7f09094d);
    }

    public static b s(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c00b4, viewGroup, false));
    }

    public void t(final PhotoBrowserItemEntity photoBrowserItemEntity, PhotoBrowserConfig photoBrowserConfig, final d dVar, final int i, final com.xunmeng.pinduoduo.app_base_photo_browser.b.b bVar, com.xunmeng.pinduoduo.app_base_photo_browser.d.c cVar) {
        if (photoBrowserItemEntity.isImageValid()) {
            GlideUtils.with(this.itemView.getContext()).load(photoBrowserItemEntity.getImgUrl()).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.c.b.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    photoBrowserItemEntity.setImageLoadState(1);
                    b.this.q.setVisibility(8);
                    b.this.u(photoBrowserItemEntity);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    photoBrowserItemEntity.setImageLoadState(2);
                    b.this.q.setVisibility(0);
                    b.this.u(photoBrowserItemEntity);
                    return false;
                }
            }).build().error(photoBrowserConfig.getErrorDrawableResId()).into(this.q);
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
        this.q.setOnViewTapListener(new d.f() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.c.b.2
            @Override // uk.co.senab.photoview.d.f
            public void onViewTap(View view, float f, float f2) {
                com.xunmeng.pinduoduo.app_base_photo_browser.d.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.onAnimationOut(i, b.this, photoBrowserItemEntity, bVar);
                }
            }
        });
        this.q.setOnPhotoTapListener(new d.InterfaceC0967d() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.c.b.3
            @Override // uk.co.senab.photoview.d.InterfaceC0967d
            public void e(View view, float f, float f2) {
                com.xunmeng.pinduoduo.app_base_photo_browser.d.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.onAnimationOut(i, b.this, photoBrowserItemEntity, bVar);
                }
            }
        });
        if (cVar != null) {
            cVar.onBindViewHolder(i, this, photoBrowserItemEntity, bVar);
        }
    }

    public boolean v(PhotoBrowserItemEntity photoBrowserItemEntity) {
        if (photoBrowserItemEntity.getImageLoadState() == 0) {
            return true;
        }
        return false;
    }

    public void g() {
    }

    public void h() {
    }

    public void i() {
    }

    public void l() {
    }

    public void y() {
    }
}
