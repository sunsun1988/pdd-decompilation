package com.xunmeng.pinduoduo.review.f;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class au extends RecyclerView.ViewHolder {
    private final TextView c;

    public void b(List<com.xunmeng.pinduoduo.goods.entity.l> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, com.xunmeng.pinduoduo.goods.util.ae.h(this.c, list, 14, false, 0));
            this.c.setVisibility(0);
            return;
        }
        this.c.setVisibility(8);
    }

    public au(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091b3d);
    }

    public static au a(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new au(layoutInflater.inflate(R.layout.pdd_res_0x7f0c044c, viewGroup, false));
    }
}
