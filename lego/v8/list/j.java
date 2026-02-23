package com.xunmeng.pinduoduo.lego.v8.list;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.alibaba.android.vlayout.b;
import com.xunmeng.pinduoduo.lego.v8.list.k;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j<T extends k> extends b.a<q<T>> {
    protected List<T> d = new LinkedList();
    protected n e;
    protected com.xunmeng.pinduoduo.lego.v8.core.c f;
    private com.alibaba.android.vlayout.c p;
    private RecyclerView q;
    private int r;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.d);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.e.b(((k) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).b(), this.r, i);
    }

    public void h(List<T> list) {
        this.d.clear();
        this.d.addAll(list);
    }

    public void i(List<T> list) {
        if (list == null) {
            return;
        }
        this.d.addAll(list);
    }

    public void j(int i, List<T> list) {
        if (list == null) {
            return;
        }
        if (i > com.xunmeng.pinduoduo.aop_defensor.l.u(this.d) || i < 0) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(this.d);
        }
        this.d.addAll(i, list);
    }

    public void k(int i) {
        if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.d)) {
            return;
        }
        this.d.remove(i);
    }

    public T l(int i) {
        List<T> list = this.d;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > i) {
            return (T) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i);
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: m */
    public q<T> onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new q<>(viewGroup, this.f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.android.vlayout.b.a
    /* renamed from: o */
    public void b(q<T> qVar, int i, int i2) {
        qVar.d((k) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i), i, i2);
    }

    public j(com.alibaba.android.vlayout.c cVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar2, n nVar, RecyclerView recyclerView, int i) {
        this.p = cVar;
        this.f = cVar2;
        this.e = nVar;
        this.q = recyclerView;
        this.r = i;
    }

    @Override // com.alibaba.android.vlayout.b.a
    public com.alibaba.android.vlayout.c a() {
        return this.p;
    }

    public RecyclerView g() {
        return this.q;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: n */
    public void onBindViewHolder(q<T> qVar, int i) {
    }
}
