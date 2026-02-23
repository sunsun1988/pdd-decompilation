package com.xunmeng.pinduoduo.favbase.holder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class at extends RecyclerView.ViewHolder {
    public void b(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }
    }

    public static at a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new at(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01ea, viewGroup, false));
    }

    public at(View view) {
        super(view);
    }
}
