package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.content.res.Resources;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends dh {
    private RecyclerView b;
    private com.xunmeng.pinduoduo.mall.b.ax c;
    private View e;
    private Context f;
    private boolean g;

    public void a(MallCombinationInfo.k kVar, boolean z) {
        int i;
        this.c.b(kVar);
        this.g = z;
        View view = this.e;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        int i;
        int i2;
        View view = this.itemView;
        int i3 = 0;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        view.setBackgroundColor(i);
        View view2 = this.e;
        if (view2 != null) {
            Resources resources = this.f.getResources();
            if (z) {
                i2 = R.color.pdd_res_0x7f06016f;
            } else {
                i2 = R.color.pdd_res_0x7f06016e;
            }
            view2.setBackgroundColor(resources.getColor(i2));
            View view3 = this.e;
            if (!z && !this.g) {
                i3 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, i3);
        }
    }

    public e(Context context, View view, com.xunmeng.pinduoduo.mall.a.f fVar) {
        super(view);
        this.f = context;
        this.b = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f090885);
        this.c = new com.xunmeng.pinduoduo.mall.b.ax(context, fVar);
        this.b.setLayoutManager(new LinearLayoutManager(context, 0, false));
        this.b.addItemDecoration(this.c.e());
        this.b.setAdapter(this.c);
        this.e = view.findViewById(R.id.pdd_res_0x7f090608);
    }
}
