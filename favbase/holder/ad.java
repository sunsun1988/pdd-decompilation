package com.xunmeng.pinduoduo.favbase.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ad extends SimpleHolder<com.xunmeng.pinduoduo.favbase.entity.j> {
    public void b(com.xunmeng.pinduoduo.favbase.entity.j jVar, FavListModel.a aVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    public static ad a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new ad(layoutInflater.inflate(R.layout.pdd_res_0x7f0c024f, viewGroup, false));
    }

    private ad(View view) {
        super(view);
    }
}
