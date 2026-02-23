package com.xunmeng.pinduoduo.sku.j;

import android.app.Activity;
import android.content.Context;
import android.support.v4.widget.NestedScrollView;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.entity.SkuSrvItem;
import com.xunmeng.pinduoduo.goods.entity.SkuHomeInstall;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.sku.aj;
import com.xunmeng.pinduoduo.sku.j.b;
import com.xunmeng.pinduoduo.sku.n.t;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements a, b.a {
    private View e;
    private TextView f;
    private TagCloudLayout g;
    private TextView h;
    private Context i;
    private aj j;
    private b k;

    @Override // com.xunmeng.pinduoduo.sku.j.a
    public void a(List<SkuSrvItem> list) {
        b bVar;
        if (list != null && !list.isEmpty() && (bVar = this.k) != null) {
            bVar.a(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.j.b.a
    public void b(SkuSrvItem skuSrvItem) {
        aj ajVar = this.j;
        if (ajVar != null) {
            ajVar.T(skuSrvItem);
        }
    }

    public void d(NestedScrollView nestedScrollView) {
        nestedScrollView.smoothScrollTo(0, com.xunmeng.pinduoduo.sku.n.c.n(nestedScrollView, this.e));
    }

    public d(Activity activity, View view, aj ajVar) {
        TextView textView;
        this.i = activity;
        this.j = ajVar;
        ajVar.i = this;
        this.e = view.findViewById(R.id.pdd_res_0x7f090892);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f090895);
        this.g = (TagCloudLayout) view.findViewById(R.id.pdd_res_0x7f090893);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f090894);
        if (com.xunmeng.pinduoduo.sku.n.c.m() && (textView = this.f) != null) {
            com.xunmeng.pinduoduo.sku.n.c.l(textView, 18.0f);
            com.xunmeng.pinduoduo.sku.n.c.l(this.h, 16.0f);
        }
    }

    public void c(aa aaVar) {
        SkuHomeInstall skuHomeInstall = (SkuHomeInstall) f.c(t.g(aaVar)).h(e.f20930a).j(null);
        aj ajVar = this.j;
        if (ajVar != null && skuHomeInstall != null) {
            List<SkuSrvItem> U = ajVar.U();
            if (U == null || U.isEmpty()) {
                U = this.j.V(skuHomeInstall.getSrvItems());
            }
            if (U != null && !U.isEmpty()) {
                l.T(this.e, 0);
                b bVar = new b(this.i, this);
                this.k = bVar;
                this.g.setAdapter(bVar);
                this.k.a(U);
                TextView textView = this.f;
                if (textView != null) {
                    l.O(textView, skuHomeInstall.getTitle());
                }
                l.O(this.h, skuHomeInstall.getTip());
                aj ajVar2 = this.j;
                if (ajVar2 != null) {
                    ajVar2.x(2);
                    return;
                }
                return;
            }
            l.T(this.e, 8);
            return;
        }
        l.T(this.e, 8);
    }
}
