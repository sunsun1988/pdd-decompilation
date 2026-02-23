package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i extends com.xunmeng.pinduoduo.app_favorite_mall.c.a.b {
    private com.xunmeng.pinduoduo.app_favorite_mall.widget.a.a j;

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.c.a.b
    protected void f() {
        this.j.a(this.f7335a);
    }

    private i(View view, com.xunmeng.pinduoduo.app_favorite_mall.adapter.u uVar) {
        super(view, uVar);
        this.b.setLayoutResource(e());
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.c, 0);
        this.j = new com.xunmeng.pinduoduo.app_favorite_mall.widget.a.a(this.b.inflate());
    }

    public static i i(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.app_favorite_mall.adapter.u uVar) {
        return new i(layoutInflater.inflate(R.layout.pdd_res_0x7f0c021c, viewGroup, false), uVar);
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.c.a.b
    protected int e() {
        return R.layout.pdd_res_0x7f0c0228;
    }
}
