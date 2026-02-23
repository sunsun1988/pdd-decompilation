package com.xunmeng.pinduoduo.social.common.media_browser;

import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.social.common.entity.TimelinePhotoBrowserItemExt;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class gb extends com.xunmeng.pinduoduo.app_base_photo_browser.c.a {
    private final String D;
    private final GestureDetector.SimpleOnGestureListener E;
    private final com.xunmeng.pinduoduo.social.common.media_browser.c.b F;
    public String z;

    public gb(View view, final com.xunmeng.pinduoduo.social.common.media_browser.c.b bVar) {
        super(view, EffectBiz.PXQ.BROWSE.VALUE);
        this.D = "BaseMomentsPhotoEffectBrowserHolder_" + com.xunmeng.pinduoduo.aop_defensor.l.q(this);
        this.F = bVar;
        this.E = new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gb.1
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

    public static gb A(ViewGroup viewGroup, com.xunmeng.pinduoduo.social.common.media_browser.c.b bVar) {
        return new gb(new FrameLayout(viewGroup.getContext()), bVar);
    }

    public void B(int i, final PhotoBrowserItemEntity photoBrowserItemEntity) {
        if (photoBrowserItemEntity != null && !TextUtils.isEmpty(photoBrowserItemEntity.getImgUrl())) {
            this.q.setOnDoubleTapListener(this.E);
            this.q.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gc

                /* renamed from: a  reason: collision with root package name */
                private final gb f22023a;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return this.f22023a.C(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22023a = this;
                }
            });
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(photoBrowserItemEntity).h(gd.f22024a).h(ge.f22025a).j(com.pushsdk.a.d);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TimelinePhotoBrowserItemExt timelinePhotoBrowserItemExt = (TimelinePhotoBrowserItemExt) JSONFormatUtils.fromJson(photoBrowserItemEntity.getImgUrl(), TimelinePhotoBrowserItemExt.class);
            if (timelinePhotoBrowserItemExt != null && !TextUtils.isEmpty(timelinePhotoBrowserItemExt.getImageUrl())) {
                this.z = timelinePhotoBrowserItemExt.getImageUrl();
            } else {
                this.z = photoBrowserItemEntity.getImgUrl();
            }
            String str2 = this.D;
            PLog.logI(str2, "bindData: position = " + i + ", photoUrl = " + this.z + ", effectInfo = " + str, "0");
            super.f(i, this.z, str, new com.xunmeng.pinduoduo.app_base_photo_browser.d.a() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gb.2
                @Override // com.xunmeng.pinduoduo.app_base_photo_browser.d.a
                public void c() {
                    photoBrowserItemEntity.setImageLoadState(2);
                }

                @Override // com.xunmeng.pinduoduo.app_base_photo_browser.d.a
                public void d() {
                    photoBrowserItemEntity.setImageLoadState(1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean C(View view) {
        if (this.F.g != null) {
            return this.F.g.e();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.a, com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void l() {
        PLog.logI(this.D, "\u0005\u000717i", "0");
        super.l();
    }
}
