package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.ViewHolder;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface a<PROPS, T, M extends RecyclerView.ViewHolder> {
    void a(PROPS props);

    M c(ViewGroup viewGroup, int i);

    void d(M m, T t, int i);

    int e(T t, b bVar);
}
