package com.xunmeng.pinduoduo.msg_floating.ui;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.msg_base_resource.util.ReadyImprCode;
import com.xunmeng.pinduoduo.msg_floating.data.DisplayControlData;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.msg_floating.data.TemplateData;
import com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext;
import com.xunmeng.pinduoduo.msg_floating.ui.view.DraggableFrameLayout;
import com.xunmeng.pinduoduo.msg_floating.ui.view.MeasuredDrawLayout;
import com.xunmeng.pinduoduo.msg_floating.ui.view.SwipeFrameLayout;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e implements MessageReceiver {
    private DraggableFrameLayout F;
    private PddHandler G;
    private a H;
    private boolean I;
    private com.xunmeng.pinduoduo.msg_base_resource.util.e J;
    private com.xunmeng.pinduoduo.msg_floating.ui.c K;

    /* renamed from: a  reason: collision with root package name */
    public final Context f18204a;
    public final FloatingData b;
    public final TemplateData c;
    public final DisplayControlData d;
    public final d e;
    public SwipeFrameLayout f;
    public MeasuredDrawLayout g;
    public MeasuredDrawLayout h;
    public View i;
    public boolean k;
    public boolean l;
    private int E = 15;
    public boolean j = false;
    public boolean m = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a implements CoreViewContext.a {
        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.a
        public void a(CoreViewContext.ForwardParam forwardParam) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745u\u0005\u0007%s", "0", forwardParam);
            if (forwardParam != null && !TextUtils.isEmpty(forwardParam.jumpUrl)) {
                e.this.b.getPerformanceData().setClickTime(System.currentTimeMillis());
                e.this.b.setPageUrl(com.xunmeng.pinduoduo.msg_floating.a.a.e(forwardParam.jumpUrl));
                com.xunmeng.pinduoduo.msg_floating.biz.j.a(e.this.b);
                com.xunmeng.pinduoduo.msg_floating.a.c.a(e.this.f18204a, forwardParam.jumpUrl, e.this.b);
                if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a() && e.this.d != null) {
                    com.xunmeng.pinduoduo.market_ad_common.tracker.a.h("ares", forwardParam.jumpUrl, e.this.d.getAckId());
                }
            }
            e.this.q();
        }

        private a() {
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.a
        public void b() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745v", "0");
            e.this.t("1");
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.a
        public void c(CoreViewContext.ForwardParam forwardParam) {
            if (!e.this.m) {
                Message0 message0 = new Message0("show_other_resource_immediately");
                message0.put("biz_type", e.this.b.getBizType());
                MessageCenter.getInstance().send(message0);
                e.this.b.getPerformanceData().setDismissTime(System.currentTimeMillis());
                e.this.b.setCloseAction("1");
                com.xunmeng.pinduoduo.msg_floating.biz.j.c(e.this.b);
                com.xunmeng.pinduoduo.msg_floating.data.a.d(e.this.b);
                e.this.q();
            }
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.a
        public void d(CoreViewContext.ForwardParam forwardParam) {
            Logger.logI("LFS.LegoFloatingView", "action close with: " + forwardParam, "0");
            e.this.b.getPerformanceData().setDismissTime(System.currentTimeMillis());
            e.this.b.setCloseAction("1");
            com.xunmeng.pinduoduo.msg_floating.biz.j.c(e.this.b);
            com.xunmeng.pinduoduo.msg_floating.data.a.d(e.this.b);
            e.this.q();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class b implements CoreViewContext.b {
        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.b
        public void a(View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007459\u0005\u0007%s", "0", view);
            if (e.this.g == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745a", "0");
            } else if (!com.xunmeng.pinduoduo.msg_floating.biz.d.b(e.this.b, e.this.c)) {
                e.this.r();
            } else {
                e.this.e.c();
                com.xunmeng.pinduoduo.msg_floating.a.g.a().c(e.this.b);
                e.this.i = view;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                Animation a2 = com.xunmeng.pinduoduo.msg_base_resource.util.c.a(e.this.c.h());
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745W", "0");
                e.this.h = new MeasuredDrawLayout(e.this.f18204a);
                e.this.g.addView(e.this.h, layoutParams);
                e.this.h.addView(view, layoutParams);
                if (a2 != null) {
                    e.this.h.startAnimation(a2);
                }
                e.this.p();
                e.this.b.getPerformanceData().setRenderEndTime(System.currentTimeMillis());
                e.this.b.addImprTimeInProcess(System.currentTimeMillis());
                e.this.b.setViewShowing(true);
                com.xunmeng.pinduoduo.msg_floating.biz.g.a().g(e.this.b);
                com.xunmeng.pinduoduo.msg_floating.a.a.f(e.this.h, e.this.f18204a);
                if (e.this.d != null && e.this.d.canVibrate()) {
                    com.xunmeng.pinduoduo.msg_base_resource.util.a.b(e.this.d.getVoiceNotice());
                }
                d();
            }
        }

        private b() {
        }

        private void d() {
            if (e.this.g instanceof SwipeFrameLayout) {
                e.this.f.setOnTouchListener(new SwipeFrameLayout.c() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.e.b.1
                    @Override // com.xunmeng.pinduoduo.msg_floating.ui.view.SwipeFrameLayout.c
                    public void b(float f, float f2) {
                        int i;
                        int i2;
                        if (e.this.f == null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u000745X", "0");
                            return;
                        }
                        int width = e.this.f.getWidth();
                        int height = e.this.f.getHeight();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000746B\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(width), Integer.valueOf(height), Float.valueOf(f), Float.valueOf(f2));
                        if (width > 0) {
                            i = (int) ((f * 100.0f) / width);
                        } else {
                            i = 0;
                        }
                        if (height > 0) {
                            i2 = (int) ((100.0f * f2) / height);
                        } else {
                            i2 = 0;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000747m\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
                        e.this.b.setClickPositionX(i);
                        e.this.b.setClickPositionY(i2);
                        e.this.e.d(f, f2);
                    }
                });
            }
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.b
        public void b(int i, String str, Exception exc) {
            e.this.e.b();
            com.xunmeng.pinduoduo.msg_floating.biz.g.a().h(e.this.b, e.this.c, i, str, exc);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class c implements CoreViewContext.c {
        private c() {
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void b(String str, boolean z) {
            e.this.b.getPerformanceData().setPreloadTemplate(z);
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void c() {
            e.this.e.b();
            int imprOccasion = e.this.b.getImprOccasion();
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(imprOccasion, ReadyImprCode.TEMPLATE_NO_DATA, "template url is null", com.xunmeng.pinduoduo.msg_floating.a.a.l(e.this.b), com.xunmeng.pinduoduo.msg_floating.a.a.n(imprOccasion, e.this.b));
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void d() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745S", "0");
            e.this.e.b();
            com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(e.this.b.getImprOccasion()), "ares", true, "le_m1_err");
            com.xunmeng.pinduoduo.msg_floating.data.a.c();
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void e() {
            e.this.e.b();
            int imprOccasion = e.this.b.getImprOccasion();
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(imprOccasion, ReadyImprCode.TEMPLATE_DOWNLOAD_ERROR, "template download failed", com.xunmeng.pinduoduo.msg_floating.a.a.l(e.this.b), com.xunmeng.pinduoduo.msg_floating.a.a.n(imprOccasion, e.this.b));
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface d {
        boolean a(View view);

        void b();

        void c();

        void d(float f, float f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.msg_floating.ui.e$e  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0740e implements PddHandler.b {
        private C0740e() {
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            Logger.logI("LFS.LegoFloatingView", "TimeoutHandler handleMessage " + message.what, "0");
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        e.this.x();
                        return;
                    }
                    return;
                }
                e.this.y();
                return;
            }
            e.this.q();
        }
    }

    public void r() {
        this.g = null;
        this.f = null;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747L", "0");
        w(0);
        MessageCenter.getInstance().unregister(this);
        M();
        MessageCenter.getInstance().unregister(this, "SCREEN_OFF_EVENT");
        MessageCenter.getInstance().unregister(this, "SCREEN_ON_EVENT");
    }

    public void s() {
        this.g = null;
        this.f = null;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747X", "0");
        if (this.b.getPerformanceData().getDismissTime() == 0 && this.b.getPerformanceData().getClickTime() == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747Y", "0");
            this.b.getPerformanceData().setDismissTime(System.currentTimeMillis());
            this.b.setEndStatus(com.xunmeng.pinduoduo.msg_base_resource.util.a.i());
            this.b.setEndTimeMs(System.currentTimeMillis());
            this.b.setCloseAction("0");
            com.xunmeng.pinduoduo.msg_floating.biz.j.d(this.b);
        }
        w(0);
        MessageCenter.getInstance().unregister(this);
        M();
        MessageCenter.getInstance().unregister(this, "SCREEN_OFF_EVENT");
        MessageCenter.getInstance().unregister(this, "SCREEN_ON_EVENT");
        if (this.K != null && AbTest.isTrue("ab_mrs_destroy_lego_engine_6900", true)) {
            this.K.b();
            this.K = null;
        }
    }

    private void M() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000748n", "0");
        this.e.b();
        this.b.getPerformanceData().setDismissTime(System.currentTimeMillis());
        this.b.setViewShowing(false);
        com.xunmeng.pinduoduo.msg_floating.biz.g.a().k(false);
    }

    public static String z(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return com.pushsdk.a.d;
                }
                return "FORCE_REMOVE";
            }
            return "ANIM_TIMEOUT";
        }
        return "DISPLAY_TIMEOUT";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000749v", "0");
        u("2");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000749K", "0");
        t("2");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000749L", "0");
        u("2");
    }

    public void n() {
        FloatingData floatingData;
        DisplayControlData displayControlData = this.d;
        if (displayControlData == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744W", "0");
        } else if (this.c == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744X", "0");
        } else {
            this.E = displayControlData.getDisplayTime();
            if (this.d.isMockSystemFloatSlide()) {
                DraggableFrameLayout draggableFrameLayout = new DraggableFrameLayout(this.f18204a);
                this.F = draggableFrameLayout;
                draggableFrameLayout.setHorizontalEnable(true);
                this.F.setCallback(new DraggableFrameLayout.a() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.e.1
                    private void f() {
                        if (e.this.d.isEnableSlideOpen()) {
                            e.this.u("2");
                        } else {
                            e.this.t("2");
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.msg_floating.ui.view.DraggableFrameLayout.a
                    public void b() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000744T", "0");
                        e.this.b.setDragDirection("top");
                        e.this.l = true;
                        f();
                    }

                    @Override // com.xunmeng.pinduoduo.msg_floating.ui.view.DraggableFrameLayout.a
                    public void c() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000744U", "0");
                        e.this.b.setDragDirection("left");
                        e.this.l = true;
                        f();
                    }

                    @Override // com.xunmeng.pinduoduo.msg_floating.ui.view.DraggableFrameLayout.a
                    public void d() {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000744V", "0");
                        e.this.b.setDragDirection("right");
                        e.this.l = true;
                        f();
                    }

                    @Override // com.xunmeng.pinduoduo.msg_floating.ui.view.DraggableFrameLayout.a
                    public void e(float f, float f2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000745h", "0");
                        e.this.e.d(f, f2);
                    }
                });
                this.F.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.msg_floating.ui.f

                    /* renamed from: a  reason: collision with root package name */
                    private final e f18210a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f18210a.D(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18210a = this;
                    }
                });
            }
            SwipeFrameLayout swipeFrameLayout = new SwipeFrameLayout(this.f18204a);
            this.f = swipeFrameLayout;
            swipeFrameLayout.setEnableSlideClose(this.d.isEnableSlideClose());
            this.f.setEnableSlideOpen(this.d.isEnableSlideOpen());
            this.f.setOnDismissListener(new SwipeFrameLayout.a(this) { // from class: com.xunmeng.pinduoduo.msg_floating.ui.g
                private final e b;

                @Override // com.xunmeng.pinduoduo.msg_floating.ui.view.SwipeFrameLayout.a
                public void a(View view) {
                    this.b.C(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            this.f.setOnOpenListener(new SwipeFrameLayout.b(this) { // from class: com.xunmeng.pinduoduo.msg_floating.ui.h
                private final e b;

                @Override // com.xunmeng.pinduoduo.msg_floating.ui.view.SwipeFrameLayout.b
                public void a(View view) {
                    this.b.B(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            this.f.setFullScreen(this.I);
            if (!com.xunmeng.pinduoduo.msg_floating.biz.d.a(this.b, this.f18204a)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745g", "0");
                this.e.b();
                return;
            }
            DraggableFrameLayout draggableFrameLayout2 = this.F;
            if (draggableFrameLayout2 != null) {
                this.g = draggableFrameLayout2;
            } else {
                this.g = this.f;
            }
            if (!this.e.a(this.g)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745R\u0005\u0007%s", "0", this.e);
                int imprOccasion = this.b.getImprOccasion();
                Map<String, String> l = com.xunmeng.pinduoduo.msg_floating.a.a.l(this.b);
                com.xunmeng.pinduoduo.market_ad_common.scheduler.g n = com.xunmeng.pinduoduo.msg_floating.a.a.n(imprOccasion, this.b);
                com.xunmeng.pinduoduo.msg_base_resource.util.h.c(imprOccasion, ReadyImprCode.RENDER_RESTRICT_ADD_VIEW, "create view error when impr", l, n);
                if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                    com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(imprOccasion), n.l(), true, String.valueOf(ReadyImprCode.RENDER_RESTRICT_ADD_VIEW.getCode()));
                }
                this.e.b();
                return;
            }
            CoreViewContext coreViewContext = new CoreViewContext();
            coreViewContext.b(this.c.a());
            coreViewContext.d(this.c.m());
            coreViewContext.j(new c());
            coreViewContext.e(new b());
            a aVar = new a();
            this.H = aVar;
            coreViewContext.i(aVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007461", "0");
            com.xunmeng.pinduoduo.msg_floating.ui.d dVar = new com.xunmeng.pinduoduo.msg_floating.ui.d(this.f18204a, coreViewContext, "mk_resource_a");
            this.K = dVar;
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a() && (floatingData = this.b) != null) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.e(String.valueOf(floatingData.getImprOccasion()), this.b.getResourceType(), this.b.getAckId());
            }
            dVar.a();
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        Logger.logI("LFS.LegoFloatingView", "onReceive message: " + message0.name, "0");
    }

    public void p() {
        v(0, this.E * 1000);
        Logger.logI("LFS.LegoFloatingView", "start count down in " + this.E, "0");
    }

    public void q() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746v", "0");
        this.m = true;
        if (!L()) {
            return;
        }
        if (com.xunmeng.pinduoduo.msg_floating.biz.c.r()) {
            com.xunmeng.pinduoduo.msg_base_resource.util.g.e("LFS#screenShot", i.f18211a, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        } else {
            com.xunmeng.pinduoduo.msg_floating.a.g.a().d();
        }
        if (this.g != null && this.i != null) {
            Animation b2 = com.xunmeng.pinduoduo.msg_base_resource.util.c.b(this.c.i());
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746G\u0005\u0007%s", "0", b2);
            boolean z = !ScreenUtil.isScreenOn();
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747f\u0005\u0007%s", "0", Boolean.valueOf(z));
            if (b2 != null && !z && !this.l) {
                b2.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.e.2
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000744M\u0005\u0007%s", "0", animation);
                        e.this.j = true;
                        if (e.this.k) {
                            e.this.v(1, animation.getDuration());
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        if (e.this.g != null) {
                            e.this.g.setAlpha(0.0f);
                        }
                        e.this.j = false;
                        if (e.this.k) {
                            e.this.w(1);
                            e.this.w(2);
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000745r\u0005\u0007%s\u0005\u0007%s", "0", animation, e.this.g);
                        e.this.s();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
                MeasuredDrawLayout measuredDrawLayout = this.h;
                if (measuredDrawLayout != null) {
                    measuredDrawLayout.startAnimation(b2);
                } else {
                    this.i.startAnimation(b2);
                }
                if (com.xunmeng.pinduoduo.msg_floating.biz.c.C()) {
                    v(2, 1000L);
                }
                Logger.logI("LFS.LegoFloatingView", "show lego view start animation: " + b2.getDuration(), "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747r\u0005\u0007%s", "0", this.g);
            s();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745a", "0");
        this.e.b();
    }

    public void t(String str) {
        Logger.logI("LFS.LegoFloatingView", "performUserClose: " + str, "0");
        this.b.getPerformanceData().setDismissTime(System.currentTimeMillis());
        this.b.setCloseAction(str);
        com.xunmeng.pinduoduo.msg_floating.biz.j.c(this.b);
        com.xunmeng.pinduoduo.msg_floating.data.a.d(this.b);
        q();
    }

    public void u(String str) {
        if (this.H != null) {
            CoreViewContext.ForwardParam forwardParam = new CoreViewContext.ForwardParam(this.d.getActionUrl(), com.pushsdk.a.d);
            this.b.setClickType(str);
            this.H.a(forwardParam);
        }
    }

    public void v(int i, long j) {
        if (this.G == null) {
            this.G = ThreadPool.getInstance().newMainHandler(ThreadBiz.CS, new C0740e());
        }
        if (this.G.hasMessages(i)) {
            this.G.removeMessages(i);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000748A\u0005\u0007%s\u0005\u0007%s", "0", z(i), Long.valueOf(j));
        this.G.sendEmptyMessageDelayed("lfs_time_out", i, j);
    }

    public void w(int i) {
        PddHandler pddHandler = this.G;
        if (pddHandler != null && pddHandler.hasMessages(i)) {
            Logger.logI("LFS.LegoFloatingView", "cancelMessage: " + z(i), "0");
            this.G.removeMessages(i);
        }
    }

    public void x() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000748V", "0");
        if (this.g == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.msg_base_resource.util.b.b()) {
            com.xunmeng.pinduoduo.msg_base_resource.util.h.h("lfs_force_remove", "invoke view force remove", com.xunmeng.pinduoduo.msg_floating.a.a.l(this.b));
        }
        y();
        s();
    }

    public void y() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007497", "0");
        if (this.i == null) {
            return;
        }
        this.b.setIsForceStopExitAnimation(true);
        l.T(this.i, 4);
        this.i.clearAnimation();
    }

    public e(Context context, FloatingData floatingData, com.xunmeng.pinduoduo.msg_base_resource.util.e eVar, d dVar) {
        this.f18204a = context;
        this.b = floatingData;
        this.c = floatingData.getTemplateData();
        this.d = floatingData.getControlData();
        this.J = eVar;
        this.e = dVar;
        MessageCenter.getInstance().register(this, "SCREEN_OFF_EVENT");
        MessageCenter.getInstance().register(this, "SCREEN_ON_EVENT");
        this.k = com.xunmeng.pinduoduo.msg_floating.biz.c.l();
    }

    private boolean L() {
        if (com.xunmeng.pinduoduo.msg_floating.biz.c.k() && this.j) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747s", "0");
            return false;
        }
        return true;
    }

    public void o(boolean z) {
        this.I = z;
    }
}
