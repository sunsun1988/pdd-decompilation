package com.xunmeng.pinduoduo.chat.daren.c;

import android.os.Handler;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.daren.setting.model.bean.DarenProfileResponse;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public MsgPageProps f10723a;
    private Handler e = ThreadPool.getInstance().getMainHandler2(ThreadBiz.Chat);
    private com.xunmeng.pinduoduo.chat.daren.setting.model.a f;

    private void g(String str) {
        this.f.b(str, new com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<DarenProfileResponse>() { // from class: com.xunmeng.pinduoduo.chat.daren.c.a.1
            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            /* renamed from: b */
            public void e(DarenProfileResponse darenProfileResponse) {
                if (darenProfileResponse != null && darenProfileResponse.result != null) {
                    RouterService.getInstance().go(a.this.f10723a.fragment.getActivity(), darenProfileResponse.result.link_url, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            public void d(String str2, Object obj) {
                PLog.logI("MsgCardPresenter", "onError str " + str2 + "  obj " + obj, "0");
            }
        });
    }

    public boolean b(Event event) {
        if (l.R("msg_flow_card_avatar_click", event.name)) {
            c(event);
            return true;
        }
        return false;
    }

    public void c(Event event) {
        final Message message = (Message) event.object;
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgCardPresenter#onCardAvatarClick", new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.chat.daren.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f10725a;
            private final Message b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10725a.d(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10725a = this;
                this.b = message;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Message message) {
        if (l.R(c.e(this.f10723a.identifier).getSelfUserId(this.f10723a.identifier), message.getFrom())) {
            g(message.getFrom());
            return;
        }
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f10723a.identifier).l(message.getFrom());
        if (l != null && l.getExt().containsKey("daren_info_link_url")) {
            RouterService.getInstance().go(this.f10723a.fragment.getActivity(), (String) l.h(l.getExt(), "daren_info_link_url"), null);
            return;
        }
        g(message.getFrom());
    }

    public a(MsgPageProps msgPageProps) {
        this.f10723a = msgPageProps;
        this.f = new com.xunmeng.pinduoduo.chat.daren.setting.model.a(msgPageProps.identifier);
    }
}
