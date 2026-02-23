package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.a;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class b implements a.InterfaceC0513a<Conversation>, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d {
    public static com.android.efix.a j;
    protected String k;
    protected com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> l = com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.e.c();

    @Override // com.xunmeng.pinduoduo.chat.base.b.a.InterfaceC0513a
    public void a(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, j, false, 21453).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.base.b.b.a(this, i);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void c() {
        if (com.android.efix.d.c(new Object[0], this, j, false, 21402).f1422a) {
            return;
        }
        List<Conversation> k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.k).k();
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.g(this.k, com.xunmeng.pinduoduo.aop_defensor.l.u(k));
        List k2 = m.b.i(k).o(d.f10076a).k();
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("DataSDKConversationModel", this.k + "loadAllConversationList DataSDK " + com.xunmeng.pinduoduo.aop_defensor.l.u(k2));
        this.l.b(k2);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void e(com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, j, false, 21413).f1422a) {
            return;
        }
        this.l.h(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void f(com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, j, false, 21431).f1422a) {
            return;
        }
        this.l.i(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public Collection<Conversation> g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 21377);
        if (c.f1422a) {
            return (Collection) c.b;
        }
        return this.l.f();
    }

    public void h() {
        if (com.android.efix.d.c(new Object[0], this, j, false, 21433).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.k).i(this);
        this.l.g();
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onAdd(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, j, false, 21435).f1422a) {
            return;
        }
        this.l.b(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onChange(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, j, false, 21452).f1422a) {
            return;
        }
        this.l.b(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onDelete(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, j, false, 21436).f1422a) {
            return;
        }
        this.l.c(list);
    }

    public b(final String str) {
        this.k = str;
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.G()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "DataSDKConversationModel#loginSync", new Runnable(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.c

                /* renamed from: a  reason: collision with root package name */
                private final String f10075a;

                @Override // java.lang.Runnable
                public void run() {
                    b.n(this.f10075a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10075a = str;
                }
            });
        } else {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            if (!com.xunmeng.pinduoduo.chat.sync.b.c.a("key_chat_sync", "conv_fragment_on_resume")) {
                com.xunmeng.pinduoduo.chat.datasdk.sync.b.e(str);
            }
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str).h(this);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("DataSDKConversationModel", "init DataSDKConversationViewModel " + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean m(Conversation conversation) {
        return !TextUtils.isEmpty(conversation.getUid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(String str) {
        com.xunmeng.pinduoduo.chat.newChat.init.g.a();
        if (!com.xunmeng.pinduoduo.chat.sync.b.c.a("key_chat_sync", "conv_fragment_on_resume")) {
            com.xunmeng.pinduoduo.chat.datasdk.sync.b.e(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public String b() {
        return this.k;
    }
}
