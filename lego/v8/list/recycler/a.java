package com.xunmeng.pinduoduo.lego.v8.list.recycler;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.lego.v8.list.j;
import com.xunmeng.pinduoduo.lego.v8.list.n;
import com.xunmeng.pinduoduo.lego.v8.list.q;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends j<c> {
    private boolean r;

    @Override // com.xunmeng.pinduoduo.lego.v8.list.j, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: m */
    public q<c> onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new d(viewGroup, this.f);
    }

    public void p(boolean z) {
        this.r = z;
    }

    public boolean q() {
        return this.r;
    }

    public a(com.alibaba.android.vlayout.c cVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar2, n nVar, RecyclerView recyclerView, int i) {
        super(cVar, cVar2, nVar, recyclerView, i);
    }
}
