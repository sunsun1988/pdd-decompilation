package com.xunmeng.pinduoduo.social.common.media_browser;

import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.TimelinePhotoBrowserItemExt;
import com.xunmeng.pinduoduo.timeline.video_player.SocialVideoPlayerView;
import com.xunmeng.pinduoduo.timeline.video_player.a.a;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class gf extends com.xunmeng.pinduoduo.app_base_photo_browser.c.b {
    private final GestureDetector A;
    private final String n;
    private final SocialVideoPlayerView o;
    private final com.xunmeng.pinduoduo.social.common.media_browser.c.b z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.media_browser.gf$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.social.common.media_browser.c.b f22026a;

        AnonymousClass1(com.xunmeng.pinduoduo.social.common.media_browser.c.b bVar) {
            this.f22026a = bVar;
        }

        @Override // com.xunmeng.pinduoduo.timeline.video_player.a.a.b
        public void b(final long j) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f22026a.f).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(j) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.go
                private final long b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((a.b) obj).b(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = j;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.timeline.video_player.a.a.b
        public void c(final long j) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f22026a.f).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(j) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gp
                private final long b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((a.b) obj).c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = j;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.timeline.video_player.a.a.b
        public void onStart() {
            com.xunmeng.pinduoduo.timeline.video_player.a.b.a(this);
        }
    }

    private String B() {
        String str = this.z.e;
        if (D(str)) {
            return PlayConstant.BUSINESS_ID.APP_PXG_TOPIC_VIDEO.value;
        }
        if (TextUtils.equals(str, "pxq_album_video")) {
            return PlayConstant.BUSINESS_ID.APP_TIMELINE_ALBUM_VIDEO.value;
        }
        if (!TextUtils.equals(str, "pxq_magic_video") && !TextUtils.equals(str, "pxq_magic_photo")) {
            if (TextUtils.equals(str, "pxq_mood")) {
                return PlayConstant.BUSINESS_ID.APP_TIMELINE_MOOD_BROWSER_VIDEO.value;
            }
            if (!TextUtils.equals(str, "pxq_comment_video") && !TextUtils.equals(str, "pxq_comment_buy_food")) {
                if (TextUtils.equals(str, "pxq_vendor_tl")) {
                    return PlayConstant.BUSINESS_ID.PXQ_TIMELINE_VENDOR.value;
                }
                if (TextUtils.equals(str, "pxq_mall_update")) {
                    return PlayConstant.BUSINESS_ID.APP_TIMELINE_MALL_UPDATE_VIDEO.value;
                }
                if (NewAppConfig.debuggable()) {
                    return "*";
                }
                return PlayConstant.BUSINESS_ID.APP_TIMELINE_DEFAULT.value;
            }
            return PlayConstant.BUSINESS_ID.APP_TIMELINE_EVALUATE_VIDEO.value;
        }
        return PlayConstant.BUSINESS_ID.APP_TIMELINE_MAGIC_VIDEO.value;
    }

    private String C(String str) {
        String str2 = this.z.e;
        if (com.xunmeng.pinduoduo.social.common.util.ci.V() && D(str2) && !TextUtils.isEmpty(str) && str.contains("pxq-topic-video")) {
            return PlayConstant.SUB_BUSINESS_ID.PXQ_TOPIC_UPLOAD_VIDEO.value;
        }
        return PlayConstant.SUB_BUSINESS_ID.DEFAULT_NONE.value;
    }

    private boolean D(String str) {
        if (!TextUtils.equals(str, "pxq_topic") && !TextUtils.equals(str, "pxq_sync_topic_post") && !TextUtils.equals(str, "xqq_topic_photo_browser")) {
            return false;
        }
        return true;
    }

    public void c() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(gj.b);
    }

    public void d() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(gk.b);
    }

    public long e() {
        return this.o.getDuration();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void g() {
        PLog.logI(this.n, "\u0005\u00074Zi", "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(gl.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean j(View view, MotionEvent motionEvent) {
        this.A.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        PLog.logI(this.n, "\u0005\u00074ZT", "0");
        this.o.w();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void l() {
        PLog.logI(this.n, "\u0005\u000717i", "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(gn.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m() {
        PLog.logI(this.n, "\u0005\u00074ZU", "0");
        this.o.w();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.c.b
    public void y() {
        PLog.logI(this.n, "\u0005\u00074Zj", "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).f(gm.b);
    }

    public gf(View view, final com.xunmeng.pinduoduo.social.common.media_browser.c.b bVar) {
        super(view);
        String str = "BaseMomentsVideoBrowserHolder@" + com.xunmeng.pinduoduo.aop_defensor.l.q(this);
        this.n = str;
        PLog.logI(str, "\u0005\u00074Z2", "0");
        this.z = bVar;
        SocialVideoPlayerView socialVideoPlayerView = (SocialVideoPlayerView) view.findViewById(R.id.pdd_res_0x7f091dbb);
        this.o = socialVideoPlayerView;
        d();
        socialVideoPlayerView.setVideoRenderStartListener(new a.c(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gg
            private final gf b;

            @Override // com.xunmeng.pinduoduo.timeline.video_player.a.a.c
            public void a() {
                this.b.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        socialVideoPlayerView.setOnVideoLifecycleListener(new AnonymousClass1(bVar));
        socialVideoPlayerView.setOnFirstFrameListener(new a.InterfaceC0917a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gh
            private final gf b;

            @Override // com.xunmeng.pinduoduo.timeline.video_player.a.a.InterfaceC0917a
            public void a() {
                this.b.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.A = new GestureDetector(view.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gf.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (bVar.g != null) {
                    bVar.g.a();
                    return true;
                }
                return super.onDoubleTap(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (bVar.g != null) {
                    bVar.g.d();
                    return true;
                }
                return false;
            }
        });
        view.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.gi

            /* renamed from: a  reason: collision with root package name */
            private final gf f22028a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f22028a.j(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22028a = this;
            }
        });
    }

    public static gf a(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.social.common.media_browser.c.b bVar) {
        return new gf(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0568, viewGroup, false), bVar);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(PhotoBrowserItemEntity photoBrowserItemEntity) {
        String imgUrl;
        super.bindData(photoBrowserItemEntity);
        TimelinePhotoBrowserItemExt timelinePhotoBrowserItemExt = (TimelinePhotoBrowserItemExt) JSONFormatUtils.fromJson(photoBrowserItemEntity.getImgUrl(), TimelinePhotoBrowserItemExt.class);
        String videoUrl = photoBrowserItemEntity.getVideoUrl();
        if (timelinePhotoBrowserItemExt != null && !TextUtils.isEmpty(timelinePhotoBrowserItemExt.getImageUrl()) && !TextUtils.isEmpty(timelinePhotoBrowserItemExt.getThumbnailUrl())) {
            imgUrl = timelinePhotoBrowserItemExt.getThumbnailUrl();
        } else {
            imgUrl = photoBrowserItemEntity.getImgUrl();
        }
        this.o.u(imgUrl);
        photoBrowserItemEntity.setImageLoadState(2);
        String str = this.n;
        PLog.logI(str, "bindData: coverUrl = " + imgUrl + ", videoUrl = " + videoUrl, "0");
        this.o.s(com.xunmeng.pinduoduo.timeline.video_player.b.a.h().j(1.0f).k(1.0f).l(true).n(this.z.f21912a).m(true).i(false).o(true));
        this.o.z(com.xunmeng.pinduoduo.timeline.video_player.b.b.f().i(videoUrl).h(this.z.b).g(true).j(B()).k(C(videoUrl)));
        this.o.A();
        if (this.z.c) {
            this.z.l(false);
            g();
        }
    }

    public View f() {
        return this.o;
    }
}
