package com.xunmeng.pinduoduo.goods.r;

import android.app.Activity;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.holder.z;
import com.xunmeng.pinduoduo.goods.util.ad;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private final Activity c;
    private final PostcardExt d;
    private final com.xunmeng.pinduoduo.goods.m.b e;
    private String f;
    private Integer g;

    private int h() {
        if (this.g == null) {
            this.g = Integer.valueOf(ScreenUtil.getDisplayWidth(this.c));
        }
        return p.b(this.g);
    }

    public c(Activity activity, PostcardExt postcardExt, com.xunmeng.pinduoduo.goods.m.b bVar) {
        this.c = activity;
        this.d = postcardExt;
        this.e = bVar;
    }

    public void a(String str) {
        String c = ad.c(str);
        Logger.logI("GoodsDetail.FirstPicPreloadManager", "preloadLastPagePic  " + c, "0");
        if (!TextUtils.isEmpty(c)) {
            this.f = c;
            this.e.z("banner_crate_image");
            float E = z.E(this.d, null);
            int h = h();
            GlideUtils.with(this.c).load(c).asBitmap().imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).decodeDesiredSize(h, (int) (h * E)).diskCacheStrategy(DiskCacheStrategy.ALL).fitCenter().preload();
        }
    }

    public void b(List<GoodsEntity.GalleryEntity> list) {
        GoodsEntity.GalleryEntity galleryEntity;
        if (list.isEmpty() || (galleryEntity = (GoodsEntity.GalleryEntity) l.y(list, 0)) == null) {
            return;
        }
        String url = galleryEntity.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        Logger.logI("GoodsDetail.FirstPicPreloadManager", "preloadFromServicePic  " + url, "0");
        String watermark = galleryEntity.getWatermark();
        if (TextUtils.equals(this.f, url) && TextUtils.isEmpty(watermark)) {
            this.e.z("banner_page_image");
            return;
        }
        this.e.z("banner_service_image");
        float E = z.E(this.d, galleryEntity);
        int h = h();
        GlideUtils.with(this.c).load(url).asBitmap().watermark(galleryEntity.getWatermark()).wmSize(galleryEntity.getWatermark_preview_width()).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).decodeDesiredSize(h, (int) (h * E)).diskCacheStrategy(DiskCacheStrategy.ALL).fitCenter().preload();
    }
}
