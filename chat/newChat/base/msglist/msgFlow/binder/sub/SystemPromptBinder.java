package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.SystemPromptBinder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SystemPromptBinder extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<SystemPromptViewHolder> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class SystemPromptViewHolder extends BaseViewHolder {
        private com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.u shareViewHolder;

        public SystemPromptViewHolder(MessageFlowProps messageFlowProps, View view) {
            super(messageFlowProps, view);
            com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.u uVar = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.u();
            this.shareViewHolder = uVar;
            uVar.a(this.itemView, 2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$bindData$0$SystemPromptBinder$SystemPromptViewHolder(Message message, View view) {
            SystemPromptBinder.this.f.singleEventDispatch.dispatchSingleEvent(Event.obtain("msg_flow_card_revoke_click_reedit", message));
        }

        public void bindData(final Message message) {
            String str;
            boolean equals = TextUtils.equals(message.getFrom(), SystemPromptBinder.this.f.pageProps.selfUserId);
            if (com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "last_Revoked_Msg") == null) {
                str = com.pushsdk.a.d;
            } else {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "last_Revoked_Msg");
            }
            this.shareViewHolder.b(message, 2, SystemPromptBinder.this, new View.OnClickListener(this, message) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.j

                /* renamed from: a  reason: collision with root package name */
                private final SystemPromptBinder.SystemPromptViewHolder f12532a;
                private final Message b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12532a.lambda$bindData$0$SystemPromptBinder$SystemPromptViewHolder(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12532a = this;
                    this.b = message;
                }
            }, true, str, equals);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<SystemPromptViewHolder> asVar, Message message, int i) {
        asVar.o().bindData(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public SystemPromptViewHolder n(ViewGroup viewGroup, int i) {
        return new SystemPromptViewHolder(this.f, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c00da, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int m(Message message) {
        return 2;
    }
}
