package com.xunmeng.pinduoduo.app_home.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static View a(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ScreenUtil.dip2px(39.0f), ScreenUtil.dip2px(39.0f));
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        layoutParams.topMargin = ScreenUtil.dip2px(10.0f);
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setId(R.id.image);
        relativeLayout.addView(imageView);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(18.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(10);
        imageView2.setLayoutParams(layoutParams2);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setId(R.id.pdd_res_0x7f09079b);
        l.U(imageView2, 8);
        relativeLayout.addView(imageView2);
        relativeLayout.addView(c(context, R.id.name));
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, ScreenUtil.dip2px(18.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(10);
        textView.setLayoutParams(layoutParams3);
        textView.setGravity(17);
        textView.setPadding(ScreenUtil.dip2px(5.0f), 0, ScreenUtil.dip2px(5.0f), ScreenUtil.dip2px(0.5f));
        textView.setMinWidth(ScreenUtil.dip2px(18.0f));
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setId(R.id.pdd_res_0x7f0905bd);
        textView.setVisibility(8);
        relativeLayout.addView(textView);
        return relativeLayout;
    }

    public static View b(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ScreenUtil.dip2px(39.0f), ScreenUtil.dip2px(39.0f));
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        layoutParams.topMargin = ScreenUtil.dip2px(10.0f);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setId(R.id.image);
        d(context, frameLayout, R.id.pdd_res_0x7f090c26, 0, 0);
        d(context, frameLayout, R.id.pdd_res_0x7f090c27, 0, ScreenUtil.dip2px(20.0f));
        d(context, frameLayout, R.id.pdd_res_0x7f090c28, ScreenUtil.dip2px(20.0f), 0);
        d(context, frameLayout, R.id.pdd_res_0x7f090c29, ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(20.0f));
        relativeLayout.addView(frameLayout);
        relativeLayout.addView(c(context, R.id.name));
        return relativeLayout;
    }

    private static TextView c(Context context, int i) {
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = ScreenUtil.dip2px(3.0f);
        layoutParams.bottomMargin = ScreenUtil.dip2px(1.0f);
        layoutParams.addRule(3, R.id.image);
        layoutParams.addRule(14);
        textView.setLayoutParams(layoutParams);
        textView.setMaxLines(1);
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-10066330);
        textView.setId(i);
        return textView;
    }

    private static void d(Context context, ViewGroup viewGroup, int i, int i2, int i3) {
        ImageView imageView = new ImageView(context);
        imageView.setId(i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ScreenUtil.dip2px(19.0f), ScreenUtil.dip2px(19.0f));
        layoutParams.topMargin = i2;
        layoutParams.leftMargin = i3;
        imageView.setLayoutParams(layoutParams);
        viewGroup.addView(imageView);
    }
}
