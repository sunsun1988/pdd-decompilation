package com.xunmeng.pinduoduo.social.mall.base.a;

import com.xunmeng.pinduoduo.social.common.util.cf;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a extends com.xunmeng.pinduoduo.social.mall.a.e.a {
    protected final cf h;

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return this.h.w(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.h.r();
    }

    public int i() {
        return this.h.u(8);
    }

    public a(com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
        super(cVar);
        this.h = new cf();
    }
}
