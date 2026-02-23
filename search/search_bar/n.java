package com.xunmeng.pinduoduo.search.search_bar;

import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class n {
    public static void a(m mVar, ViewGroup viewGroup, int i, int i2) {
        TextView textView = (TextView) viewGroup.findViewById(R.id.pdd_res_0x7f090287);
        IconSVGView iconSVGView = (IconSVGView) viewGroup.findViewById(R.id.pdd_res_0x7f090286);
        if (textView != null) {
            textView.setTextColor(i);
        }
        if (iconSVGView != null) {
            iconSVGView.setTextColor(i2);
        }
    }
}
