package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bu implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<Object>, RecyclerView.ViewHolder> {
    HomePageProps d;
    private com.xunmeng.android_ui.smart_list.business.bottom_recommend.l g;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
        this.d = homePageProps;
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.ad.c().d(homePageProps);
        this.g = com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.ad.c().b;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public RecyclerView.ViewHolder b(LayoutInflater layoutInflater, final ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) m.b.a(this.g).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(viewGroup) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.bv

            /* renamed from: a  reason: collision with root package name */
            private final ViewGroup f10198a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                RecyclerView.ViewHolder onCreateHolder;
                onCreateHolder = ((com.xunmeng.android_ui.smart_list.business.bottom_recommend.l) obj).onCreateHolder(this.f10198a, 4);
                return onCreateHolder;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10198a = viewGroup;
            }
        }).b();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: e */
    public void c(RecyclerView.ViewHolder viewHolder, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<Object> eVar, int i) {
        com.xunmeng.android_ui.smart_list.business.bottom_recommend.l lVar = this.g;
        if (lVar != null) {
            lVar.onBindViewHolder(viewHolder, i);
        }
    }
}
