package com.xunmeng.pinduoduo.search.common_mall.ui_tag;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a {
    @Override // com.xunmeng.pinduoduo.search.common_mall.ui_tag.d
    public View h(Context context, LinearLayout linearLayout, g gVar, int i, int i2, int i3) {
        int i4 = com.xunmeng.pinduoduo.app_search_common.b.a.f7774a;
        View a2 = a(0, View.class);
        if (a2 == null) {
            a2 = new View(context);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, com.xunmeng.pinduoduo.app_search_common.b.a.m);
        a2.setBackgroundColor(i());
        layoutParams.gravity = 16;
        layoutParams.leftMargin = b(i, i2);
        a2.setLayoutParams(layoutParams);
        a2.setTag(R.id.pdd_res_0x7f090297, Integer.valueOf(i4 + layoutParams.leftMargin));
        a2.setTag(R.id.pdd_res_0x7f090296, 0);
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(h hVar) {
        super(hVar);
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.ui_tag.d
    public int i() {
        return -2960686;
    }
}
