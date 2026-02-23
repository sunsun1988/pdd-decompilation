package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.android_ui.ClassicalRecTitleHolder;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bt implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e, ClassicalRecTitleHolder> {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: e */
    public void c(ClassicalRecTitleHolder classicalRecTitleHolder, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar, int i) {
        classicalRecTitleHolder.bindData(false);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: d */
    public ClassicalRecTitleHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return ClassicalRecTitleHolder.create(layoutInflater, viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
    }
}
