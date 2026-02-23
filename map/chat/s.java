package com.xunmeng.pinduoduo.map.chat;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s extends RecyclerView.ViewHolder {
    public static s a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new s(layoutInflater.inflate(R.layout.pdd_res_0x7f0c035b, viewGroup, false));
    }

    public void b(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        }
    }

    public s(View view) {
        super(view);
    }
}
