package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.au;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.NewBubbleConstraintLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MultiMediaStatusEntity;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.VoiceMsgBinder;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.VoiceMsgMessage;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.fe;
import java.io.File;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VoiceMsgBinder extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<VoiceMsgViewHolder> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class VoiceMsgViewHolder extends BaseViewHolder {
        private View itemView;
        MessageFlowProps messageProps;
        private fe shareViewHolder;

        public void bindData(final Message message, int i) {
            boolean z;
            boolean z2;
            boolean z3;
            NewBubbleConstraintLayout newBubbleConstraintLayout;
            Message bindDataInit = bindDataInit(message, this.shareViewHolder);
            MultiMediaStatusEntity o = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().o(message, 65);
            if (6 == o.getMultiMediaStatus()) {
                z = true;
            } else {
                z = false;
            }
            if (3 == o.getMultiMediaStatus()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "voice_msg_unread");
            fe feVar = this.shareViewHolder;
            if (h != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h)) {
                z3 = true;
            } else {
                z3 = false;
            }
            feVar.a(bindDataInit, i, z3, z, z2, new View.OnClickListener(this, message) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.z

                /* renamed from: a  reason: collision with root package name */
                private final VoiceMsgBinder.VoiceMsgViewHolder f12585a;
                private final Message b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12585a.lambda$bindData$0$VoiceMsgBinder$VoiceMsgViewHolder(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12585a = this;
                    this.b = message;
                }
            });
            if (i == 1 && au.c(this.messageProps.pageProps) && (newBubbleConstraintLayout = (NewBubbleConstraintLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090df1)) != null) {
                newBubbleConstraintLayout.setEdgeWidth(2);
                newBubbleConstraintLayout.setBubbleColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#FFEDEB"));
                newBubbleConstraintLayout.setEdgeColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#F5E3E1"));
            }
            String voiceFilePath = VoiceMsgMessage.getVoiceFilePath(message);
            if (TextUtils.isEmpty(voiceFilePath) || !com.xunmeng.pinduoduo.aop_defensor.l.G(new File(voiceFilePath))) {
                this.messageProps.singleEventDispatch.dispatchSingleEvent(Event.obtain("msg_flow_download_voice_msg", message));
            }
        }

        public VoiceMsgViewHolder(MessageFlowProps messageFlowProps, View view, int i) {
            super(messageFlowProps, view);
            fe feVar = new fe();
            this.shareViewHolder = feVar;
            this.itemView = view;
            this.messageProps = messageFlowProps;
            feVar.u(view, i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$bindData$0$VoiceMsgBinder$VoiceMsgViewHolder(Message message, View view) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "voice_msg_click_play", true);
            com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "voice_msg_transient_play_method", null);
            this.messageProps.singleEventDispatch.dispatchSingleEvent(Event.obtain("msg_flow_click_play_voice_msg", message));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showEarPhonePlay() {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showForward() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showMultiSelect() {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showReply() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.BaseViewHolder
        public boolean showRevoke() {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<VoiceMsgViewHolder> asVar, Message message, int i) {
        asVar.o().bindData(message, m(message));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public VoiceMsgViewHolder n(ViewGroup viewGroup, int i) {
        int i2;
        int l = l(i);
        if (l == 0) {
            i2 = R.layout.pdd_res_0x7f0c012b;
        } else {
            i2 = R.layout.pdd_res_0x7f0c012c;
        }
        return new VoiceMsgViewHolder(this.f, LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false), l);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected boolean q() {
        return false;
    }
}
