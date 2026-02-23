package com.xunmeng.pinduoduo.goods.f.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends b {
    public i() {
        super("goods_detail_section_price");
    }

    @Override // com.xunmeng.pinduoduo.goods.f.b.c
    public View a(LayoutInflater layoutInflater) {
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            return m(layoutInflater, R.layout.pdd_res_0x7f0c07dd, true);
        }
        return l(layoutInflater, R.layout.pdd_res_0x7f0c07dc, R.layout.pdd_res_0x7f0c07de, true);
    }

    @Override // com.xunmeng.pinduoduo.goods.f.b.c
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            return m(layoutInflater, R.layout.pdd_res_0x7f0c07dd, false);
        }
        return l(layoutInflater, R.layout.pdd_res_0x7f0c07dc, R.layout.pdd_res_0x7f0c07de, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.f.a.b
    public ViewGroup.LayoutParams c() {
        return new ViewGroup.LayoutParams(-1, -2);
    }

    public static View l(LayoutInflater layoutInflater, int i, int i2, boolean z) {
        Context context = layoutInflater.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ViewStub viewStub = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        viewStub.setId(R.id.pdd_res_0x7f09082a);
        viewStub.setInflatedId(-1);
        viewStub.setLayoutResource(i);
        frameLayout.addView(viewStub, layoutParams);
        ViewStub viewStub2 = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        viewStub2.setId(R.id.pdd_res_0x7f090829);
        viewStub2.setInflatedId(-1);
        viewStub2.setLayoutResource(i2);
        frameLayout.addView(viewStub2, layoutParams2);
        if (z) {
            k(viewStub, layoutInflater);
            viewStub.inflate().setId(R.id.pdd_res_0x7f09082d);
            k(viewStub2, layoutInflater);
            viewStub2.inflate().setId(R.id.pdd_res_0x7f09082e);
        }
        return frameLayout;
    }

    public static View m(LayoutInflater layoutInflater, int i, boolean z) {
        Context context = layoutInflater.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ViewStub viewStub = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        viewStub.setId(R.id.pdd_res_0x7f090828);
        viewStub.setInflatedId(-1);
        viewStub.setLayoutResource(i);
        frameLayout.addView(viewStub, layoutParams);
        if (z) {
            k(viewStub, layoutInflater);
            viewStub.inflate().setId(R.id.pdd_res_0x7f09082c);
        }
        return frameLayout;
    }
}
