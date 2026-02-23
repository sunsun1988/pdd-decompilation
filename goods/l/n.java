package com.xunmeng.pinduoduo.goods.l;

import android.content.Context;
import android.os.Build;
import android.support.v4.view.u;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.l.n;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends com.xunmeng.pinduoduo.goods.q.c.g implements q, com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.l.n$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16031a;

        AnonymousClass1(String str) {
            this.f16031a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            if (n.this.F != null && x.b(n.this.F.getContext()) && u.ai(n.this.D)) {
                if (n.this.I) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073E3", "0");
                    return;
                } else if (n.this.J.get()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073E5", "0");
                    return;
                } else {
                    try {
                        WindowManager windowManager = (WindowManager) n.this.C.getSystemService("window");
                        if (windowManager == null) {
                            return;
                        }
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                        if (Build.VERSION.SDK_INT >= 26) {
                            i = 2038;
                        } else {
                            i = 2002;
                        }
                        layoutParams.type = i;
                        layoutParams.height = -2;
                        layoutParams.width = -2;
                        layoutParams.gravity = 53;
                        layoutParams.format = -2;
                        layoutParams.flags = 8;
                        layoutParams.x = 0;
                        layoutParams.y = n.this.l(0);
                        int[] iArr = new int[2];
                        n.this.D.getLocationOnScreen(iArr);
                        n.this.F.findViewById(R.id.pdd_res_0x7f090b47).setTranslationX(n.this.M(iArr[0]));
                        ((TextView) n.this.F.findViewById(R.id.pdd_res_0x7f0919a6)).setText(this.f16031a);
                        n.this.c();
                        com.xunmeng.pinduoduo.sensitive_api.a.a(windowManager, n.this.F, layoutParams, "com.xunmeng.pinduoduo.goods.moments.GoodsMomentsPopupTip$1");
                        n.this.E.postDelayedMustExecute(n.this.H, new a(n.this.F, n.this));
                        n.this.I = true;
                        n.this.a();
                        n.this.F.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.l.p

                            /* renamed from: a  reason: collision with root package name */
                            private final n.AnonymousClass1 f16033a;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                this.f16033a.c(view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16033a = this;
                            }
                        });
                        return;
                    } catch (Exception e) {
                        com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsMomentsPopupTip#showFloat", e);
                        return;
                    }
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073E2", "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(View view) {
            if (aa.a()) {
                return;
            }
            n.this.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void a() {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.C).b(2226088).o().p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void d(String str) {
        if (this.E == null) {
            return;
        }
        this.E.postDelayed(this.G, new AnonymousClass1(str));
        this.E.observeSceneEvent(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void e(final String str) {
        if (this.D != null && this.E != null) {
            ThreadPool.getInstance().uiTaskDelayWithView(this.D, ThreadBiz.Goods, "GoodsDetail.GoodsMomentsPopupTip#showPopup", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.goods.l.o

                /* renamed from: a  reason: collision with root package name */
                private final n f16032a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16032a.i(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16032a = this;
                    this.b = str;
                }
            }, this.G);
            this.E.observeSceneEvent(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void f() {
        WindowManager windowManager;
        if (this.F == null || (windowManager = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(NewBaseApplication.getContext(), "window")) == null || !u.ai(this.F) || !com.xunmeng.pinduoduo.goods.util.n.a(this.C)) {
            return;
        }
        try {
            windowManager.removeViewImmediate(this.F);
        } catch (Exception e) {
            Logger.logE("GoodsMomentsPopupTip", "e = " + e, "0");
            com.xunmeng.pinduoduo.goods.m.a.c.a(54100, "view_not_attach", "e = " + e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073E4", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void h() {
        if (this.B == null) {
            return;
        }
        this.B.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(String str) {
        if (this.D != null && x.b(this.D.getContext()) && u.ai(this.D)) {
            if (this.I) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073F8", "0");
                return;
            } else if (this.F == null) {
                return;
            } else {
                if (this.J.get()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073FB", "0");
                    return;
                }
                PopupWindow popupWindow = new PopupWindow();
                com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
                this.B = popupWindow;
                this.B.setWidth(-2);
                this.B.setHeight(-2);
                this.B.setContentView(this.F);
                int[] iArr = new int[2];
                this.D.getLocationOnScreen(iArr);
                this.F.findViewById(R.id.pdd_res_0x7f090b47).setTranslationX(M(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)));
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.F.findViewById(R.id.pdd_res_0x7f0919a6), str);
                c();
                try {
                    this.B.showAtLocation(this.D, 53, 0, l(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)));
                    this.E.postDelayedMustExecute(this.H, new b(this.B, this));
                    this.I = true;
                    a();
                    return;
                } catch (Exception e) {
                    Logger.logE("GoodsDetail.GoodsMomentsPopupTip", "showPopup(), e = " + e, "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.a(54411, "GoodsMomentsPopupTip Exception", com.pushsdk.a.d + e);
                    return;
                }
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073EC", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public boolean b() {
        return com.xunmeng.pinduoduo.goods.helper.c.e().i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.q.c.g
    public void c() {
        com.xunmeng.pinduoduo.goods.helper.c.e().j(true);
    }

    public n(Context context, View view) {
        super(context, view);
    }
}
