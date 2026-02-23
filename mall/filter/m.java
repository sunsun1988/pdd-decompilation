package com.xunmeng.pinduoduo.mall.filter;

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
public class m extends RecyclerView.Adapter<SimpleHolder> {
    private static int m = 1;
    private static int n;
    private Context f;
    private RecyclerView g;
    private LayoutInflater h;
    private View.OnClickListener i;
    private PDDFragment k;
    private List<f> j = new ArrayList();
    private boolean l = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends SimpleHolder {
        public a(View view) {
            super(view);
        }
    }

    public void b(List<f> list, boolean z) {
        this.j.clear();
        this.j.addAll(list);
        this.l = z;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public SimpleHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new a(this.h.inflate(R.layout.pdd_res_0x7f0c033a, viewGroup, false));
        }
        return n.a(this.h, viewGroup, this.i, this.g, this.k);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(SimpleHolder simpleHolder, int i) {
        if (simpleHolder instanceof n) {
            ((n) simpleHolder).b((f) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i), this.l);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) + 1;
    }

    public m(Context context, RecyclerView recyclerView, PDDFragment pDDFragment) {
        this.f = context;
        this.g = recyclerView;
        this.h = LayoutInflater.from(context);
        this.k = pDDFragment;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return n;
        }
        return m;
    }

    public void a(PDDFragment pDDFragment) {
        this.k = pDDFragment;
    }

    public void c(View.OnClickListener onClickListener) {
        this.i = onClickListener;
    }
}
