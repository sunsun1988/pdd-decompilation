package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.viewholder;

import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsLegoDynamicHolder extends BaseViewHolder {
    protected MessageFlowProps mMessageProps;

    public abstract void bindData(Message message, ViewGroup viewGroup, int i);

    public AbsLegoDynamicHolder(MessageFlowProps messageFlowProps, View view) {
        super(messageFlowProps, view);
        this.mMessageProps = messageFlowProps;
    }
}
