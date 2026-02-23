package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.Emoticon;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.ResourceGif;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.InputPanelComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.a;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.InputPanelAtControl;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.TextMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class an {
    private MsgPageProps J;
    private p L;
    private by M;
    private InputPanelComponent N;
    private bk P;
    private v Q;
    private boolean R;
    private Handler K = ThreadPool.getInstance().getMainHandler2(ThreadBiz.Chat);

    /* renamed from: a  reason: collision with root package name */
    public InputPanelAtControl f12151a = new InputPanelAtControl();
    private a O = new a();

    private void S(Event event) {
        g(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "requestCode")), com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "resultCode")), (Intent) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "intent"));
    }

    private void T(String str) {
        com.google.gson.g gVar;
        String str2 = this.J.identifier;
        String str3 = this.J.selfUserId;
        String str4 = this.J.uid;
        Message message = this.P.f12173a;
        v vVar = this.Q;
        if (vVar != null) {
            gVar = vVar.f(str);
        } else {
            gVar = null;
        }
        TextMessage.sendTextMessageWithAt(str2, str3, str4, str, message, gVar);
    }

    private void W(Object obj) {
        String str;
        if (obj instanceof Message) {
            Message message = (Message) obj;
            if (com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "last_Revoked_Msg") == null) {
                str = com.pushsdk.a.d;
            } else {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "last_Revoked_Msg");
            }
            if (!TextUtils.isEmpty(str)) {
                LstMessage lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, LstMessage.class);
                if (lstMessage.getType() != 0) {
                    return;
                }
                final String content = lstMessage.getContent();
                if (!TextUtils.isEmpty(content) && !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.l.l(content))) {
                    this.K.postDelayed(new Runnable(this, content) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ar

                        /* renamed from: a  reason: collision with root package name */
                        private final an f12155a;
                        private final String b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f12155a.v(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12155a = this;
                            this.b = content;
                        }
                    }, 100L);
                }
                final JsonObject quoteMsg = lstMessage.getQuoteMsg();
                if (quoteMsg != null && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_revoke_msg_edit_quotemsg_5790", true)) {
                    String str2 = (String) m.b.a(com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "quote_msg_revoked")).g(as.f12156a).b();
                    if (!TextUtils.equals(str2, "1") && !TextUtils.equals(str2, "2")) {
                        final String str3 = (String) m.b.a(quoteMsg).g(at.f12157a).g(au.f12158a).c(com.pushsdk.a.d);
                        ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "InputPanelPresenter#editRevokeMsg", new Runnable(this, str3, quoteMsg) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.av

                            /* renamed from: a  reason: collision with root package name */
                            private final an f12159a;
                            private final String b;
                            private final JsonObject c;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f12159a.s(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f12159a = this;
                                this.b = str3;
                                this.c = quoteMsg;
                            }
                        }, 100L);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(String str) {
        this.N.showDraft(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(ResourceGif resourceGif) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, resourceGif.getConversationDescription());
        jsonObject.add("info", (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new Gson().toJson(resourceGif), JsonObject.class));
        jsonObject.addProperty("type", (Number) 71);
        DefaultMessage.sendMessage(this.J.identifier, 71, this.J.selfUserId, this.J.uid, jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(Emoticon emoticon) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, emoticon.getConversationDescription());
        jsonObject.add("info", (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new Gson().toJson(emoticon), JsonObject.class));
        jsonObject.addProperty("type", (Number) 67);
        DefaultMessage.sendMessage(this.J.identifier, 67, this.J.selfUserId, this.J.uid, jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(GifMessage gifMessage) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.GifMessage.sendGifMessage(this.J.identifier, this.J.selfUserId, this.J.uid, gifMessage);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(final String str, String str2) {
        this.O.b(str2, this.J, new a.InterfaceC0547a(this, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bb
            private final an b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.a.InterfaceC0547a
            public void a() {
                this.b.G(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H() {
        this.M.b(com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I() {
        this.M.b(com.pushsdk.a.d);
    }

    public void b() {
        ((com.xunmeng.pinduoduo.chat.service.vita.a) com.xunmeng.pinduoduo.chat.api.foundation.o.a(com.xunmeng.pinduoduo.chat.service.vita.a.class)).a();
    }

    public void c() {
        this.P.c();
        v vVar = this.Q;
        if (vVar != null) {
            vVar.b();
        }
    }

    public boolean d(Event event) {
        if (this.P.b(event)) {
            return true;
        }
        return false;
    }

    public boolean e(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_revoke_click_reedit", event.name)) {
            W(event.object);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_inputpanel_hide_panel", event.name)) {
            this.N.hidePanel();
            return true;
        } else if (this.P.b(event)) {
            return true;
        } else {
            v vVar = this.Q;
            if (vVar != null && vVar.d(event)) {
                return true;
            }
            return false;
        }
    }

    public void f(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_on_activity_result", event.name)) {
            S(event);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_inputpanel_hide_panel", event.name)) {
            this.N.hidePanel();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("change_multi_select_mode", event.name)) {
            this.N.hidePanel();
            this.N.switchVisible(!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object));
        }
        this.P.b(event);
    }

    public void g(int i, int i2, Intent intent) {
        this.L.c(i, i2, intent);
    }

    public void h() {
        v vVar = this.Q;
        if (vVar != null) {
            vVar.g();
        }
    }

    public void j(ImageAction imageAction, int i) {
        this.L.d(imageAction, i);
    }

    public void k(final String str) {
        com.xunmeng.pinduoduo.chat.base.c.s.a("InputPanelPresenter", "onSendMessageClick sendText: " + str);
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "InputPanelPresenter#onSendMessageClick", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bd

            /* renamed from: a  reason: collision with root package name */
            private final an f12167a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12167a.H();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12167a = this;
            }
        });
        if (TextUtils.isEmpty(str)) {
            ToastUtil.showToast(NewBaseApplication.getContext(), ImString.getString((int) R.string.chat_message_is_empty));
            return;
        }
        this.N.dispatchSingleEvent(Event.obtain("inputpanel_send_click_event", str));
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InputPanelPresenter#onSendMessageClick", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.be

            /* renamed from: a  reason: collision with root package name */
            private final an f12168a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12168a.E(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12168a = this;
                this.b = str;
            }
        });
        this.N.hideReplyLayout();
    }

    public void o(CharSequence charSequence) {
        this.M.a(charSequence);
    }

    public void p(String str, int i) {
        this.M.b(str);
        v vVar = this.Q;
        if (vVar != null) {
            vVar.c(str, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(String str) {
        this.N.appendEditText(str);
    }

    public an(InputPanelComponent inputPanelComponent, MsgPageProps msgPageProps) {
        this.R = false;
        this.N = inputPanelComponent;
        this.J = msgPageProps;
        this.L = new p(inputPanelComponent, msgPageProps);
        this.M = new by(inputPanelComponent, msgPageProps);
        this.P = new bk(inputPanelComponent, msgPageProps);
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(msgPageProps).g(ao.f12152a).g(ap.f12153a).g(ba.f12165a).c(false));
        this.R = g;
        if (g) {
            this.Q = new v(inputPanelComponent, msgPageProps, this.f12151a);
        }
    }

    private void U(Context context, int i) {
        NewEventTrackerUtils.with(context).pageElSn(i).click().track();
    }

    private void V() {
        if (com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.J.identifier).l(this.J.uid) == null) {
            Conversation createConv = Conversation.createConv(this.J.identifier);
            createConv.setUid(this.J.uid);
            createConv.setLogo(this.J.userInfo.avatar);
            createConv.setNickName(this.J.userInfo.nickname);
            createConv.setLastMessageStatus(1);
            createConv.setPin(false);
            createConv.setDisplayTime(System.currentTimeMillis() / 1000);
            createConv.setUpdateTime(System.currentTimeMillis() / 1000);
            createConv.setDraft(com.pushsdk.a.d);
            createConv.setSummary(com.pushsdk.a.d);
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.J.identifier).o(createConv);
            PLog.logI("InputPanelPresenter", "createConversationIfNotExist " + this.J.identifier + " props.uid " + this.J.uid, "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(final String str) {
        V();
        this.O.a(str, this.J, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.az

            /* renamed from: a  reason: collision with root package name */
            private final an f12163a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12163a.F(this.b, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12163a = this;
                this.b = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(String str) {
        T(str);
        this.P.e();
    }

    public void i() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "InputPanelPresenter#onComponentDestroy", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bc

            /* renamed from: a  reason: collision with root package name */
            private final an f12166a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12166a.I();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12166a = this;
            }
        });
    }

    public void l(final GifMessage gifMessage) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InputPanelPresenter#onClickGif", new Runnable(this, gifMessage) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bf

            /* renamed from: a  reason: collision with root package name */
            private final an f12169a;
            private final GifMessage b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12169a.D(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12169a = this;
                this.b = gifMessage;
            }
        });
        U(this.J.fragment.getContext(), 2012071);
    }

    public void m(final Emoticon emoticon) {
        if (TextUtils.isEmpty(emoticon.getResourceId()) && emoticon.getImgInfo() != null) {
            emoticon.setResourceId(com.xunmeng.pinduoduo.chat.api.utils.c.a(emoticon.getImgInfo().getUrl()));
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InputPanelPresenter#onClickCustomGif", new Runnable(this, emoticon) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bg

            /* renamed from: a  reason: collision with root package name */
            private final an f12170a;
            private final Emoticon b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12170a.C(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12170a = this;
                this.b = emoticon;
            }
        });
    }

    public void n(final ResourceGif resourceGif) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InputPanelPresenter#onClickResourceGif", new Runnable(this, resourceGif) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bh

            /* renamed from: a  reason: collision with root package name */
            private final an f12171a;
            private final ResourceGif b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12171a.B(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12171a = this;
                this.b = resourceGif;
            }
        });
    }

    public void q() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "InputPanelPresenter#showDraft", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bi

            /* renamed from: a  reason: collision with root package name */
            private final an f12172a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12172a.z();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12172a = this;
            }
        });
    }

    public void r(final String str) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "InputPanelPresenter#saveDraft", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.aq

            /* renamed from: a  reason: collision with root package name */
            private final an f12154a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12154a.w(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12154a = this;
                this.b = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(String str, JsonObject jsonObject) {
        if (com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.J.identifier).m(str, com.pushsdk.a.d) != null) {
            this.P.g(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(String str) {
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l((String) m.b.a(str).g(aw.f12160a).c(com.pushsdk.a.d));
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(l, com.pushsdk.a.d)) {
            V();
        }
        Conversation l2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.J.identifier).l(this.J.uid);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(l, com.xunmeng.pinduoduo.aop_defensor.l.l((String) m.b.a(l2).g(ax.f12161a).c(com.pushsdk.a.d))) && l2 != null) {
            l2.setDraft(l);
            if (!TextUtils.isEmpty(l)) {
                l2.setUpdateTime(TimeStamp.getRealLocalTimeV2() / 1000);
            }
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.J.identifier).s(l2);
        }
        this.P.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z() {
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.J.identifier).l(this.J.uid);
        if (l == null) {
            return;
        }
        String draft = l.getDraft();
        if (!TextUtils.isEmpty(draft)) {
            final String c = this.f12151a.c(draft, this.J, this.R);
            this.K.postDelayed(new Runnable(this, c) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ay

                /* renamed from: a  reason: collision with root package name */
                private final an f12162a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12162a.A(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12162a = this;
                    this.b = c;
                }
            }, 400L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String u(Object obj) {
        return (String) obj;
    }
}
