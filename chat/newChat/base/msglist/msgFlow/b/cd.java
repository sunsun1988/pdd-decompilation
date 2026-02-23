package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b;

import android.os.Build;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.VoiceMsgInputComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.VoiceMsgMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class cd {

    /* renamed from: a  reason: collision with root package name */
    public MsgPageProps f12363a;
    public VoiceMsgInputComponent b;
    public Message c;
    public boolean d;
    private final Runnable m = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.ce

        /* renamed from: a  reason: collision with root package name */
        private final cd f12364a;

        @Override // java.lang.Runnable
        public void run() {
            this.f12364a.i();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f12364a = this;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.cd$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.a> {
        final /* synthetic */ Message c;

        AnonymousClass1(Message message) {
            this.c = message;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731K", "0");
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().i(com.xunmeng.pinduoduo.aop_defensor.p.c(this.c.getId()));
            cd.this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_release_audio_focus", null));
            cd.this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_close_mute_tip_popup", null));
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: e */
        public void a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.a aVar) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731D", "0");
            String str = (String) m.b.a(aVar).g(cj.f12369a).c(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.c.getExt(), "voice_msg_file_path", str);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(cd.this.f12363a.identifier).t(this.c);
            }
            if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().o(this.c, 65).getMultiMediaStatus() != 7) {
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().h(com.xunmeng.pinduoduo.aop_defensor.p.c(this.c.getId()));
                cd.this.h(this.c);
            }
        }
    }

    public boolean e(final Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_click_play_voice_msg", event.name)) {
            Message message = (Message) event.object;
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(message.getTempExt(), "voice_msg_click_play");
            if (h != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "voice_msg_click_play", false);
                if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().o(message, 65).getMultiMediaStatus() == 6) {
                    com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().j();
                    this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_release_audio_focus", null));
                    return true;
                }
            }
            this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_before_play_voice_msg", message));
            g(message);
            return true;
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_auto_play_next_voice_msg", event.name)) {
            return false;
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("VoiceMsgPresenter#nextVoiceMsg", new Runnable(this, event) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.cf

                /* renamed from: a  reason: collision with root package name */
                private final cd f12365a;
                private final Event b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12365a.l(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12365a = this;
                    this.b = event;
                }
            });
            return true;
        }
    }

    public void f(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_msg_has_revoked", event.name) || com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_msg_has_deleted", event.name)) {
            final long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) event.object);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("VoiceMsgPresenter#revokeDelete", new Runnable(this, c) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.cg

                /* renamed from: a  reason: collision with root package name */
                private final cd f12366a;
                private final long b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12366a.k(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12366a = this;
                    this.b = c;
                }
            });
        }
    }

    public void g(final Message message) {
        boolean z;
        JsonElement jsonElement;
        if (Build.VERSION.SDK_INT >= 16) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731E", "0");
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "voice_msg_unread");
            if (h != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h)) {
                z = true;
            } else {
                z = false;
            }
            this.d = z;
            com.xunmeng.pinduoduo.aop_defensor.l.I(message.getExt(), "voice_msg_unread", false);
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.f12363a.identifier).t(message);
            if (this.d && message.getLstMessage() != null && !message.getLstMessage().isFrom_me()) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "VoiceMsgPresenter#convRefresh", new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.ch

                    /* renamed from: a  reason: collision with root package name */
                    private final cd f12367a;
                    private final Message b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12367a.j(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12367a = this;
                        this.b = message;
                    }
                });
            }
            String voiceFilePath = VoiceMsgMessage.getVoiceFilePath(message);
            if (!TextUtils.isEmpty(voiceFilePath) && com.xunmeng.pinduoduo.aop_defensor.l.G(new File(voiceFilePath))) {
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().h(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()));
                h(message);
                return;
            }
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().g(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()));
            JsonObject info = message.getLstMessage().getInfo();
            if (info != null && (jsonElement = info.get("download_url")) != null) {
                String asString = jsonElement.getAsString();
                if (!TextUtils.isEmpty(asString)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000731J", "0");
                    com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.a.a.b.a(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()), asString, new AnonymousClass1(message));
                }
            }
        }
    }

    public void h(Message message) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_request_audio_focus", null));
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732b", "0");
            this.c = message;
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.b.a().b();
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.m);
            if (!this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_is_component_stop", null))) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VoiceMsgPresenter#playAudio", this.m, 150L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 16) {
            String voiceFilePath = VoiceMsgMessage.getVoiceFilePath(this.c);
            if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().c == 2) {
                z = true;
            } else {
                z = false;
            }
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.c.getTempExt(), "voice_msg_transient_play_method");
            if (h != null) {
                z = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h);
            }
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.b.a().d(z, voiceFilePath, new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.cd.2
                @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a
                public void a(boolean z2) {
                    cd.this.b.dispatchSingleEvent(Event.obtain("msg_flow_switch_audio_manager_mode", Boolean.valueOf(z2)));
                }

                @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a
                public void b() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000731C", "0");
                    com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().i(com.xunmeng.pinduoduo.aop_defensor.p.c(cd.this.c.getId()));
                    cd.this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_close_mute_tip_popup", null));
                    cd.this.b.dispatchSingleEvent(Event.obtain("switch_screen_on_off", true));
                    if (cd.this.d) {
                        cd.this.b.dispatchSingleEvent(Event.obtain("msg_flow_auto_play_next_voice_msg", cd.this.c));
                    } else {
                        cd.this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_release_audio_focus", null));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Event event) {
        AbsUIComponent findComponent = this.b.findComponent("MsgFlowComponent");
        if (findComponent instanceof MsgFlowComponent) {
            List<Message> messageList = ((MsgFlowComponent) findComponent).getMessageList();
            int indexOf = messageList.indexOf((Message) event.object);
            if (indexOf < com.xunmeng.pinduoduo.aop_defensor.l.u(messageList) - 1) {
                int i = indexOf + 1;
                while (true) {
                    if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(messageList)) {
                        break;
                    }
                    Message message = (Message) com.xunmeng.pinduoduo.aop_defensor.l.y(messageList, i);
                    if (message.getType() == 65) {
                        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "voice_msg_unread");
                        if (h != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "voice_msg_click_play", true);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(message.getTempExt(), "voice_msg_transient_play_method", null);
                            this.b.dispatchSingleEvent(Event.obtain("msg_flow_click_play_voice_msg", message));
                            return;
                        }
                    } else {
                        i++;
                    }
                }
            }
            this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_release_audio_focus", null));
        }
    }

    public cd(VoiceMsgInputComponent voiceMsgInputComponent, MsgPageProps msgPageProps) {
        this.f12363a = msgPageProps;
        this.b = voiceMsgInputComponent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Message message) {
        String str;
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f12363a.identifier).l(this.f12363a.uid);
        if (l != null) {
            Map<String, Object> ext = l.getExt();
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) m.a.a(message).g(ci.f12368a).c(0L));
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(ext, "conversation_last_received_voice_msg_local_id");
            if (h instanceof String) {
                str = (String) h;
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.equals(String.valueOf(c), str) || com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(String.valueOf(c), str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(ext, "conversation_last_received_voice_msg_local_id", String.valueOf(c));
                com.xunmeng.pinduoduo.aop_defensor.l.I(ext, "conversation_is_last_voice_msg_unread", false);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f12363a.identifier).s(l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(long j) {
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().n(j) == 6) {
            this.b.dispatchSingleEvent(Event.obtain("msg_flow_card_close_mute_tip_popup", true));
        }
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().i(j);
    }
}
