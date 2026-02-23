package com.xunmeng.pinduoduo.web_util;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m {
    public static void a(Page page) {
        com.xunmeng.pinduoduo.meepo.core.base.g u;
        int l;
        View findViewById;
        if (page != null && (u = page.u()) != null && (l = page.w().l("PAGE_STYLE", 0)) != 3) {
            com.xunmeng.pinduoduo.web.j.e.e().k(page);
            u.r().k();
            if (l == 0 && (findViewById = u.i().findViewById(R.id.pdd_res_0x7f091efb)) != null) {
                ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).topMargin = 0;
                    findViewById.setLayoutParams(layoutParams);
                }
            }
        }
    }
}
