package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.viewholder;

import android.view.View;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsLegoBuiltInHolder extends BaseViewHolder {
    protected MessageFlowProps mMessageProps;

    public abstract void bindData(Message message, int i, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar);

    public AbsLegoBuiltInHolder(MessageFlowProps messageFlowProps, View view) {
        super(messageFlowProps, view);
        this.mMessageProps = messageFlowProps;
    }
}
