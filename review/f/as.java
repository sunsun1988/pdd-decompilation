package com.xunmeng.pinduoduo.review.f;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class as extends ax {
    private TextView b;
    private IconSVGView d;

    @Override // com.xunmeng.pinduoduo.review.f.ax
    public void c(com.xunmeng.pinduoduo.review.h.c cVar, PDDFragment pDDFragment, int i) {
        if (cVar == null) {
            k();
        } else {
            l();
        }
    }

    public as(View view) {
        super(view);
        this.d = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908ec);
        this.b = (TextView) view.findViewById(R.id.tv_title);
    }

    public static as a(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new as(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0449, viewGroup, false));
    }
}
