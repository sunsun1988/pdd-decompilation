package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import android.app.Activity;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.BaseAdapter;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f21374a;
    private final ItemFlex e;
    private final Activity f;
    private LayoutInflater g;
    private final com.xunmeng.pinduoduo.sku.l.a h;
    private com.xunmeng.pinduoduo.sku_checkout.j.e i;
    private final List<List<SkuItem>> j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SkuItem c(List list) {
        return (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            return new SimpleHolder(this.g.inflate(R.layout.pdd_res_0x7f0c0517, viewGroup, false));
        }
        com.xunmeng.pinduoduo.sku_checkout.j.e d = com.xunmeng.pinduoduo.sku_checkout.j.e.d(viewGroup, this.g, this.h, null, 0);
        this.i = d;
        return d;
    }

    public void b(List<String> list, Map<String, List<SkuItem>> map) {
        this.j.clear();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (str != null) {
                this.j.add((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.e.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int itemViewType = this.e.getItemViewType(i);
        if (itemViewType == 0 && i == 0 && this.f21374a) {
            return 1;
        }
        return itemViewType;
    }

    public d(Activity activity, com.xunmeng.pinduoduo.sku.l.a aVar) {
        ItemFlex itemFlex = new ItemFlex();
        this.e = itemFlex;
        LinkedList linkedList = new LinkedList();
        this.j = linkedList;
        this.f21374a = true;
        this.f = activity;
        this.h = aVar;
        this.g = LayoutInflater.from(activity);
        itemFlex.add(0, linkedList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean d(List list) {
        return !list.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k(SimpleHolder simpleHolder, int i) {
        List list;
        TagCloudLayout tagCloudLayout = (TagCloudLayout) simpleHolder.findById(R.id.pdd_res_0x7f091636);
        BaseAdapter adapter = tagCloudLayout.getAdapter();
        if (adapter == null) {
            adapter = new com.xunmeng.pinduoduo.sku_checkout.a.c(this.f, this.h);
            tagCloudLayout.setAdapter(adapter);
        }
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i);
        } else {
            list = null;
        }
        if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) - 1) {
            simpleHolder.setVisibility(R.id.pdd_res_0x7f0905da, 8);
        } else {
            simpleHolder.setVisibility(R.id.pdd_res_0x7f0905da, 0);
        }
        if (adapter instanceof com.xunmeng.pinduoduo.sku_checkout.a.c) {
            ((com.xunmeng.pinduoduo.sku_checkout.a.c) adapter).c(list, !this.f21374a ? 1 : 0);
        }
        ViewStub viewStub = (ViewStub) simpleHolder.findById(R.id.pdd_res_0x7f091eba);
        SkuItem skuItem = (SkuItem) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(e.f21375a).h(f.f21376a).j(null);
        if (viewStub.getParent() != null) {
            viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c051d);
            viewStub.inflate();
        }
        if (skuItem != null) {
            simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
            simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
            simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 8);
            simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, null);
            simpleHolder.setText(R.id.pdd_res_0x7f091562, skuItem.key);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z = true;
        if (viewHolder.getItemViewType() != 1) {
            if (viewHolder instanceof SimpleHolder) {
                k((SimpleHolder) viewHolder, i);
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.sku_checkout.j.e) {
            List<SkuItem> list = null;
            if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
                list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i);
            }
            if (list != null) {
                com.xunmeng.pinduoduo.sku_checkout.j.e eVar = (com.xunmeng.pinduoduo.sku_checkout.j.e) viewHolder;
                if (getItemCount() != 1) {
                    z = false;
                }
                eVar.a(list, z);
            }
        }
    }
}
