package com.xunmeng.pinduoduo.timeline.h;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ad extends RecyclerView.ViewHolder {
    private TextView c;

    public void b(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
    }

    private ad(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0918eb);
    }

    public static ad a(ViewGroup viewGroup) {
        return new ad(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c062e, viewGroup, false));
    }
}
