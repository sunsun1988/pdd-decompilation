package com.xunmeng.pinduoduo.search.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ab extends SimpleHolder<Object> {
    public void b(int i) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.height = i;
        this.itemView.setLayoutParams(layoutParams);
    }

    public static ab a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new ab(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04a6, viewGroup, false));
    }

    public ab(View view) {
        super(view);
    }
}
