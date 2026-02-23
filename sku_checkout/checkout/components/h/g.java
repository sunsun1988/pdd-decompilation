package com.xunmeng.pinduoduo.sku_checkout.checkout.components.h;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku.r;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.e;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21303a;
    public Context b;
    public List<e.a> c;
    private TextSwitcher n;
    int d = 0;
    private int o = VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS;
    public boolean e = true;
    public boolean f = false;
    private boolean p = true;
    private boolean q = com.xunmeng.pinduoduo.sku_checkout.i.a.ce();
    Runnable g = new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.g.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f21304a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f21304a, false, 23132).f1422a || !x.a(g.this.b) || g.this.c == null || g.this.e) {
                return;
            }
            if (g.this.f) {
                g.this.e = true;
                return;
            }
            g.this.d++;
            if (g.this.d > l.u(g.this.c) - 1) {
                g.this.d = 0;
            }
            if (g.this.d < l.u(g.this.c)) {
                g gVar = g.this;
                gVar.i((e.a) l.y(gVar.c, g.this.d));
            }
            if (l.u(g.this.c) > 1) {
                g.this.j(false);
            }
        }
    };

    private void r() {
        if (com.android.efix.d.c(new Object[0], this, f21303a, false, 23146).f1422a) {
            return;
        }
        this.n.setFactory(new ViewSwitcher.ViewFactory(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.h

            /* renamed from: a  reason: collision with root package name */
            private final g f21305a;

            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                return this.f21305a.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21305a = this;
            }
        });
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, ScreenUtil.dip2px(27.0f), 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(300L);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -ScreenUtil.dip2px(27.0f));
        translateAnimation2.setFillAfter(true);
        translateAnimation2.setDuration(300L);
        this.n.setInAnimation(translateAnimation);
        this.n.setOutAnimation(translateAnimation2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public TextView m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21303a, false, 23147);
        if (c.f1422a) {
            return (TextView) c.b;
        }
        TextView textView = new TextView(this.n.getContext());
        textView.setGravity(17);
        textView.setLines(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 8388613;
        textView.setLayoutParams(layoutParams);
        textView.setLines(1);
        textView.setIncludeFontPadding(false);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setBackgroundDrawable(this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f0703fc));
        return textView;
    }

    public void h(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        List<e.a> list;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), bVar}, this, f21303a, false, 23136).f1422a) {
            return;
        }
        if (this.q && this.p && z && bVar != null && bVar.E != null && bVar.E.a() != null && l.u(bVar.E.a()) != 0) {
            this.e = true;
            this.c = bVar.E.a();
            if (this.n.getChildCount() == 0) {
                r();
            }
            if (this.e && (list = this.c) != null && l.u(list) > 0) {
                this.e = false;
                j(true);
                return;
            }
            return;
        }
        this.n.setVisibility(8);
        if (this.n.getCurrentView() != null) {
            l.T(this.n.getCurrentView(), 8);
        }
        this.e = true;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(this.g);
    }

    public void i(e.a aVar) {
        int i;
        if (com.android.efix.d.c(new Object[]{aVar}, this, f21303a, false, 23138).f1422a) {
            return;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074WV", "0");
        if (aVar != null && aVar.a() != null) {
            List<DisplayItem> a2 = aVar.a();
            TextView textView = (TextView) this.n.getNextView();
            SpannableStringBuilder e = v.e(a2, -16777216, textView, true);
            int lineWidth = ((int) com.xunmeng.pinduoduo.sku_checkout.i.e.h(textView.getPaint(), e, Integer.MAX_VALUE).getLineWidth(0)) + ScreenUtil.dip2px(12.0f);
            textView.setPadding(ScreenUtil.dip2px(6.0f), ScreenUtil.dip2px(1.0f), ScreenUtil.dip2px(6.0f), 0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.width = lineWidth;
            if (lineWidth <= ScreenUtil.dip2px(113.0f)) {
                i = ScreenUtil.dip2px(113.0f) - lineWidth;
            } else {
                i = 0;
            }
            layoutParams.setMargins(0, 0, i, 0);
            this.n.setText(e);
            this.n.setVisibility(0);
            textView.setLayoutParams(layoutParams);
            textView.setVisibility(0);
        }
    }

    public void j(boolean z) {
        List<e.a> list;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21303a, false, 23152).f1422a) {
            return;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074WX", "0");
        int i = this.o;
        long a2 = i + r.a(i, true);
        if (z && (list = this.c) != null && l.u(list) == 1) {
            a2 = 0;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(this.g);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("YellowLabelSwitcherView#loopSwitcher", this.g, a2);
    }

    public void k(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21303a, false, 23154).f1422a) {
            return;
        }
        this.p = z;
        if (!z) {
            l();
        }
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f21303a, false, 23155).f1422a) {
            return;
        }
        this.e = true;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(this.g);
    }

    public g(Context context, TextSwitcher textSwitcher) {
        this.b = context;
        this.n = textSwitcher;
    }
}
