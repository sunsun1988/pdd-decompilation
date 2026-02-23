package com.xunmeng.pinduoduo.sku;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends RecyclerView.ViewHolder {
    private ImageView d;
    private RecyclerView e;
    private View f;
    private GridLayoutManager g;
    private com.xunmeng.pinduoduo.sku.h.a h;

    public void a(List<SkuItem> list, boolean z, boolean z2) {
        int i;
        RecyclerView.ItemDecoration gVar;
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
            ((LinearLayout.LayoutParams) this.f.getLayoutParams()).topMargin = ScreenUtil.dip2px(10.0f);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 6) {
            this.d.setImageDrawable(new com.xunmeng.pinduoduo.sku.view.d(this.e));
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 8);
        }
        GridLayoutManager gridLayoutManager = this.g;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 3) {
            i = 1;
        } else {
            i = 2;
        }
        gridLayoutManager.setSpanCount(i);
        RecyclerView recyclerView = this.e;
        if (recyclerView != null && recyclerView.getItemDecorationCount() == 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 6) {
                gVar = new com.xunmeng.pinduoduo.sku.view.e();
            } else {
                gVar = new com.xunmeng.pinduoduo.sku.view.g();
            }
            this.e.addItemDecoration(gVar);
        }
        com.xunmeng.pinduoduo.sku.h.a aVar = this.h;
        if (aVar != null) {
            aVar.b = z2;
            this.h.j(list);
            this.h.m(this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(SkuItem skuItem) {
        com.xunmeng.pinduoduo.sku.h.a aVar;
        int k;
        if (this.e == null || (aVar = this.h) == null || (k = aVar.k(skuItem)) == -1) {
            return;
        }
        this.e.scrollToPosition(k);
    }

    public q(View view, com.xunmeng.pinduoduo.sku.l.a aVar) {
        super(view);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f09029d);
        this.e = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.f = view.findViewById(R.id.pdd_res_0x7f0905da);
        this.g = new GridLayoutManager(view.getContext(), 2, 0, false);
        this.h = new com.xunmeng.pinduoduo.sku.h.a(view.getContext(), aVar, this.g);
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.g);
            this.e.setAdapter(this.h);
            this.e.setNestedScrollingEnabled(true);
            this.e.setFocusableInTouchMode(false);
        }
        RecyclerView recyclerView2 = this.e;
        com.xunmeng.pinduoduo.sku.h.a aVar2 = this.h;
        new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, aVar2, aVar2)).startTracking();
    }

    public static q b(ViewGroup viewGroup, LayoutInflater layoutInflater, com.xunmeng.pinduoduo.sku.l.a aVar) {
        return new q(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0549, viewGroup, false), aVar);
    }
}
