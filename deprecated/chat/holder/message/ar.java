package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.co;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ar extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q implements com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a {
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar e = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar().f(true).j(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#A6E74B")).h(true);
    private co f = new co();

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a
    public void b(Message message, ClickAction clickAction) {
        if (this.eventListener != null) {
            this.eventListener.b(message, clickAction);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(final Message message, Event event) {
        if (event == null) {
            return;
        }
        if (TextUtils.equals(event.name, "msg_update_message_item")) {
            com.xunmeng.pinduoduo.chat.sync.a.a.b().c(new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.au

                /* renamed from: a  reason: collision with root package name */
                private final ar f14009a;
                private final Message b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14009a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14009a = this;
                    this.b = message;
                }
            });
        } else if (this.eventListener != null) {
            this.eventListener.handleEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(final Message message) {
        this.f.a(message, this, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, message) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.as

            /* renamed from: a  reason: collision with root package name */
            private final ar f14007a;
            private final Message b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f14007a.c(this.b, (Event) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14007a = this;
                this.b = message;
            }
        });
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.p()) {
            this.f.c(message, getAttachView(), ScreenUtil.px2dip(this.bubbleLayout.getLayoutParams().width));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        int i;
        this.bubbleLayout = this.view.findViewById(R.id.pdd_res_0x7f09100f);
        if (getDirection() == TViewHolder.Direction.RIGHT) {
            i = 1;
        } else {
            i = 0;
        }
        this.f.u(this.view, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Message message) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.mProps.identifier).t(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        if (getDirection() == TViewHolder.Direction.RIGHT) {
            return R.layout.pdd_res_0x7f0c0724;
        }
        return R.layout.pdd_res_0x7f0c071b;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k
    public void trackImpr() {
        super.trackImpr();
        this.f.D();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f, at.f14008a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar getMsgBubbleConfig() {
        return this.e;
    }
}
