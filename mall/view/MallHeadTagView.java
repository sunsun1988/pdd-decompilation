package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.graphics.drawable.PaintDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.ax;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallHeadTagView extends FrameLayout {
    private static final int d = ScreenUtil.dip2px(2.0f);
    private static final int e = ScreenUtil.dip2px(4.0f);
    private static final int f = ScreenUtil.dip2px(5.0f);
    private static final int g = ScreenUtil.dip2px(8.0f);
    private static final int h = ScreenUtil.dip2px(10.0f);
    private static final int i = ScreenUtil.dip2px(13.0f);
    private static final int j = ScreenUtil.dip2px(16.0f);
    private static final int k = ScreenUtil.dip2px(4.0f);
    private static final int l = com.xunmeng.pinduoduo.mall.c.ac.b("#33FFFFFF");
    private static final int m = com.xunmeng.pinduoduo.mall.c.ac.b("#FFFFFF");
    private View n;
    private ImageView o;
    private ImageView p;
    private TextView q;
    private Context r;
    private PaintDrawable s;
    private PaintDrawable t;

    private void u() {
        View inflate = LayoutInflater.from(this.r).inflate(R.layout.pdd_res_0x7f0c0309, (ViewGroup) this, true);
        this.n = inflate;
        this.o = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090301);
        this.p = (ImageView) this.n.findViewById(R.id.pdd_res_0x7f090306);
        this.q = (TextView) this.n.findViewById(R.id.pdd_res_0x7f091627);
    }

    public void a(int i2, ax axVar) {
        if (this.q == null) {
            return;
        }
        List<String> f2 = axVar.f();
        int i3 = 0;
        TextPaint paint = this.q.getPaint();
        if (f2 != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(f2) != 1) {
                i3 = i;
            } else {
                i3 = g;
            }
        }
        int i4 = (i2 - i3) - k;
        if (!TextUtils.isEmpty(axVar.a())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, TextUtils.ellipsize(axVar.a(), this.q.getPaint(), i4 - ((int) com.xunmeng.pinduoduo.aop_defensor.h.b(paint, "...")), TextUtils.TruncateAt.END).toString());
        }
    }

    public int b(ax axVar, boolean z) {
        int i2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int a2;
        List<String> f2 = axVar.f();
        if (f2 != null && !f2.isEmpty()) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(f2);
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(f2, 0);
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.o, 0);
                GlideUtils.with(this.r).load(str).placeHolder(R.drawable.pdd_res_0x7f0700d2).transform(new CircleAvatarTransform(this.r, ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)).build().into(this.o);
                i3 = j + 0;
                i4 = g;
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (i2 >= 2) {
                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(f2, 1);
                if (!TextUtils.isEmpty(str2)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.p, 0);
                    GlideUtils.with(this.r).load(str2).placeHolder(R.drawable.pdd_res_0x7f0700d2).transform(new CircleAvatarTransform(this.r, ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)).build().into(this.p);
                    i3 += f;
                    i4 = i;
                }
            }
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.q.getLayoutParams();
        layoutParams.leftMargin = i4;
        int i7 = i3 + i4;
        this.q.setLayoutParams(layoutParams);
        String a3 = axVar.a();
        if (!TextUtils.isEmpty(a3)) {
            com.xunmeng.pinduoduo.mall.c.ae.m(this.q, a3);
            TextPaint paint = this.q.getPaint();
            if (paint != null) {
                if (com.xunmeng.pinduoduo.x.a.c(axVar.b(), 0) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.q.setTextSize(1, 12.0f);
                } else {
                    this.q.setTextSize(1, 14.0f);
                }
                int measureText = (int) (i7 + paint.measureText(a3));
                if (i2 == 1) {
                    i5 = h;
                } else if (i2 >= 2) {
                    i5 = h;
                } else if (z2) {
                    i5 = ScreenUtil.dip2px(2.0f);
                } else {
                    i5 = 0;
                }
                int i8 = measureText + i5;
                TextView textView = this.q;
                if (z2) {
                    i6 = ScreenUtil.dip2px(2.0f);
                } else {
                    i6 = 0;
                }
                textView.setPadding(i5, 0, i6, 0);
                PaintDrawable paintDrawable = new PaintDrawable(com.xunmeng.pinduoduo.mall.c.ac.a(axVar.b(), "#00E02E24"));
                this.s = paintDrawable;
                paintDrawable.setCornerRadius(d);
                this.q.setBackgroundDrawable(this.s);
                TextView textView2 = this.q;
                if (z) {
                    a2 = m;
                } else {
                    a2 = com.xunmeng.pinduoduo.mall.c.ac.a(axVar.c(), "#FFE02E24");
                }
                textView2.setTextColor(a2);
                return i8;
            }
            return i7;
        }
        return i7;
    }

    public void c(boolean z, ax axVar) {
        if (this.q == null) {
            return;
        }
        if (z) {
            PaintDrawable paintDrawable = new PaintDrawable(0);
            this.t = paintDrawable;
            paintDrawable.setCornerRadius(d);
            this.q.setBackgroundDrawable(this.t);
            this.q.setTextColor(m);
            return;
        }
        PaintDrawable paintDrawable2 = new PaintDrawable(com.xunmeng.pinduoduo.mall.c.ac.a(axVar.b(), "#00E02E24"));
        this.s = paintDrawable2;
        paintDrawable2.setCornerRadius(d);
        this.q.setBackgroundDrawable(this.s);
        this.q.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.a(axVar.c(), "#FFE02E24"));
    }

    public MallHeadTagView(Context context) {
        super(context);
        this.r = context;
        u();
    }
}
