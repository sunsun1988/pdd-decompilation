package com.xunmeng.pinduoduo.review.f;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.photo_browser_effect_service.EffectView;
import com.xunmeng.pinduoduo.photo_browser_effect_service.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bi extends com.xunmeng.pinduoduo.app_base_photo_browser.c.b implements a.InterfaceC0779a {
    private PhotoBrowserItemEntity j;
    private final EffectView k;

    public static com.xunmeng.pinduoduo.app_base_photo_browser.c.b a(LayoutInflater layoutInflater, ViewGroup viewGroup, EffectView effectView) {
        if (effectView != null) {
            return new bi(effectView);
        }
        return com.xunmeng.pinduoduo.app_base_photo_browser.c.b.s(layoutInflater, viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(PhotoBrowserItemEntity photoBrowserItemEntity) {
        this.j = photoBrowserItemEntity;
        if (photoBrowserItemEntity == null) {
            return;
        }
        this.k.setZoomable(true);
        this.k.a(photoBrowserItemEntity.getImgUrl(), true, this);
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.a.InterfaceC0779a
    public void c() {
        PhotoBrowserItemEntity photoBrowserItemEntity = this.j;
        if (photoBrowserItemEntity != null) {
            photoBrowserItemEntity.setImageLoadState(1);
        }
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.a.InterfaceC0779a
    public void d() {
        PhotoBrowserItemEntity photoBrowserItemEntity = this.j;
        if (photoBrowserItemEntity != null) {
            photoBrowserItemEntity.setImageLoadState(2);
        }
    }

    public void e() {
        this.k.m();
    }

    public void f() {
        this.k.n();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void g() {
        if (this.j != null) {
            this.k.m();
            this.k.e(this.j.getEffectUrl());
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void h() {
        this.k.f();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void i() {
        this.k.j();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void l() {
        this.k.k();
    }

    private bi(EffectView effectView) {
        super(effectView);
        this.k = effectView;
    }
}
