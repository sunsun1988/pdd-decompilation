package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bq implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e, RecyclerView.ViewHolder> {
    private HomePageProps e;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public RecyclerView.ViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return this.e.getListAdapter().onCreateEmptyHolder(viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: d */
    public void c(RecyclerView.ViewHolder viewHolder, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar, int i) {
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
        this.e = homePageProps;
    }
}
