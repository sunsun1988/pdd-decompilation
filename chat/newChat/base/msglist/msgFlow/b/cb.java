package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b;

import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.bean.UpdateChatInfoResponse;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class cb {
    private MsgPageProps c;
    private MsgFlowComponent d;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.multifloors.a e;

    public void a(Event event) {
        UpdateChatInfoResponse updateChatInfoResponse;
        if (event.object != 0) {
            updateChatInfoResponse = (UpdateChatInfoResponse) event.object;
        } else {
            updateChatInfoResponse = null;
        }
        if (this.e == null) {
            this.e = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.multifloors.a(this.c);
        }
        this.e.a(updateChatInfoResponse);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("chatInfoPre#update", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.cc

            /* renamed from: a  reason: collision with root package name */
            private final cb f12362a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12362a.b();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12362a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        this.d.notifyDataSetChange();
    }

    public cb(MsgFlowComponent msgFlowComponent, MsgPageProps msgPageProps) {
        this.c = msgPageProps;
        this.d = msgFlowComponent;
    }
}
