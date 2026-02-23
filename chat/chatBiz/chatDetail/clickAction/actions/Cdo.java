package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.TextMessage;

/* compiled from: Pdd */
/* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.do  reason: invalid class name */
/* loaded from: classes3.dex */
public class Cdo extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        String value = getValue(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
        if (!TextUtils.isEmpty(value)) {
            TextMessage.sendTextMessage(value, dVar.k, dVar.m, dVar.l);
            return true;
        }
        return true;
    }
}
