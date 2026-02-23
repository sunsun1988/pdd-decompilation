package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.content.res.Resources;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class dg extends dh {
    private RecyclerView b;
    private com.xunmeng.pinduoduo.mall.b.at c;
    private View e;
    private View f;
    private Context g;

    public void a(List<Object> list) {
        this.c.a(list);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        int i;
        int i2;
        int b;
        int i3;
        View view = this.e;
        int i4 = 8;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        View view2 = this.itemView;
        if (z) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        view2.setBackgroundColor(i2);
        RecyclerView recyclerView = this.b;
        if (z) {
            b = 0;
        } else {
            b = com.xunmeng.pinduoduo.mall.c.ac.b("#F2F2F2");
        }
        recyclerView.setBackgroundColor(b);
        this.c.b(z);
        View view3 = this.f;
        if (z) {
            i4 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view3, i4);
        View view4 = this.f;
        Resources resources = this.g.getResources();
        if (z) {
            i3 = R.color.pdd_res_0x7f06016f;
        } else {
            i3 = R.color.pdd_res_0x7f06016e;
        }
        view4.setBackgroundColor(resources.getColor(i3));
    }

    public dg(View view, Context context, com.xunmeng.pinduoduo.mall.a.f fVar) {
        super(view);
        this.g = context;
        this.b = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09013c);
        this.c = new com.xunmeng.pinduoduo.mall.b.at(context, fVar);
        this.b.setLayoutManager(new LinearLayoutManager(context, 0, false));
        this.b.setAdapter(this.c);
        this.e = view.findViewById(R.id.pdd_res_0x7f09013e);
        this.f = view.findViewById(R.id.pdd_res_0x7f09013f);
    }
}
