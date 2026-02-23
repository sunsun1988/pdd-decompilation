package com.xunmeng.pinduoduo.app_default_home.floating;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.floating.d;
import com.xunmeng.pinduoduo.app_default_home.util.n;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements e {
    private static Boolean C;
    private d.a A;
    private android.support.v4.util.c<k> B;
    private BaseFragment p;
    private FrameLayout q;
    private View r;
    private ImageView s;
    private ImageView t;
    private View u;
    private k v;
    private boolean w = true;
    private boolean x = false;
    private int y = 0;
    private boolean z = false;

    private void D() {
        k kVar;
        if (this.r != null && (kVar = this.v) != null && kVar.checkValid()) {
            this.q.addView(this.r);
            l.T(this.r, 8);
            int i = this.y;
            if (i != 0) {
                this.r.setTranslationY(i);
                return;
            }
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000722X", "0");
    }

    private void E(final k kVar) {
        if (this.r != null && this.s != null && this.t != null && this.u != null && kVar != null && kVar.checkValid() && !com.xunmeng.pinduoduo.app_default_home.c.c.e()) {
            if (this.r.getVisibility() != 0) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000723t", "0");
                return;
            }
            int dip2px = ScreenUtil.dip2px(kVar.bottom_margin);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.r.getLayoutParams();
            if (this.r.getContext() instanceof BaseActivity) {
                dip2px -= ((BaseActivity) this.r.getContext()).getBottomBarActualHeightInPx();
            }
            marginLayoutParams.bottomMargin = dip2px;
            this.r.setLayoutParams(marginLayoutParams);
            final String str = kVar.image_url;
            if (l()) {
                PLog.logI("PddHome.PopupFloatingManager", "data: %s", "0", JSONFormatUtils.toJson(kVar));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.s.getLayoutParams();
                layoutParams.width = Math.min(ScreenUtil.dip2px(kVar.width), ScreenUtil.dip2px(70.0f));
                layoutParams.height = Math.min(ScreenUtil.dip2px(kVar.height), ScreenUtil.dip2px(60.0f));
                layoutParams.gravity = 21;
                this.s.setOnClickListener(new View.OnClickListener(this, kVar) { // from class: com.xunmeng.pinduoduo.app_default_home.floating.h

                    /* renamed from: a  reason: collision with root package name */
                    private final f f7216a;
                    private final k b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f7216a.o(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7216a = this;
                        this.b = kVar;
                    }
                });
            }
            if (kVar.width < 70 || kVar.height < 60) {
                com.xunmeng.pinduoduo.home.base.util.b.a("float image size error", JSONFormatUtils.toJson(kVar), 101);
            }
            this.r.postDelayed(new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.app_default_home.floating.i

                /* renamed from: a  reason: collision with root package name */
                private final f f7217a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7217a.n(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7217a = this;
                    this.b = str;
                }
            }, 10L);
            if (kVar.k()) {
                l.U(this.t, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
                marginLayoutParams2.width = ScreenUtil.dip2px((float) kVar.c());
                marginLayoutParams2.height = ScreenUtil.dip2px((float) kVar.d());
                marginLayoutParams2.leftMargin = ScreenUtil.dip2px((float) kVar.g());
                marginLayoutParams2.topMargin = ScreenUtil.dip2px((float) kVar.h());
                this.t.setLayoutParams(marginLayoutParams2);
                final String a2 = kVar.a();
                this.t.postDelayed(new Runnable(this, a2) { // from class: com.xunmeng.pinduoduo.app_default_home.floating.j

                    /* renamed from: a  reason: collision with root package name */
                    private final f f7218a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7218a.m(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7218a = this;
                        this.b = a2;
                    }
                }, 10L);
            } else {
                l.U(this.t, 8);
            }
            if (kVar.l()) {
                l.T(this.u, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.u.getLayoutParams();
                marginLayoutParams3.leftMargin = ScreenUtil.dip2px((float) kVar.e());
                marginLayoutParams3.topMargin = ScreenUtil.dip2px((float) kVar.f());
                this.u.setLayoutParams(marginLayoutParams3);
                TextView textView = (TextView) this.u.findViewById(R.id.pdd_res_0x7f091a6f);
                if (textView != null) {
                    l.O(textView, SourceReFormat.regularReFormatPrice(kVar.b()));
                    return;
                }
                return;
            }
            l.T(this.u, 8);
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000723e", "0");
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "PopupFloatingManager#DismissFloatingViewRunnable", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.floating.g

            /* renamed from: a  reason: collision with root package name */
            private final f f7215a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7215a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7215a = this;
            }
        });
    }

    private void F() {
        if (!this.x && this.v != null) {
            this.x = true;
            if (this.A != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000723L", "0");
                this.A.a(this.v.j());
            }
            EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.p).pageElSn(99680);
            EventTrackSafetyUtils.Builder append = pageElSn.append("content_id", this.v.id + com.pushsdk.a.d);
            append.appendSafely("refer_content_id", this.v.id + com.pushsdk.a.d).appendSafely("jump_url", this.v.page_url).append(n.c(this.v.i())).impr().track();
        }
    }

    public static boolean l() {
        if (C == null) {
            C = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_home_change_click_area_6400", false));
        }
        return p.g(C);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.e
    public void a(boolean z) {
        PLog.logI("PddHome.PopupFloatingManager", "setVisible = " + z, "0");
        this.w = z;
        if (z) {
            if (k() && !j()) {
                d();
            }
        } else if (j()) {
            e();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.e
    public void e() {
        if (this.r == null || !j()) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000724n", "0");
        l.T(this.r, 8);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.e
    public void f(int i) {
        this.y = i;
        View view = this.r;
        if (view == null) {
            return;
        }
        view.setTranslationY(i);
    }

    public void g(View view, k kVar, d.a aVar, android.support.v4.util.c<k> cVar) {
        if (this.r != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722n", "0");
        } else if (view != null && kVar != null && kVar.checkValid()) {
            this.A = aVar;
            this.B = cVar;
            this.r = view;
            this.s = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bad);
            this.t = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bac);
            this.u = view.findViewById(R.id.pdd_res_0x7f090e7a);
            this.v = kVar;
            D();
            if (k() && !j()) {
                d();
            }
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000722o", "0");
            com.xunmeng.pinduoduo.home.base.g.a.a(240, "data is null", String.valueOf(kVar));
        }
    }

    public void h(k kVar) {
        if (this.r != null && kVar != null && kVar.checkValid()) {
            this.v = kVar;
            E(kVar);
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000722G", "0");
    }

    public void i() {
        View view = this.r;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.r.getParent()).removeView(this.r);
            this.r = null;
        }
    }

    public boolean j() {
        View view = this.r;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str) {
        GlideUtils.with(this.p).load(str).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).build().into(this.t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(String str) {
        GlideUtils.with(this.p).load(str).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).build().into(this.s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(k kVar, View view) {
        android.support.v4.util.c<k> cVar = this.B;
        if (cVar != null) {
            cVar.accept(kVar);
        }
    }

    public f(BaseFragment baseFragment, FrameLayout frameLayout) {
        this.p = baseFragment;
        this.q = frameLayout;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.e
    public void d() {
        if (com.xunmeng.pinduoduo.app_default_home.c.c.e()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007245", "0");
        } else if (!b() || this.r == null || j()) {
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007246", "0");
            F();
            l.T(this.r, 0);
            E(this.v);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.e
    public void c(boolean z) {
        this.z = z;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.floating.e
    public boolean b() {
        return this.w;
    }

    public boolean k() {
        return this.z;
    }
}
