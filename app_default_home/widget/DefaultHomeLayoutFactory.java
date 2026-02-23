package com.xunmeng.pinduoduo.app_default_home.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DefaultHomeLayoutFactory {
    public static View createDefaultHomeLayout(Context context) {
        Resources resources = context.getResources();
        FrameLayout frameLayout = new FrameLayout(context);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setFocusableInTouchMode(true);
        frameLayout.setLayoutParams(layoutParams);
        ProductListView productListView = new ProductListView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        productListView.setId(R.id.pdd_res_0x7f09021e);
        layoutParams2.topMargin = (int) TypedValue.applyDimension(0, -1.0f, resources.getDisplayMetrics());
        productListView.setLayoutParams(layoutParams2);
        productListView.setOverScrollMode(2);
        productListView.setVerticalScrollBarEnabled(false);
        frameLayout.addView(productListView);
        return frameLayout;
    }
}
