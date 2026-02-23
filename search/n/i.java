package com.xunmeng.pinduoduo.search.n;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends h {
    private Space n;

    public void m(boolean z, int i) {
        if (z && i < 4) {
            this.n.setVisibility(0);
        } else {
            this.n.setVisibility(8);
        }
    }

    private i(View view, LayoutInflater layoutInflater) {
        super(view, layoutInflater);
        Space space = (Space) findById(R.id.pdd_res_0x7f090630);
        this.n = space;
        ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
        layoutParams.height = com.xunmeng.pinduoduo.app_search_common.b.a.aa / 2;
        this.n.setLayoutParams(layoutParams);
    }

    public static i l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new i(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04b0, viewGroup, false), layoutInflater);
    }

    @Override // com.xunmeng.pinduoduo.search.n.h
    public int k() {
        return 1;
    }
}
