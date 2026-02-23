package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.NewBubbleConstraintLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.ar;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.LiaoliaoRedEnvelopeBinder;
import com.xunmeng.pinduoduo.deprecated.chat.entity.UserRedEnvelope;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.br;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LiaoliaoRedEnvelopeBinder extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<LiaoliaoRedEnvelopeViewHolder> {
    private ar x = new ar().f(true).h(true).i(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#FA9D33")).j(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#FA9D33"));

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class LiaoliaoRedEnvelopeViewHolder extends BaseViewHolder {
        private br shareViewHolder;

        public LiaoliaoRedEnvelopeViewHolder(MessageFlowProps messageFlowProps, View view, int i) {
            super(messageFlowProps, view);
            br brVar = new br();
            this.shareViewHolder = brVar;
            brVar.a(view, i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$bindData$2$LiaoliaoRedEnvelopeBinder$LiaoliaoRedEnvelopeViewHolder(final UserRedEnvelope userRedEnvelope, int i, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, final Message message, View view) {
            if (!a.a(1000L) && userRedEnvelope != null) {
                NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(4223361).click().track();
                if (i == 0) {
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(message, userRedEnvelope) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.e

                        /* renamed from: a  reason: collision with root package name */
                        private final Message f12505a;
                        private final UserRedEnvelope b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a) obj).b(this.f12505a, this.b.toAction);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12505a = message;
                            this.b = userRedEnvelope;
                        }
                    });
                } else if (i == 1) {
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(message, userRedEnvelope) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.f

                        /* renamed from: a  reason: collision with root package name */
                        private final Message f12506a;
                        private final UserRedEnvelope b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a) obj).b(this.f12506a, this.b.fromAction);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12506a = message;
                            this.b = userRedEnvelope;
                        }
                    });
                } else {
                    PLog.logW(com.pushsdk.a.d, "\u0005\u000731j", "0");
                }
                LiaoliaoRedEnvelopeBinder.this.f.singleEventDispatch.dispatchSingleEvent(Event.obtain("hide_keyboard_only_event", null));
            }
        }

        private void impr(Message message) {
            Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(message.getTempExt(), "has_impr");
            if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "has_impr", true);
            NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(4223361).impr().track();
        }

        public void bindData(Message message, NewBubbleConstraintLayout newBubbleConstraintLayout) {
            impr(message);
            final Message bindDataInit = bindDataInit(message, this.shareViewHolder);
            final int m = LiaoliaoRedEnvelopeBinder.this.m(message);
            final LiaoliaoRedEnvelopeBinder liaoliaoRedEnvelopeBinder = LiaoliaoRedEnvelopeBinder.this;
            final UserRedEnvelope userRedEnvelope = (UserRedEnvelope) message.getInfo(UserRedEnvelope.class);
            this.shareViewHolder.b(bindDataInit, userRedEnvelope, new View.OnClickListener(this, userRedEnvelope, m, liaoliaoRedEnvelopeBinder, bindDataInit) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.d

                /* renamed from: a  reason: collision with root package name */
                private final LiaoliaoRedEnvelopeBinder.LiaoliaoRedEnvelopeViewHolder f12504a;
                private final UserRedEnvelope b;
                private final int c;
                private final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a d;
                private final Message e;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12504a.lambda$bindData$2$LiaoliaoRedEnvelopeBinder$LiaoliaoRedEnvelopeViewHolder(this.b, this.c, this.d, this.e, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12504a = this;
                    this.b = userRedEnvelope;
                    this.c = m;
                    this.d = liaoliaoRedEnvelopeBinder;
                    this.e = bindDataInit;
                }
            }, m, newBubbleConstraintLayout);
            refreshTransparent(LiaoliaoRedEnvelopeBinder.this.f.pageProps.pageConfig.isTransparent());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showForward() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showMultiSelect() {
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

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {
        private static long b;

        public static synchronized boolean a(long j) {
            synchronized (a.class) {
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - b;
                if (0 < j2 && j2 < j) {
                    return true;
                }
                b = currentTimeMillis;
                return false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<LiaoliaoRedEnvelopeViewHolder> asVar, Message message, int i) {
        asVar.o().bindData(message, asVar.d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public LiaoliaoRedEnvelopeViewHolder n(ViewGroup viewGroup, int i) {
        return new LiaoliaoRedEnvelopeViewHolder(this.f, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0160, viewGroup, false), l(i));
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected ar p() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected boolean q() {
        return false;
    }
}
