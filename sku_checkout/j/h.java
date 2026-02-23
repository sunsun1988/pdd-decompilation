package com.xunmeng.pinduoduo.sku_checkout.j;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    private View d;
    private ImageView e;
    private RecyclerView f;
    private GridLayoutManager g;
    private com.xunmeng.pinduoduo.sku_checkout.a.e h;
    private com.xunmeng.pinduoduo.sku.l.a i;

    public void b(SkuItem skuItem) {
        com.xunmeng.pinduoduo.sku_checkout.a.e eVar;
        int o;
        if (this.f == null || (eVar = this.h) == null || (o = eVar.o(skuItem)) == -1) {
            return;
        }
        this.f.scrollToPosition(o);
    }

    public void c(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, i);
    }

    public h(View view, com.xunmeng.pinduoduo.sku.l.a aVar, com.xunmeng.pinduoduo.sku.b.a aVar2) {
        this.d = view;
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f09029d);
        this.f = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.i = aVar;
        this.g = new GridLayoutManager(view.getContext(), 2, 0, false);
        this.h = new com.xunmeng.pinduoduo.sku_checkout.a.e(view.getContext(), aVar, this.g, aVar2);
        this.f.setLayoutManager(this.g);
        this.f.setAdapter(this.h);
        this.f.setNestedScrollingEnabled(true);
        this.f.setFocusableInTouchMode(false);
        RecyclerView recyclerView = this.f;
        com.xunmeng.pinduoduo.sku_checkout.a.e eVar = this.h;
        new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, eVar, eVar)).startTracking();
    }

    public void a(List<SkuItem> list, boolean z) {
        int i;
        RecyclerView.ItemDecoration bVar;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 6) {
            this.e.setImageDrawable(new com.xunmeng.pinduoduo.sku.view.d(this.f));
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 4);
        }
        GridLayoutManager gridLayoutManager = this.g;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 3) {
            i = 1;
        } else {
            i = 2;
        }
        gridLayoutManager.setSpanCount(i);
        if (this.f.getItemDecorationCount() == 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 6) {
                bVar = new com.xunmeng.pinduoduo.sku_checkout.c.a();
            } else {
                bVar = new com.xunmeng.pinduoduo.sku_checkout.c.b();
            }
            this.f.addItemDecoration(bVar);
        }
        this.h.d = z;
        this.h.n(list);
        this.h.q(this.f);
    }
}
