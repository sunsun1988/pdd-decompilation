package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub;

import android.arch.lifecycle.LifecycleOwner;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CenterTemplateBinder extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<CenterTemplateHolder> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class CenterTemplateHolder extends BaseViewHolder {
        private LinearLayout container;
        private com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.t shareViewHolder;

        public CenterTemplateHolder(MessageFlowProps messageFlowProps, View view, int i) {
            super(messageFlowProps, view);
            this.container = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091639);
            com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.t tVar = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.t();
            this.shareViewHolder = tVar;
            tVar.u(view, i);
        }

        private void impr(Message message, LstMessage lstMessage) {
            int sourceId;
            if (message != null && lstMessage != null && (sourceId = lstMessage.getSourceId()) != 0) {
                Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(message.getTempExt(), "has_impr");
                if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "has_impr", true);
                NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(2983875).append("message_id", lstMessage.getMsg_id()).append("source_id", sourceId).impr().track();
            }
        }

        public void bindData(Message message, LstMessage lstMessage, int i) {
            this.shareViewHolder.a(bindDataInit(message, this.shareViewHolder), i, CenterTemplateBinder.this);
            impr(message, lstMessage);
        }

        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder, android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showForward() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showReply() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showRevoke() {
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<CenterTemplateHolder> asVar, Message message, int i) {
        asVar.o().bindData(message, message.getLstMessage(), m(message));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public CenterTemplateHolder n(ViewGroup viewGroup, int i) {
        return new CenterTemplateHolder(this.f, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c00d2, viewGroup, false), l(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int m(Message message) {
        return 2;
    }
}
