package com.xunmeng.pinduoduo.chat.chatBiz.conversation.a;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.ViewHolder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface e<T, VH extends RecyclerView.ViewHolder> {
    void a(HomePageProps homePageProps);

    VH b(LayoutInflater layoutInflater, ViewGroup viewGroup);

    void c(VH vh, T t, int i);
}
