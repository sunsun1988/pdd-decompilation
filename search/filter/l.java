package com.xunmeng.pinduoduo.search.filter;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l extends e {
    private EditText[] u;
    private RecyclerView v;
    private com.xunmeng.pinduoduo.app_search_common.filter.entity.d[] w;

    @Override // com.xunmeng.pinduoduo.search.filter.e, android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            k kVar = new k(this.h.inflate(R.layout.pdd_res_0x7f0c04c3, viewGroup, false), com.xunmeng.pinduoduo.aop_defensor.l.u(this.b));
            EditText[] a2 = kVar.a();
            this.u = a2;
            a2[1].setImeOptions(6);
            this.u[0].setImeOptions(5);
            this.u[0].setNextFocusForwardId(R.id.pdd_res_0x7f0905f0);
            h.g(this.v, this.u, this.w);
            return kVar;
        }
        return super.onCreateViewHolder(viewGroup, i);
    }

    @Override // com.xunmeng.pinduoduo.search.filter.e
    public void q(com.xunmeng.pinduoduo.app_search_common.filter.entity.d[] dVarArr) {
        if (dVarArr == null) {
            if (!this.c) {
                o(true);
            }
        } else if (!this.b.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                if (dVar != null && dVar.equals(dVarArr[1])) {
                    if (!dVar.isTemporarySelected()) {
                        n(dVar, true);
                        return;
                    }
                    return;
                }
            }
            if (!this.c) {
                o(false);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.search.filter.e, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) + 1;
    }

    @Override // com.xunmeng.pinduoduo.search.filter.e
    protected void o(boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next()).setTemporarySelected(false);
        }
        if (z) {
            notifyItemRangeChanged(0, com.xunmeng.pinduoduo.aop_defensor.l.u(this.b));
        }
    }

    @Override // com.xunmeng.pinduoduo.search.filter.e, android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (!(viewHolder instanceof k)) {
            super.onBindViewHolder(viewHolder, i);
        }
    }

    public GridLayoutManager.SpanSizeLookup t() {
        return new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.search.filter.l.1
            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                if (l.this.getItemViewType(i) != 1) {
                    return 1;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(l.this.b) == 4) {
                    return 2;
                }
                return 3;
            }
        };
    }

    public l(Context context, List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list, int i, int i2, View.OnClickListener onClickListener, boolean z) {
        super(context, list, i, i2, onClickListener, z);
        this.u = new EditText[2];
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    public l r(RecyclerView recyclerView) {
        this.v = recyclerView;
        return this;
    }

    public l s(com.xunmeng.pinduoduo.app_search_common.filter.entity.d[] dVarArr) {
        this.w = dVarArr;
        return this;
    }
}
