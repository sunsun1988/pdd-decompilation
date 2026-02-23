package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.CallInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatMallInfo;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ee extends e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel j(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        ChatMallInfo chatMallInfo;
        MallChatViewModel mallChatViewModel = (MallChatViewModel) m.b.a(bVar.f()).g(ef.f9971a).b();
        if (mallChatViewModel == null || (chatMallInfo = (ChatMallInfo) m.b.a(mallChatViewModel.g().getValue()).g(eg.f9972a).b()) == null) {
            return true;
        }
        new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.b.a().c(CallInfo.createCallTargetUser(chatMallInfo.getMallName(), chatMallInfo.getLogo(), bVar.m()), bVar.f());
        return true;
    }
}
