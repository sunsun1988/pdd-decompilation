package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.viewholder;

import android.arch.lifecycle.LifecycleOwner;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.e;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.LegoCardContext;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.aj;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.props.LegoCardProps;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoDynamicCenterHolder extends AbsLegoDynamicHolder {
    public Message message;
    private aj shareHolder;

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.viewholder.AbsLegoDynamicHolder
    public void bindData(Message message, ViewGroup viewGroup, int i) {
        if (message == null) {
            return;
        }
        this.message = message;
        bindDataInit(message, this.shareHolder);
        this.shareHolder.a(message, i);
        this.shareHolder.b(message, viewGroup);
        refreshTransparent(this.mMessageProps.pageProps.pageConfig.isTransparent());
    }

    public e getEventHandler() {
        return new e() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.viewholder.LegoDynamicCenterHolder.1
            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                if (event == null) {
                    return false;
                }
                if (l.R("lego_card_view_delete_message", event.name)) {
                    LegoDynamicCenterHolder.this.mMessageProps.eventDispatch.dispatchEvent(Event.obtain("msg_flow_card_delete_long_click", LegoDynamicCenterHolder.this.message));
                    return true;
                } else if (l.R("lego_card_view_open_wechat", event.name)) {
                    LegoDynamicCenterHolder.this.mMessageProps.eventDispatch.dispatchEvent(Event.obtain("open_other_app", event.object, event.extInfo));
                    return true;
                } else if (l.R("lego_card_show_toast_when_app_resume", event.name)) {
                    LegoDynamicCenterHolder.this.mMessageProps.eventDispatch.dispatchEvent(Event.obtain("show_toast_when_app_resume", event.object));
                    return true;
                } else {
                    return false;
                }
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder, android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        this.shareHolder.f();
    }

    public LegoDynamicCenterHolder(MessageFlowProps messageFlowProps, View view, int i, LegoCardContext legoCardContext) {
        super(messageFlowProps, view);
        aj ajVar = new aj();
        this.shareHolder = ajVar;
        ajVar.u(view, i);
        this.shareHolder.c(new LegoCardProps(messageFlowProps));
        this.shareHolder.v(false);
        this.shareHolder.e(getEventHandler());
        this.shareHolder.d(legoCardContext);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
    public void traceImpr(Message message) {
        super.traceImpr(message);
        this.shareHolder.D();
    }
}
