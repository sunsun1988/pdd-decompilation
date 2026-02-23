package com.xunmeng.pinduoduo.sku.m;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.sku.m.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends RecyclerView.Adapter<d> implements d.a {
    public a b;
    public b c;
    private LayoutInflater h;
    private Context i;
    private List<i> g = new ArrayList();
    private int j = 2;
    private boolean k = false;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void h();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void l(i iVar);
    }

    public void f(List<i> list, boolean z) {
        this.k = false;
        if (!z) {
            this.g.clear();
        }
        CollectionUtils.removeDuplicate(this.g, list);
        if (list != null && !list.isEmpty()) {
            this.g.addAll(list);
            notifyDataSetChanged();
        }
    }

    private i l(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
            return (i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.m.d.a
    public void a(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
        while (V.hasNext()) {
            i iVar = (i) V.next();
            if (TextUtils.equals(str, iVar.b)) {
                iVar.k = true;
                b bVar = this.c;
                if (bVar != null) {
                    bVar.l(iVar);
                }
            } else {
                iVar.k = false;
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.h == null) {
            this.h = LayoutInflater.from(viewGroup.getContext());
        }
        return new d(this.h.inflate(R.layout.pdd_res_0x7f0c0546, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.g);
    }

    public g(Context context) {
        this.i = context;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(d dVar, int i) {
        a aVar;
        dVar.b(l(i));
        dVar.f20941a = this;
        if (!this.k && i + this.j > 10 && (aVar = this.b) != null) {
            aVar.h();
            this.k = true;
        }
    }
}
