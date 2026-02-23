package com.xunmeng.pinduoduo.comment.browse;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.app_base_photo_browser.widgets.PhotoBrowserViewPager;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.app_base_photo_browser.b.b {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: I */
    public com.xunmeng.pinduoduo.app_base_photo_browser.c.b l(int i, LayoutInflater layoutInflater, ViewGroup viewGroup, PhotoBrowserItemEntity photoBrowserItemEntity) {
        return a.d(layoutInflater, viewGroup, this.x);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: J */
    public void m(int i, com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar, PhotoBrowserItemEntity photoBrowserItemEntity) {
        if (photoBrowserItemEntity == null) {
            l.T(bVar.itemView, 8);
            return;
        }
        l.T(bVar.itemView, 0);
        if (bVar instanceof a) {
            a aVar = (a) bVar;
            aVar.t(photoBrowserItemEntity, this.x, this.z, i, this, this.y);
            aVar.f13454a.a(this.d, photoBrowserItemEntity.getImgUrl());
            return;
        }
        bVar.t(photoBrowserItemEntity, this.x, this.z, i, this, this.y);
    }

    public boolean ag(int i, String str) {
        PhotoBrowserItemEntity photoBrowserItemEntity;
        if (i < l.u(this.c) && (photoBrowserItemEntity = (PhotoBrowserItemEntity) l.y(this.c, i)) != null && TextUtils.equals(photoBrowserItemEntity.getImgUrl(), str)) {
            this.c.remove(photoBrowserItemEntity);
            this.f6954a.remove(i);
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    public void o(List<PhotoBrowserItemEntity> list) {
        if (list != null && !list.isEmpty()) {
            this.C += l.u(list);
            this.A += l.u(list);
            this.B += l.u(list);
            super.o(list);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    public int q(int i) {
        return 16;
    }

    public b(Context context, PhotoBrowserViewPager photoBrowserViewPager, PhotoBrowserConfig photoBrowserConfig) {
        super(context, photoBrowserViewPager, photoBrowserConfig);
    }
}
