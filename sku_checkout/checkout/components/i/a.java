package com.xunmeng.pinduoduo.sku_checkout.checkout.components.i;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21306a;
    public Context b;
    public ImageView c;
    public ConstraintLayout d;
    public View e;
    public boolean f;
    public boolean g = com.xunmeng.pinduoduo.sku_checkout.i.a.cr();
    private View k;
    private View l;

    public void h(final boolean z, final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), bVar}, this, f21306a, false, 23137).f1422a) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("CheckoutProductContainer#update", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21307a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f21307a, false, 12820).f1422a) {
                    return;
                }
                String str = bVar.Y;
                if (z) {
                    if (!TextUtils.isEmpty(str) && a.this.e.getVisibility() == 0) {
                        a.this.i(str);
                    } else {
                        a.this.j();
                    }
                } else if (a.this.g && !TextUtils.isEmpty(str) && a.this.e.getVisibility() == 0) {
                    a.this.i(str);
                }
            }
        });
    }

    public void i(final String str) {
        View view;
        if (com.android.efix.d.c(new Object[]{str}, this, f21306a, false, 12826).f1422a || !x.a(this.b)) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.c, 0);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.leftMargin = ScreenUtil.dip2px(15.0f);
        layoutParams.rightMargin = ScreenUtil.dip2px(15.0f);
        int paddingBottom = this.d.getPaddingBottom();
        if (this.f) {
            this.d.setPadding(ScreenUtil.dip2px(8.0f), 0, ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(12.0f));
        } else {
            this.d.setPadding(ScreenUtil.dip2px(8.0f), 0, ScreenUtil.dip2px(8.0f), paddingBottom);
        }
        this.d.setLayoutParams(layoutParams);
        if (!this.f && (view = this.l) != null) {
            view.getLayoutParams().height = ScreenUtil.dip2px(8.0f);
            this.l.requestLayout();
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("CheckoutProductContainer#handleHasPic", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21308a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f21308a, false, 12827).f1422a || !x.a(a.this.b)) {
                    return;
                }
                int height = a.this.d.getHeight();
                if (!a.this.f) {
                    height = Math.max(ScreenUtil.dip2px(125.0f), height);
                }
                int height2 = a.this.e.getHeight();
                if (height2 == 0) {
                    height2 = ScreenUtil.dip2px(36.0f);
                }
                int displayWidth = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(24.0f);
                a.this.c.getLayoutParams().height = (height + height2) - ScreenUtil.dip2px(5.0f);
                a.this.c.getLayoutParams().width = displayWidth;
                a.this.c.setScaleType(ImageView.ScaleType.FIT_XY);
                a.this.c.requestLayout();
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.ca()) {
                    GlideUtils.with(a.this.b).load(str).diskCacheStrategy(DiskCacheStrategy.ALL).transform(new RoundedCornersTransformation(a.this.b, ScreenUtil.dip2px(4.0f), 0)).into(a.this.c);
                } else {
                    GlideUtils.with(a.this.b).load(str).diskCacheStrategy(DiskCacheStrategy.ALL).transform(new RoundedCornersTransformation(a.this.b, ScreenUtil.dip2px(4.0f), 0)).getDrawableBuilder().B(a.this.c);
                }
            }
        });
    }

    public void j() {
        View view;
        if (com.android.efix.d.c(new Object[0], this, f21306a, false, 12829).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.c, 8);
        if (!this.f && (view = this.l) != null) {
            view.getLayoutParams().height = ScreenUtil.dip2px(12.0f);
            this.l.requestLayout();
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.leftMargin = ScreenUtil.dip2px(0.0f);
        layoutParams.rightMargin = ScreenUtil.dip2px(0.0f);
        if (!this.f) {
            this.d.setPadding(ScreenUtil.dip2px(12.0f), 0, ScreenUtil.dip2px(9.0f), 0);
        } else {
            this.d.setPadding(ScreenUtil.dip2px(12.0f), 0, ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(8.0f));
        }
        this.d.setLayoutParams(layoutParams);
    }

    public a(View view, boolean z) {
        this.b = view.getContext();
        this.f = z;
        this.k = view;
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f09125f);
        this.d = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09054c);
        this.e = view.findViewById(R.id.pdd_res_0x7f091265);
        this.l = view.findViewById(R.id.pdd_res_0x7f090366);
    }
}
