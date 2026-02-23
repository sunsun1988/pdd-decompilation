package com.xunmeng.pinduoduo.timeline;

import android.support.v7.widget.RecyclerView;

/* loaded from: classes6.dex */
public final /* synthetic */ class cp implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f23095a = new cp();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((RecyclerView.Adapter) obj).getItemCount());
    }

    private cp() {
    }
}
