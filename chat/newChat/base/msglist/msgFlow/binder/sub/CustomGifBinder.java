package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.CustomGifBinder;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CustomGifBinder extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<CustomGifViewHolder> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class CustomGifViewHolder extends BaseViewHolder {
        MessageFlowProps messageProps;
        private com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.v shareViewHolder;

        public void bindData(final Message message, LstMessage lstMessage, final int i) {
            final Message bindDataInit = bindDataInit(message, this.shareViewHolder);
            this.shareViewHolder.g = new View.OnClickListener(this, message) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.a

                /* renamed from: a  reason: collision with root package name */
                private final CustomGifBinder.CustomGifViewHolder f12478a;
                private final Message b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12478a.lambda$bindData$0$CustomGifBinder$CustomGifViewHolder(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12478a = this;
                    this.b = message;
                }
            };
            this.shareViewHolder.h = new View.OnLongClickListener(this, bindDataInit, i) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.b

                /* renamed from: a  reason: collision with root package name */
                private final CustomGifBinder.CustomGifViewHolder f12502a;
                private final Message b;
                private final int c;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return this.f12502a.lambda$bindData$1$CustomGifBinder$CustomGifViewHolder(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12502a = this;
                    this.b = bindDataInit;
                    this.c = i;
                }
            };
            this.shareViewHolder.N(bindDataInit, i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean lambda$bindData$1$CustomGifBinder$CustomGifViewHolder(Message message, int i, View view) {
            ArrayList arrayList = new ArrayList(this.shareViewHolder.w(message, i));
            if (!com.xunmeng.pinduoduo.chat.base.c.b.b(arrayList)) {
                this.shareViewHolder.v(true);
                com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.b(view, arrayList, this.shareViewHolder.q);
                return true;
            }
            this.shareViewHolder.v(false);
            return false;
        }

        public CustomGifViewHolder(MessageFlowProps messageFlowProps, View view, int i) {
            super(messageFlowProps, view);
            com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.v vVar = new com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.v();
            this.shareViewHolder = vVar;
            this.messageProps = messageFlowProps;
            vVar.u(view, i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$bindData$0$CustomGifBinder$CustomGifViewHolder(Message message, View view) {
            if (!aa.a() && com.xunmeng.pinduoduo.chat.biz.emotion.c.c.c(this.messageProps.identifier)) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "identifier", this.messageProps.identifier);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "selfUserId", this.messageProps.pageProps.selfUserId);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "messageId", message.getId().toString());
                RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(view.getContext(), "pdd_chat_gif_detail.html").s(new JSONObject(hashMap)));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<CustomGifViewHolder> asVar, Message message, int i) {
        asVar.o().bindData(message, message.getLstMessage(), m(message));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public CustomGifViewHolder n(ViewGroup viewGroup, int i) {
        int l = l(i);
        return new CustomGifViewHolder(this.f, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c00e4, viewGroup, false), l);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected boolean q() {
        return false;
    }
}
