package com.xunmeng.pinduoduo.favbase.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class an extends SimpleHolder<com.xunmeng.pinduoduo.favbase.entity.j> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15099a;
    private final TextView d;

    public static an b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, null, f15099a, true, 6561);
        if (c.f1422a) {
            return (an) c.b;
        }
        return new an(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0251, viewGroup, false));
    }

    public void c(com.xunmeng.pinduoduo.favbase.entity.j jVar, FavListModel.a aVar) {
        if (com.android.efix.d.c(new Object[]{jVar, aVar}, this, f15099a, false, 6562).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, com.xunmeng.pinduoduo.favbase.n.k.b(jVar.f, this.d, true, false));
    }

    private an(View view) {
        super(view);
        this.d = (TextView) findById(R.id.pdd_res_0x7f09197c);
    }
}
