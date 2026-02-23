package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p extends RecyclerView.ViewHolder {
    private TextView c;

    public void b(boolean z, String str) {
        int i;
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
        TextView textView = this.c;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    private p(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0907ba);
    }

    public static p a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new p(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0212, viewGroup, false));
    }
}
