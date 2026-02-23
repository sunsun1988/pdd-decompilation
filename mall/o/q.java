package com.xunmeng.pinduoduo.mall.o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends a {
    private ImageView i;

    private void j(int i) {
        if (i != 1) {
            if (i != 2) {
                this.i.setImageResource(R.drawable.pdd_res_0x7f070299);
                return;
            } else {
                this.i.setImageResource(R.drawable.pdd_res_0x7f070298);
                return;
            }
        }
        this.i.setImageResource(R.drawable.pdd_res_0x7f070297);
    }

    public q(View view) {
        super(view);
        this.i = (ImageView) view.findViewById(R.id.pdd_res_0x7f091038);
    }

    public static q h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new q(layoutInflater.inflate(R.layout.pdd_res_0x7f0c031b, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.mall.o.a, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    public void bindData(com.xunmeng.pinduoduo.mall.filter.f fVar) {
        super.bindData(fVar);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.l());
        int i = 0;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.mall.filter.f fVar2 = (com.xunmeng.pinduoduo.mall.filter.f) V.next();
            if (fVar2.g()) {
                if (fVar2.j() == 0) {
                    i = 2;
                } else if (fVar2.j() == 1) {
                    i = 1;
                }
            }
        }
        j(i);
    }
}
