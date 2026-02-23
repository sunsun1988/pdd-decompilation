package com.xunmeng.pinduoduo.goods.s.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.s.g;
import com.xunmeng.pinduoduo.goods.z.aa;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.goods.holder.a.b {
    private View p(Context context, int i, int i2) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ViewStub viewStub = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        viewStub.setId(R.id.pdd_res_0x7f09082a);
        viewStub.setInflatedId(-1);
        viewStub.setLayoutResource(i);
        viewStub.setLayoutParams(layoutParams);
        frameLayout.addView(viewStub);
        ViewStub viewStub2 = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        viewStub2.setId(R.id.pdd_res_0x7f090829);
        viewStub2.setInflatedId(-1);
        viewStub2.setLayoutResource(i2);
        viewStub2.setLayoutParams(layoutParams2);
        frameLayout.addView(viewStub2);
        return frameLayout;
    }

    private View q(Context context, int i) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ViewStub viewStub = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        viewStub.setId(R.id.pdd_res_0x7f090828);
        viewStub.setInflatedId(-1);
        viewStub.setLayoutResource(i);
        viewStub.setLayoutParams(layoutParams);
        frameLayout.addView(viewStub);
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ View e(ViewGroup viewGroup) {
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            return q(viewGroup.getContext(), R.layout.pdd_res_0x7f0c07dd);
        }
        return p(viewGroup.getContext(), R.layout.pdd_res_0x7f0c07dc, R.layout.pdd_res_0x7f0c07de);
    }

    private void f() {
        ProductDetailFragment m = m();
        if (m != null) {
            m.ai().z("unifySpecialNormal");
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder a(int i, final ViewGroup viewGroup, LayoutInflater layoutInflater, Map<Object, RecyclerView.ViewHolder> map) {
        View p;
        if (com.xunmeng.pinduoduo.goods.g.a.b() != 0) {
            p = com.xunmeng.pinduoduo.goods.f.b.a.a(layoutInflater, viewGroup, "goods_detail_section_price", new com.xunmeng.pinduoduo.goods.f.b.b(this, viewGroup) { // from class: com.xunmeng.pinduoduo.goods.s.a.b
                private final a b;
                private final ViewGroup c;

                @Override // com.xunmeng.pinduoduo.goods.f.b.b
                public View a() {
                    return this.b.e(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = viewGroup;
                }
            });
        } else if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            p = q(viewGroup.getContext(), R.layout.pdd_res_0x7f0c07dd);
        } else {
            p = p(viewGroup.getContext(), R.layout.pdd_res_0x7f0c07dc, R.layout.pdd_res_0x7f0c07de);
        }
        f();
        return new g(p);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return aa.a();
    }
}
