package com.xunmeng.pinduoduo.app_search_common.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T, VH extends SimpleHolder> extends RecyclerView.Adapter<VH> {
    protected Context b;
    private final LayoutInflater n;

    /* renamed from: a  reason: collision with root package name */
    protected List<T> f7772a = new ArrayList();
    protected View.OnClickListener c = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_search_common.a.a.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int b = p.b((Integer) view.getTag());
            if (b < 0 || b >= a.this.getItemCount() || a.this.f(b) == null) {
                return;
            }
            a.this.m(view);
            a aVar = a.this;
            aVar.l(b, aVar.f(b));
        }
    };

    public void h(List<T> list) {
        i(list, false);
    }

    public abstract VH k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i);

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public VH onCreateViewHolder(ViewGroup viewGroup, int i) {
        return k(this.n, viewGroup, i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(VH vh, int i) {
        vh.itemView.setTag(Integer.valueOf(i));
        vh.itemView.setOnClickListener(this.c);
    }

    public T f(int i) {
        return (T) l.y(this.f7772a, i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.f7772a);
    }

    public void i(List<T> list, boolean z) {
        if (list == null) {
            if (z) {
                j();
                return;
            }
            return;
        }
        try {
            this.f7772a.clear();
            this.f7772a.addAll(list);
            notifyDataSetChanged();
        } catch (Exception e) {
            Logger.e("BaseRVAdapter", e);
        }
    }

    public void j() {
        this.f7772a.clear();
        notifyDataSetChanged();
    }

    public a(Context context) {
        this.b = context;
        this.n = LayoutInflater.from(context);
    }

    public void l(int i, T t) {
    }

    public void m(View view) {
    }

    public List<T> g() {
        return this.f7772a;
    }
}
