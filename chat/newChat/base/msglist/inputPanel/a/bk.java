package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a;

import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.InputPanelComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.GroupInfoManager;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bk {

    /* renamed from: a  reason: collision with root package name */
    public Message f12173a;
    private MsgPageProps n;
    private InputPanelComponent o;

    public boolean b(Event event) {
        Message message;
        if (event == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_reply_long_click", event.name)) {
            j(event.object);
            q(event.object);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("inputpanel_reply_layout_close_click_event", event.name)) {
            this.f12173a = null;
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_msg_has_revoked", event.name) || com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_msg_has_deleted", event.name)) {
            if ((event.object instanceof Long) && (message = this.f12173a) != null && message.getId() != null && this.f12173a.getId().equals((Long) event.object)) {
                this.f12173a = null;
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MsgReplyPresenter#hideReplyLayout1", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bl

                    /* renamed from: a  reason: collision with root package name */
                    private final bk f12174a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12174a.l();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12174a = this;
                    }
                });
            }
            return true;
        } else {
            return false;
        }
    }

    public void e() {
        this.f12173a = null;
        this.o.hideReplyLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void j(Object obj) {
        Message message = (Message) obj;
        this.f12173a = message;
        if (s(message.getLstMessage())) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_chat_reply_time_too_old));
            this.f12173a = null;
            return;
        }
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(this.n).g(br.f12180a).g(bs.f12181a).g(bt.f12182a).c(false));
        String str = com.pushsdk.a.d;
        if (g) {
            GroupInfoManager.MemberUserInfo c = GroupInfoManager.b().c(this.n.identifier, this.n.uid, this.f12173a.getFrom());
            if (c != null) {
                str = c.getDisplayName();
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(this.f12173a.getFrom(), this.n.uid)) {
            if (this.n.userInfo != null) {
                str = this.n.userInfo.nickname;
            }
        } else {
            str = com.aimi.android.common.auth.b.v();
        }
        this.o.showReplyLayout(str, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.a((LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.f12173a.getMessageBody(), LstMessage.class)));
    }

    private void q(final Object obj) {
        if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(this.n).g(bu.f12183a).g(bv.f12184a).g(bw.f12185a).c(false))) {
            return;
        }
        final Message message = (Message) obj;
        if (s(message.getLstMessage())) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MsgReplyPresenter#dispatchAvatarLongClickEvent", new Runnable(this, message, obj) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bx

            /* renamed from: a  reason: collision with root package name */
            private final bk f12186a;
            private final Message b;
            private final Object c;

            @Override // java.lang.Runnable
            public void run() {
                this.f12186a.k(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12186a = this;
                this.b = message;
                this.c = obj;
            }
        });
    }

    public void g(JsonObject jsonObject) {
        final Message b = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.b((LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, LstMessage.class));
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "msg_reply", new Runnable(this, b) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bp

            /* renamed from: a  reason: collision with root package name */
            private final bk f12178a;
            private final Message b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12178a.h(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12178a = this;
                this.b = b;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        this.o.hideReplyLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        this.o.hideReplyLayout();
    }

    public bk(InputPanelComponent inputPanelComponent, MsgPageProps msgPageProps) {
        this.o = inputPanelComponent;
        this.n = msgPageProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m() {
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.n.identifier).l(this.n.uid);
        if (l != null && this.f12173a != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(l.getExt(), "last_reply_msg", com.xunmeng.pinduoduo.chat.api.foundation.f.e(this.f12173a));
            l.setUpdateTime(TimeStamp.getRealLocalTimeV2() / 1000);
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.n.identifier).s(l);
        }
    }

    private boolean s(LstMessage lstMessage) {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_reply_remove_60_6030", true) && !TextUtils.isEmpty(lstMessage.getTs()) && (com.xunmeng.pinduoduo.aop_defensor.h.d(lstMessage.getTs()) * 1000) + 5184000000L < TimeStamp.getRealLocalTimeV2()) {
            return true;
        }
        return false;
    }

    public void c() {
        ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "MsgReplyPresenter#onComponentStart", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bm

            /* renamed from: a  reason: collision with root package name */
            private final bk f12175a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12175a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12175a = this;
            }
        }, 400L);
    }

    public void d() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MsgReplyPresenter#saveReplyMsgOnStop", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bq

            /* renamed from: a  reason: collision with root package name */
            private final bk f12179a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12179a.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12179a = this;
            }
        });
    }

    public void f() {
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.n.identifier).l(this.n.uid);
        if (l == null) {
            return;
        }
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(l.getExt(), "last_reply_msg");
        if (h instanceof String) {
            String str = (String) h;
            if (!TextUtils.isEmpty(str)) {
                final Message message = (Message) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, DefaultMessage.class);
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MsgReplyPresenter#showReplyMsg", new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bn

                    /* renamed from: a  reason: collision with root package name */
                    private final bk f12176a;
                    private final Message b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12176a.j(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12176a = this;
                        this.b = message;
                    }
                });
                com.xunmeng.pinduoduo.aop_defensor.l.I(l.getExt(), "last_reply_msg", com.pushsdk.a.d);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.n.identifier).s(l);
                return;
            }
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MsgReplyPresenter#showReplyMsg2", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.bo

            /* renamed from: a  reason: collision with root package name */
            private final bk f12177a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12177a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12177a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Message message, Object obj) {
        if (!TextUtils.equals(message.getFrom(), this.n.selfUserId)) {
            this.o.dispatchSingleEvent(Event.obtain("msg_flow_card_avatar_long_click", (Message) obj));
        }
    }
}
