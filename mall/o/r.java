package com.xunmeng.pinduoduo.mall.o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r extends a {
    private View i;

    @Override // com.xunmeng.pinduoduo.mall.o.a, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    public void bindData(com.xunmeng.pinduoduo.mall.filter.f fVar) {
        this.itemView.setOnClickListener(null);
    }

    public r(View view) {
        super(view);
        this.i = findById(R.id.pdd_res_0x7f0905ce);
    }

    public static r h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new r(layoutInflater.inflate(R.layout.pdd_res_0x7f0c02f7, viewGroup, false));
    }
}
