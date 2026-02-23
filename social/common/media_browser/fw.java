package com.xunmeng.pinduoduo.social.common.media_browser;

import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.TimelinePhotoBrowserItemExt;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class fw extends com.xunmeng.pinduoduo.app_base_photo_browser.c.b {

    /* renamed from: a  reason: collision with root package name */
    public final String f22012a;
    public boolean b;
    public String c;
    private final Context j;
    private final GestureDetector.SimpleOnGestureListener k;
    private final com.xunmeng.pinduoduo.social.common.media_browser.c.b m;

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: e */
    public void bindData(final PhotoBrowserItemEntity photoBrowserItemEntity) {
        DiskCacheStrategy diskCacheStrategy;
        if (photoBrowserItemEntity != null && photoBrowserItemEntity.isImageValid()) {
            this.q.setOnDoubleTapListener(this.k);
            this.q.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fx

                /* renamed from: a  reason: collision with root package name */
                private final fw f22016a;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return this.f22016a.f(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22016a = this;
                }
            });
            GlideUtils.c cVar = null;
            PhotoBrowserItemConfig photoBrowserItemConfig = (PhotoBrowserItemConfig) com.xunmeng.pinduoduo.arch.foundation.b.f.c(photoBrowserItemEntity).h(fy.f22017a).j(null);
            boolean z = false;
            if (photoBrowserItemConfig != null && photoBrowserItemConfig.getWidth() != 0 && photoBrowserItemConfig.getHeight() != 0 && photoBrowserItemConfig.getWidth() * ScreenUtil.getDisplayHeight(this.j) < ScreenUtil.getDisplayWidth(this.j) * photoBrowserItemConfig.getHeight()) {
                z = true;
            }
            TimelinePhotoBrowserItemExt timelinePhotoBrowserItemExt = (TimelinePhotoBrowserItemExt) JSONFormatUtils.fromJson(photoBrowserItemEntity.getImgUrl(), TimelinePhotoBrowserItemExt.class);
            this.c = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(timelinePhotoBrowserItemExt).h(fz.f22018a).j(null);
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(timelinePhotoBrowserItemExt).h(ga.f22020a).j(null);
            if (TextUtils.isEmpty(this.c)) {
                this.c = photoBrowserItemEntity.getImgUrl();
            }
            String str2 = this.f22012a;
            PLog.logI(str2, "bindData isLongPhoto = " + z + ", photoUrl = " + this.c + ", thumbnailUrl = " + str, "0");
            if (!TextUtils.isEmpty(str)) {
                cVar = com.xunmeng.pinduoduo.social.common.util.e.f(this.j, str);
                cVar.listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fw.2
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                        PLog.logI(fw.this.f22012a, "\u0005\u00074YI", "0");
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                        PLog.logI(fw.this.f22012a, "\u0005\u00074Z7", "0");
                        fw.this.b = true;
                        photoBrowserItemEntity.setImageLoadState(2);
                        return false;
                    }
                });
            }
            GlideUtils.Builder a2 = com.xunmeng.pinduoduo.social.common.util.e.a(this.j);
            if (cVar != null) {
                a2.thumbnail(cVar);
            }
            if (z) {
                a2.dontTransform();
            }
            if (n(this.c) || (this.m.d && TextUtils.equals(this.m.e, "pxq_mall_update") && com.xunmeng.pinduoduo.social.common.util.ci.aQ())) {
                a2.dontTransform().decodeDesiredSize(ScreenUtil.getDisplayWidth(this.itemView.getContext()), ScreenUtil.getDisplayWidth(this.itemView.getContext()));
            }
            GlideUtils.Builder load = a2.load(this.c);
            if (n(this.c)) {
                diskCacheStrategy = DiskCacheStrategy.RESULT;
            } else {
                diskCacheStrategy = DiskCacheStrategy.SOURCE;
            }
            load.diskCacheStrategy(diskCacheStrategy).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fw.3
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                    PLog.logI(fw.this.f22012a, "\u0005\u00074Z4", "0");
                    if (fw.this.b) {
                        photoBrowserItemEntity.setImageLoadState(2);
                        return false;
                    }
                    photoBrowserItemEntity.setImageLoadState(1);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                    PLog.logI(fw.this.f22012a, "\u0005\u00074Z5", "0");
                    photoBrowserItemEntity.setImageLoadState(2);
                    return false;
                }
            }).into(this.q);
            return;
        }
        PLog.logI(this.f22012a, "\u0005\u00074YL", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean f(View view) {
        if (this.m.g != null) {
            return this.m.g.e();
        }
        return false;
    }

    public fw(View view, final com.xunmeng.pinduoduo.social.common.media_browser.c.b bVar) {
        super(view);
        this.f22012a = "BaseMomentsPhotoBrowserHolder@" + com.xunmeng.pinduoduo.aop_defensor.l.q(this);
        this.b = false;
        this.j = view.getContext();
        this.m = bVar;
        this.k = new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.fw.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (bVar.g != null) {
                    bVar.g.a();
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (bVar.g != null) {
                    bVar.g.d();
                    return true;
                }
                return false;
            }
        };
    }

    public static fw d(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.social.common.media_browser.c.b bVar) {
        return new fw(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0565, viewGroup, false), bVar);
    }

    private boolean n(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("http")) {
            return true;
        }
        return false;
    }
}
