package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.graphics.PorterDuff;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.MallHeadActGood;
import com.xunmeng.pinduoduo.mall.view.MallRoundedImageView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bh extends RecyclerView.ViewHolder {
    private static final int f = ScreenUtil.dip2px(48.0f);
    private static final int g = ScreenUtil.dip2px(60.0f);

    /* renamed from: a  reason: collision with root package name */
    boolean f17675a;
    protected Context b;
    private View h;

    public void c(Object obj, boolean z, boolean z2) {
        int i;
        String str;
        View view = this.h;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        View view2 = this.h;
        if (z2) {
            str = "#4DFFFFFF";
        } else {
            str = "#ebebeb";
        }
        view2.setBackgroundColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(ViewGroup viewGroup, TextView textView, String str, List<MallHeadActGood> list, boolean z) {
        int i;
        String thumbUrl;
        int i2;
        int i3;
        if (this.f17675a) {
            TextPaint paint = textView.getPaint();
            if (paint != null) {
                i3 = (int) paint.measureText(str);
            } else {
                i3 = 0;
            }
            i = (ScreenUtil.getDisplayWidth(this.b) - i3) - f;
        } else {
            i = 0;
        }
        viewGroup.removeAllViews();
        if (list != null) {
            int i4 = 0;
            for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i5++) {
                MallHeadActGood mallHeadActGood = (MallHeadActGood) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i5);
                if (mallHeadActGood != null) {
                    MallRoundedImageView mallRoundedImageView = new MallRoundedImageView(this.b, g);
                    if (!TextUtils.isEmpty(mallHeadActGood.getHdThumbUrl())) {
                        thumbUrl = mallHeadActGood.getHdThumbUrl();
                    } else {
                        thumbUrl = mallHeadActGood.getThumbUrl();
                    }
                    if (!TextUtils.isEmpty(thumbUrl)) {
                        GlideUtils.Builder build = GlideUtils.with(this.b).load(thumbUrl).build();
                        if (z) {
                            i2 = R.drawable.pdd_res_0x7f07028b;
                        } else {
                            i2 = R.drawable.pdd_res_0x7f07028c;
                        }
                        build.placeholder(i2).into(mallRoundedImageView);
                        mallRoundedImageView.setColorFilter(83886080, PorterDuff.Mode.SRC_OVER);
                    }
                    if (!this.f17675a) {
                        viewGroup.addView(mallRoundedImageView);
                        mallRoundedImageView.a();
                        return;
                    }
                    i4 += mallRoundedImageView.getRealWidth();
                    if (i4 <= i) {
                        viewGroup.addView(mallRoundedImageView);
                        mallRoundedImageView.a();
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(ViewGroup viewGroup, TextView textView, TextView textView2, String str, String str2, List<MallHeadActGood> list, boolean z) {
        int i;
        String thumbUrl;
        int i2;
        int i3;
        if (this.f17675a) {
            TextPaint paint = textView.getPaint();
            if (paint != null) {
                i2 = (int) paint.measureText(str);
            } else {
                i2 = 0;
            }
            if (textView2 != null && textView2.getVisibility() == 0) {
                TextPaint paint2 = textView2.getPaint();
                if (paint != null) {
                    i3 = (int) paint2.measureText(str2);
                    i = (ScreenUtil.getDisplayWidth(this.b) - Math.max(i3, i2)) - f;
                }
            }
            i3 = 0;
            i = (ScreenUtil.getDisplayWidth(this.b) - Math.max(i3, i2)) - f;
        } else {
            i = 0;
        }
        viewGroup.removeAllViews();
        if (list != null) {
            int i4 = 0;
            for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i5++) {
                MallHeadActGood mallHeadActGood = (MallHeadActGood) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i5);
                if (mallHeadActGood != null) {
                    MallRoundedImageView mallRoundedImageView = new MallRoundedImageView(this.b, g);
                    if (!TextUtils.isEmpty(mallHeadActGood.getHdThumbUrl())) {
                        thumbUrl = mallHeadActGood.getHdThumbUrl();
                    } else {
                        thumbUrl = mallHeadActGood.getThumbUrl();
                    }
                    if (!TextUtils.isEmpty(thumbUrl)) {
                        GlideUtils.with(this.b).load(thumbUrl).build().placeholder(z ? R.drawable.pdd_res_0x7f07028b : R.drawable.pdd_res_0x7f07028c).into(mallRoundedImageView);
                        mallRoundedImageView.setColorFilter(83886080, PorterDuff.Mode.SRC_OVER);
                    }
                    if (!this.f17675a) {
                        viewGroup.addView(mallRoundedImageView);
                        mallRoundedImageView.a();
                        return;
                    }
                    i4 += mallRoundedImageView.getRealWidth();
                    if (i4 <= i) {
                        viewGroup.addView(mallRoundedImageView);
                        mallRoundedImageView.a();
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bh(View view, Context context, boolean z, int i) {
        super(view);
        this.b = context;
        this.f17675a = z;
        this.h = view.findViewById(R.id.pdd_res_0x7f090877);
        if (!z && i > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            view.setLayoutParams(layoutParams);
        }
    }
}
