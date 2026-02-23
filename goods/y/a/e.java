package com.xunmeng.pinduoduo.goods.y.a;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.goods.entity.RulerTag;
import com.xunmeng.pinduoduo.goods.entity.bubble.BlackBrand;
import com.xunmeng.pinduoduo.goods.entity.bubble.Rank;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.o;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements ViewSwitcher.ViewFactory {

    /* renamed from: a  reason: collision with root package name */
    public View f16311a;
    private ViewSwitcher m;
    private String n;
    private Rank o;
    private BlackBrand p;
    private final float q;

    private void u() {
        this.n = null;
        this.o = null;
        this.p = null;
    }

    private void r() {
        Logger.logI("GoodsDetail.MergeCarouselSpecialTitle", "init, type = " + this.n, "0");
        if (this.f16311a != null && s()) {
            ThreadPool.getInstance().postTaskWithView(this.f16311a, ThreadBiz.Goods, "GoodsDetail.MergeCarouselSpecialTitle#init", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.y.a.f

                /* renamed from: a  reason: collision with root package name */
                private final e f16312a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16312a.l();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16312a = this;
                }
            });
        } else {
            t();
        }
    }

    private boolean s() {
        if (TextUtils.equals(this.n, "black_brand")) {
            if (this.p != null) {
                return true;
            }
            return false;
        } else if (TextUtils.equals(this.n, RulerTag.RANK)) {
            if (this.o != null) {
                return true;
            }
            return false;
        } else {
            return TextUtils.equals(this.n, "empty");
        }
    }

    private void t() {
        View view;
        ViewSwitcher viewSwitcher = this.m;
        if (viewSwitcher != null) {
            view = viewSwitcher.getCurrentView();
        } else {
            view = null;
        }
        if (view instanceof FrameLayout) {
            ((FrameLayout) view).removeAllViews();
        }
    }

    private void v() {
        View view;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fp", "0");
        ViewSwitcher viewSwitcher = this.m;
        com.xunmeng.pinduoduo.rich.span.e eVar = null;
        if (viewSwitcher != null) {
            view = viewSwitcher.getCurrentView();
        } else {
            view = null;
        }
        if ((view instanceof FrameLayout) && this.f16311a != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TextView textView = new TextView(this.f16311a.getContext());
            spannableStringBuilder.append((CharSequence) "#").setSpan(new o(ScreenUtil.dip2px(8.0f)), 0, spannableStringBuilder.length(), 33);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "#");
            if (this.p != null) {
                eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, this.p.getLogo(), ScreenUtil.dip2px(24.0f), ScreenUtil.dip2px(24.0f), null);
            }
            spannableStringBuilder.setSpan(eVar, length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "#").setSpan(new o(ScreenUtil.dip2px(4.0f)), spannableStringBuilder.length(), spannableStringBuilder.length(), 33);
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) this.p.getBrand()).setSpan(new ForegroundColorSpan(-12962243), length2, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), length2, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new StyleSpan(1), length2, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "#").setSpan(new com.xunmeng.pinduoduo.goods.v.d(ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(8.0f), -12962243), spannableStringBuilder.length(), spannableStringBuilder.length(), 33);
            int length3 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) this.p.getDesc()).setSpan(new ForegroundColorSpan(-12962243), length3, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), length3, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "#").setSpan(new o(ScreenUtil.dip2px(4.0f)), spannableStringBuilder.length(), spannableStringBuilder.length(), 33);
            l.O(textView, spannableStringBuilder);
            com.xunmeng.pinduoduo.goods.utils.b.v(textView, 14);
            textView.setSingleLine();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            view.setLayoutParams(layoutParams);
            float measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
            float measuredWidth = this.f16311a.getMeasuredWidth();
            if (measuredWidth == 0.0f) {
                measuredWidth = this.q;
            }
            Logger.logI("GoodsDetail.MergeCarouselSpecialTitle", "textViewWidth= " + measureText + " maxWidth= " + measuredWidth, "0");
            if (measureText > measuredWidth - com.xunmeng.pinduoduo.goods.utils.a.k) {
                l.T(this.f16311a, 8);
                return;
            }
            FrameLayout frameLayout = (FrameLayout) view;
            frameLayout.removeAllViews();
            frameLayout.addView(textView);
        }
    }

    private void w() {
        View view;
        int i;
        int i2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073FS", "0");
        ViewSwitcher viewSwitcher = this.m;
        com.xunmeng.pinduoduo.rich.span.e eVar = null;
        if (viewSwitcher != null) {
            view = viewSwitcher.getCurrentView();
        } else {
            view = null;
        }
        if ((view instanceof FrameLayout) && this.f16311a != null) {
            TextView textView = new TextView(this.f16311a.getContext());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "#").setSpan(new o(ScreenUtil.dip2px(4.0f)), 0, spannableStringBuilder.length(), 33);
            int length = spannableStringBuilder.length();
            if (this.o != null) {
                i = length;
                eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, this.o.getIcon(), ScreenUtil.dip2px(24.0f), ScreenUtil.dip2px(24.0f), null);
            } else {
                i = length;
            }
            spannableStringBuilder.append((CharSequence) "#").setSpan(eVar, i, spannableStringBuilder.length(), 33);
            List<StyleTextEntity> rankDescList = this.o.getRankDescList();
            if (rankDescList != null && !rankDescList.isEmpty()) {
                Iterator V = l.V(rankDescList);
                i2 = i;
                while (V.hasNext()) {
                    StyleTextEntity styleTextEntity = (StyleTextEntity) V.next();
                    spannableStringBuilder.append((CharSequence) styleTextEntity.getTxt()).setSpan(new ForegroundColorSpan(r.b(styleTextEntity.getColor(), -10987173)), i2, spannableStringBuilder.length(), 33);
                    i2 = spannableStringBuilder.length();
                }
                l.O(textView, spannableStringBuilder);
            } else {
                l.O(textView, com.pushsdk.a.d);
                i2 = i;
            }
            textView.setSingleLine();
            spannableStringBuilder.append((CharSequence) "#").setSpan(new o(ScreenUtil.dip2px(4.0f)), i2, spannableStringBuilder.length(), 33);
            com.xunmeng.pinduoduo.goods.utils.b.v(textView, 14);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            view.setLayoutParams(layoutParams);
            float measureText = textView.getPaint().measureText(spannableStringBuilder.toString());
            float measuredWidth = this.f16311a.getMeasuredWidth();
            Logger.logI("GoodsDetail.MergeCarouselSpecialTitle", "textViewWidth= " + measureText + " rootViewWidth= " + measuredWidth, "0");
            if (measuredWidth == 0.0f) {
                measuredWidth = this.q;
            }
            if (measureText > measuredWidth - com.xunmeng.pinduoduo.goods.utils.a.k) {
                l.T(this.f16311a, 8);
                return;
            }
            FrameLayout frameLayout = (FrameLayout) view;
            frameLayout.removeAllViews();
            frameLayout.addView(textView);
        }
    }

    public void b(ViewStub viewStub) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fn", "0");
        viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c07e4);
        View inflate = viewStub.inflate();
        this.f16311a = inflate;
        if (inflate == null) {
            return;
        }
        ViewSwitcher viewSwitcher = (ViewSwitcher) inflate.findViewById(R.id.pdd_res_0x7f091e25);
        this.m = viewSwitcher;
        viewSwitcher.setFactory(this);
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f16311a.getContext(), R.anim.pdd_res_0x7f01007e);
        Animation loadAnimation2 = AnimationUtils.loadAnimation(this.f16311a.getContext(), R.anim.pdd_res_0x7f01007f);
        this.m.setInAnimation(loadAnimation);
        this.m.setOutAnimation(loadAnimation2);
        r();
    }

    public void f() {
        if (this.f16311a == null) {
            return;
        }
        if (!s()) {
            l.T(this.f16311a, 8);
        } else {
            l.T(this.f16311a, 0);
        }
    }

    public void g(float f) {
        View view = this.f16311a;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public boolean h() {
        View view = this.f16311a;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void i() {
        if (this.f16311a == null) {
            return;
        }
        if (j.e() && this.o != null) {
            com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.f16311a.getContext(), this.o.getImpTracks());
        } else {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f16311a.getContext()).b(4077407).o().p();
        }
    }

    public void j() {
        View view = this.f16311a;
        if (view != null) {
            l.T(view, 8);
        }
    }

    public void k() {
        if (this.f16311a != null && s()) {
            l.T(this.f16311a, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        if (TextUtils.equals(this.n, "black_brand")) {
            v();
        } else if (TextUtils.equals(this.n, RulerTag.RANK)) {
            w();
        }
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        if (this.f16311a == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(this.f16311a.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        return frameLayout;
    }

    public e() {
        this.q = ScreenUtil.dip2px(200.0f);
        this.n = "empty";
    }

    public e(BlackBrand blackBrand) {
        this.q = ScreenUtil.dip2px(200.0f);
        this.n = "black_brand";
        this.p = blackBrand;
    }

    public e(Rank rank) {
        this.q = ScreenUtil.dip2px(200.0f);
        this.n = RulerTag.RANK;
        this.o = rank;
    }

    public void c(BlackBrand blackBrand) {
        u();
        this.n = "black_brand";
        this.p = blackBrand;
        r();
    }

    public void d(Rank rank) {
        u();
        this.n = RulerTag.RANK;
        this.o = rank;
        r();
    }

    public void e() {
        u();
        t();
    }
}
