package com.xunmeng.pinduoduo.app_home.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.home.base.widget.BanSlidePager;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeLayoutFactory {
    private static FrameLayout getHomeFragmentRootViewForImmersive(Context context, Resources resources) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = ScreenUtil.dip2px(50.0f);
        frameLayout.setId(R.id.pdd_res_0x7f090e89);
        frameLayout.setLayoutParams(layoutParams);
        BanSlidePager banSlidePager = new BanSlidePager(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        banSlidePager.setId(R.id.pdd_res_0x7f090891);
        banSlidePager.setBackgroundColor(resources.getColor(R.color.pdd_res_0x7f060087));
        banSlidePager.setLayoutParams(layoutParams2);
        frameLayout.addView(banSlidePager);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setId(R.id.pdd_res_0x7f090e8b);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setId(R.id.pdd_res_0x7f090e8a);
        linearLayout2.setBackgroundColor(-1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        TabPlaceHolderLayout tabPlaceHolderLayout = new TabPlaceHolderLayout(context);
        tabPlaceHolderLayout.setId(R.id.pdd_res_0x7f091610);
        l.T(tabPlaceHolderLayout, 0);
        linearLayout2.addView(tabPlaceHolderLayout);
        View view = new View(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) (TypedValue.applyDimension(0, 1.0f, resources.getDisplayMetrics()) + 0.5f));
        view.setId(R.id.pdd_res_0x7f091604);
        view.setBackgroundColor(resources.getColor(R.color.pdd_res_0x7f06035e));
        view.setLayoutParams(layoutParams3);
        linearLayout2.addView(view);
        return frameLayout;
    }

    public static View createHomeLayout(Context context) {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        Resources resources = context.getResources();
        if (!com.xunmeng.pinduoduo.app_home.a.a.b()) {
            if (com.xunmeng.pinduoduo.app_home.a.a.a()) {
                frameLayout = new HomeFrameLayout(context);
            } else {
                frameLayout = new FrameLayout(context);
            }
        } else {
            frameLayout = null;
        }
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            frameLayout.setFocusableInTouchMode(true);
            frameLayout.setLayoutParams(layoutParams);
        }
        if (com.xunmeng.pinduoduo.app_home.a.a.a()) {
            linearLayout = new HomeLinearLayout(context);
        } else {
            linearLayout = new LinearLayout(context);
        }
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        linearLayout.setId(R.id.pdd_res_0x7f090e88);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams2);
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
        View searchBarPlaceholderLayout = new SearchBarPlaceholderLayout(context);
        searchBarPlaceholderLayout.setId(R.id.pdd_res_0x7f090ff5);
        l.T(searchBarPlaceholderLayout, 0);
        linearLayout.addView(searchBarPlaceholderLayout);
        if (com.xunmeng.pinduoduo.home.base.util.a.h() && frameLayout != null) {
            frameLayout.addView(getHomeFragmentRootViewForImmersive(context, resources));
            return frameLayout;
        }
        View tabPlaceHolderLayout = new TabPlaceHolderLayout(context);
        tabPlaceHolderLayout.setId(R.id.pdd_res_0x7f091610);
        l.T(tabPlaceHolderLayout, 0);
        linearLayout.addView(tabPlaceHolderLayout);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, (int) (TypedValue.applyDimension(0, 1.0f, resources.getDisplayMetrics()) + 0.5f));
        view.setId(R.id.pdd_res_0x7f091604);
        view.setBackgroundColor(resources.getColor(R.color.pdd_res_0x7f06035e));
        view.setLayoutParams(layoutParams3);
        linearLayout.addView(view);
        BanSlidePager banSlidePager = new BanSlidePager(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -1);
        banSlidePager.setId(R.id.pdd_res_0x7f090891);
        banSlidePager.setBackgroundColor(resources.getColor(R.color.pdd_res_0x7f060087));
        banSlidePager.setLayoutParams(layoutParams4);
        if (com.xunmeng.pinduoduo.app_home.a.a.h()) {
            banSlidePager.setEnableSlide(false);
        }
        linearLayout.addView(banSlidePager);
        if (frameLayout == null) {
            return linearLayout;
        }
        return frameLayout;
    }
}
