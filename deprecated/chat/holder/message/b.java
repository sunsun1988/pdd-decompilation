package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q {
    private com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.u b = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.u();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(Message message, View view) {
        this.eventListener.handleEvent(Event.obtain("msg_flow_card_revoke_click_reedit", message));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(final Message message) {
        this.b.b(this.messageListItem, 2, this.eventListener, new View.OnClickListener(this, message) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.c

            /* renamed from: a  reason: collision with root package name */
            private final b f14018a;
            private final Message b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14018a.a(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14018a = this;
                this.b = message;
            }
        }, false, null, TextUtils.equals(this.messageListItem.getLstMessage().getFrom().getUid(), com.aimi.android.common.auth.b.g()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        this.b.a(this.mMsgContentContainer, 2);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k
    protected int getBubbleBottomMargin() {
        return this.systemBottomMargin;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        return R.layout.pdd_res_0x7f0c00d9;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public TViewHolder.Direction getDirection() {
        return TViewHolder.Direction.MIDDLE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public boolean middleMessageShowSelect() {
        return false;
    }
}
