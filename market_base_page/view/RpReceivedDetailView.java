package com.xunmeng.pinduoduo.market_base_page.view;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RpReceivedDetailView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f18099a = {"https://commimg.pddpic.com/upload/manufacturer/c2881a26-d118-43cd-ab6a-c5055407f3c0.png.slim.png", "https://commimg.pddpic.com/upload/manufacturer/8e2e723f-955c-487a-b090-a2b6f574e770.png.slim.png", "https://commimg.pddpic.com/upload/manufacturer/a86b9ad6-2cae-4ae7-ab69-9afb677a70e3.png.slim.png", "https://commimg.pddpic.com/upload/manufacturer/71c22eb2-f477-4ff3-9e0a-84ada9734abe.png.slim.png", "https://commimg.pddpic.com/upload/manufacturer/6699c305-e238-4d85-b42d-f1eae751a0a0.png.slim.c1.png", "https://commimg.pddpic.com/upload/manufacturer/10f4469e-5ee7-46e8-9af3-5a7252d6b361.png.slim.png", "https://commimg.pddpic.com/upload/manufacturer/aa7ae23b-0b22-4ae2-a508-777ab16e472b.png.slim.png", "https://commimg.pddpic.com/upload/manufacturer/1fde8b70-3ecc-4516-8fcb-68883f33a396.png.slim.png", "https://commimg.pddpic.com/upload/manufacturer/74a66711-cdfa-4235-80e1-752402368fe7.png.slim.c1.png", "https://commimg.pddpic.com/upload/manufacturer/1e1b9258-6d22-4584-859b-7822893e59ba.png.slim.png"};
    private static final DecimalFormat e = new DecimalFormat("0.00");
    private static int j = 380;
    private ImageView f;
    private TextView g;
    private LinearLayout h;
    private boolean i;

    public RpReceivedDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static String[] getPreloadImg() {
        String[] strArr = new String[12];
        System.arraycopy(f18099a, 0, strArr, 0, 10);
        strArr[10] = "https://commimg.pddpic.com/upload/manufacturer/82f28a27-ce3f-49aa-9cf5-469bca52e61c.png.slim.png";
        strArr[11] = "https://promotion.pddpic.com/promo/promo/cbe4c915-6f74-4553-8d4c-d56a7cfaf9dc.png.slim.png";
        return strArr;
    }

    private void l(float f) {
        String[] k;
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        m();
        for (String str : l.k(e.format(f / 100.0f), com.pushsdk.a.d)) {
            if (TextUtils.equals(str, ".")) {
                o("https://commimg.pddpic.com/upload/manufacturer/82f28a27-ce3f-49aa-9cf5-469bca52e61c.png.slim.png");
            } else if (!TextUtils.isEmpty(str)) {
                n(f18099a[com.xunmeng.pinduoduo.basekit.commonutil.b.a(str)]);
            }
        }
    }

    private void m() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        p("https://promotion.pddpic.com/promo/promo/cbe4c915-6f74-4553-8d4c-d56a7cfaf9dc.png.slim.png", imageView);
        if (this.h != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(16.0f));
            layoutParams.topMargin = ScreenUtil.dip2px(3.0f);
            layoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
            this.h.addView(imageView, layoutParams);
        }
    }

    private void n(String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        p(str, imageView);
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.addView(imageView, new FrameLayout.LayoutParams(ScreenUtil.dip2px(17.0f), ScreenUtil.dip2px(30.0f)));
        }
    }

    private void o(String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        p(str, imageView);
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.addView(imageView, new FrameLayout.LayoutParams(ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(30.0f)));
        }
    }

    public void b(com.xunmeng.pinduoduo.market_base_page.bean.a aVar, com.xunmeng.pinduoduo.market_base_page.bean.e eVar, boolean z) {
        int i;
        if (!TextUtils.isEmpty(eVar.g)) {
            p(eVar.g, this.f);
        } else {
            p("https://promotion.pddpic.com/promo/promo/9eb2f479-4cf2-4203-b7a3-bfa4b148b7e9.png.slim.png", this.f);
        }
        l(eVar.f18088a);
        if (!TextUtils.isEmpty(eVar.j)) {
            l.O(this.g, eVar.j);
        } else {
            this.g.setText(R.string.base_page_rp_payment_title);
        }
        View findViewById = findViewById(R.id.pdd_res_0x7f091436);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f091437);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f0916a6);
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f091795);
        int i2 = 0;
        if (aVar.g()) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(findViewById, i);
        if (!aVar.g()) {
            i2 = 8;
        }
        l.T(findViewById2, i2);
        if (aVar.g() && !TextUtils.isEmpty(eVar.o())) {
            l.O(textView, eVar.o());
        }
        if (aVar.g() && !TextUtils.isEmpty(eVar.p())) {
            l.O(textView2, eVar.p());
        }
        if (aVar.g() && !TextUtils.isEmpty(aVar.b())) {
            p(aVar.b(), (ImageView) findViewById(R.id.pdd_res_0x7f09098b));
            l.O((TextView) findViewById(R.id.pdd_res_0x7f0916a5), aVar.a());
            l.O((TextView) findViewById(R.id.pdd_res_0x7f091a38), eVar.l);
        }
        r(eVar, z);
    }

    public RpReceivedDetailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(Map map, ValueAnimator valueAnimator) {
        int b = p.b((Integer) valueAnimator.getAnimatedValue());
        int i = b / j;
        View view = (View) l.h(map, Integer.valueOf(i));
        if (view != null) {
            int i2 = j;
            view.setAlpha((b - (i * i2)) / i2);
        }
    }

    private void k() {
        inflate(getContext(), R.layout.pdd_res_0x7f0c0709, this);
        this.f = (ImageView) findViewById(R.id.pdd_res_0x7f090bdf);
        this.g = (TextView) findViewById(R.id.pdd_res_0x7f090be3);
        this.h = (LinearLayout) findViewById(R.id.pdd_res_0x7f090f47);
    }

    private void p(String str, final ImageView imageView) {
        GlideUtils.with(getContext()).load(str).asBitmap().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.market_base_page.view.RpReceivedDetailView.1
            @Override // com.bumptech.glide.request.target.Target
            /* renamed from: c */
            public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
                ImageView imageView2 = imageView;
                if (imageView2 != null && bitmap != null) {
                    imageView2.setImageBitmap(bitmap);
                }
            }
        });
    }

    private void q(int i) {
        View findViewById = findViewById(i);
        if (findViewById == null) {
            return;
        }
        l.T(findViewById, 8);
    }

    private void r(final com.xunmeng.pinduoduo.market_base_page.bean.e eVar, boolean z) {
        if (!z) {
            q(R.id.pdd_res_0x7f090f4a);
        } else if (this.i) {
            q(R.id.pdd_res_0x7f090f4a);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Z2", "0");
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.CS, "RpReceivedDetailView#updatePaymentProcessWithAnim", new Runnable(this, eVar) { // from class: com.xunmeng.pinduoduo.market_base_page.view.h

                /* renamed from: a  reason: collision with root package name */
                private final RpReceivedDetailView f18108a;
                private final com.xunmeng.pinduoduo.market_base_page.bean.e b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f18108a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18108a = this;
                    this.b = eVar;
                }
            }, 800L);
        } else {
            s(eVar);
        }
    }

    private void s(com.xunmeng.pinduoduo.market_base_page.bean.e eVar) {
        int i;
        int i2;
        String str;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.pdd_res_0x7f090f4a);
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        List<com.xunmeng.pinduoduo.market_base_page.bean.c> n = eVar.n();
        for (int i3 = 0; i3 < l.u(n); i3++) {
            com.xunmeng.pinduoduo.market_base_page.bean.c cVar = (com.xunmeng.pinduoduo.market_base_page.bean.c) l.y(n, i3);
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0708, (ViewGroup) linearLayout, false);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090be0);
            View findViewById = inflate.findViewById(R.id.pdd_res_0x7f091d2c);
            TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b08);
            if (textView != null) {
                l.O(textView, cVar.b);
                if (cVar.e()) {
                    str = "#07C160";
                } else {
                    str = "#666666";
                }
                textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
            }
            if (cVar.e()) {
                p("https://promotion.pddpic.com/promo/promo/463258ad-320f-4689-a811-cf4a7387d761.png.slim.png", imageView);
            }
            int i4 = 8;
            if (cVar.e()) {
                i = 0;
            } else {
                i = 8;
            }
            l.U(imageView, i);
            if (cVar.e()) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            l.T(findViewById, i2);
            linearLayout.addView(inflate, new LinearLayout.LayoutParams(-2, -2));
            View findViewById2 = inflate.findViewById(R.id.pdd_res_0x7f091d2d);
            if (i3 < l.u(n) - 1) {
                i4 = 0;
            }
            l.T(findViewById2, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void d(com.xunmeng.pinduoduo.market_base_page.bean.e eVar) {
        int i;
        int i2;
        String str;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.pdd_res_0x7f090f4a);
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        List<com.xunmeng.pinduoduo.market_base_page.bean.c> n = eVar.n();
        final HashMap hashMap = new HashMap();
        for (int i3 = 0; i3 < l.u(n); i3++) {
            com.xunmeng.pinduoduo.market_base_page.bean.c cVar = (com.xunmeng.pinduoduo.market_base_page.bean.c) l.y(n, i3);
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0708, (ViewGroup) linearLayout, false);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090be0);
            View findViewById = inflate.findViewById(R.id.pdd_res_0x7f091d2c);
            TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b08);
            l.O(textView, cVar.b);
            if (cVar.e()) {
                p("https://promotion.pddpic.com/promo/promo/463258ad-320f-4689-a811-cf4a7387d761.png.slim.png", imageView);
            }
            int i4 = 8;
            if (cVar.e()) {
                i = 0;
            } else {
                i = 8;
            }
            l.U(imageView, i);
            if (cVar.e()) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            l.T(findViewById, i2);
            if (cVar.e()) {
                str = "#07C160";
            } else {
                str = "#666666";
            }
            textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
            View findViewById2 = inflate.findViewById(R.id.pdd_res_0x7f091d2d);
            if (i3 < l.u(n) - 1) {
                i4 = 0;
            }
            l.T(findViewById2, i4);
            inflate.setAlpha(0.0f);
            l.I(hashMap, Integer.valueOf(i3), inflate);
            linearLayout.addView(inflate, new LinearLayout.LayoutParams(-2, -2));
        }
        linearLayout.setVisibility(0);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, j * l.M(hashMap));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(hashMap) { // from class: com.xunmeng.pinduoduo.market_base_page.view.i

            /* renamed from: a  reason: collision with root package name */
            private final Map f18109a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RpReceivedDetailView.c(this.f18109a, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18109a = hashMap;
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofInt);
        animatorSet.setDuration(j * l.M(hashMap));
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.start();
    }

    public void setUseAnimShowPaymentProcess(boolean z) {
        this.i = z;
    }
}
