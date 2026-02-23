package com.xunmeng.pinduoduo.goods.f.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends b {
    public static com.android.efix.a l;

    @Override // com.xunmeng.pinduoduo.goods.f.b.c
    public View a(LayoutInflater layoutInflater) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater}, this, l, false, 7200);
        if (c.f1422a) {
            return (View) c.b;
        }
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c075d, (ViewGroup) null, false);
    }

    @Override // com.xunmeng.pinduoduo.goods.f.b.c
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, this, l, false, 7202);
        if (c.f1422a) {
            return (View) c.b;
        }
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c075d, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.goods.f.a.b
    public ViewGroup.LayoutParams c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 7205);
        if (c.f1422a) {
            return (ViewGroup.LayoutParams) c.b;
        }
        return new ViewGroup.LayoutParams(-1, -2);
    }

    public e(int i) {
        super("goods_detail_section_child_history");
        this.f = i;
    }
}
