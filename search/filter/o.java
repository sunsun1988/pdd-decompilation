package com.xunmeng.pinduoduo.search.filter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o extends RecyclerView.Adapter<SimpleHolder> {
    private List<com.xunmeng.pinduoduo.search.filter.b.a> f = new ArrayList();
    private Context g;
    private RecyclerView h;
    private PDDFragment i;
    private View.OnClickListener j;
    private com.xunmeng.pinduoduo.app_search_common.filter.c k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends SimpleHolder {
        public a(View view) {
            super(view);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: a */
    public SimpleHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new a(LayoutInflater.from(this.g).inflate(R.layout.pdd_res_0x7f0c04d1, viewGroup, false));
        }
        return new p(LayoutInflater.from(this.g).inflate(R.layout.pdd_res_0x7f0c04d2, viewGroup, false), this.h, this.i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void onBindViewHolder(SimpleHolder simpleHolder, int i) {
        if (this.k != null && (simpleHolder instanceof p)) {
            p pVar = (p) simpleHolder;
            pVar.f(this.j);
            pVar.h(i);
            boolean z = true;
            pVar.e((com.xunmeng.pinduoduo.search.filter.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i), this.k, (i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.f) - 1 || com.xunmeng.pinduoduo.aop_defensor.l.u(this.f) <= 1) ? false : false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(List<com.xunmeng.pinduoduo.search.filter.b.a> list, View.OnClickListener onClickListener, com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        this.f.clear();
        this.f.addAll(list);
        this.j = onClickListener;
        this.k = cVar;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f) + 1;
    }

    public o(Context context, RecyclerView recyclerView) {
        this.g = context;
        this.h = recyclerView;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i != getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    public void d(View.OnClickListener onClickListener) {
        this.j = onClickListener;
    }

    public void e(PDDFragment pDDFragment) {
        this.i = pDDFragment;
    }
}
