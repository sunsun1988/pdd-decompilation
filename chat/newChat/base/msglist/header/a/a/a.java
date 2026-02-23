package com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_badge.enitity.BadgeResult;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.app_badge.c {
    private com.xunmeng.pinduoduo.chat.api.foundation.c<Integer> d;
    private String e;
    private String f;

    @Override // com.xunmeng.pinduoduo.app_badge.c
    public void a(BadgeResult badgeResult) {
        final int i = badgeResult.count;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730J\u0005\u0007%d", "0", Integer.valueOf(i));
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "BadgeChangeListener#mUnreadCountChange1", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f12069a;
            private final int b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12069a.b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12069a = this;
                this.b = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(int i) {
        com.xunmeng.pinduoduo.chat.api.foundation.c<Integer> cVar = this.d;
        if (cVar != null) {
            cVar.accept(Integer.valueOf(i));
        }
    }

    public a(String str, String str2, com.xunmeng.pinduoduo.chat.api.foundation.c<Integer> cVar) {
        this.e = str;
        this.f = str2;
        this.d = cVar;
    }

    private int g() {
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.e).l(this.f);
        if (l == null) {
            return 0;
        }
        return l.getAllUnreadCount();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(int i) {
        final int g = i - g();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731b\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(g));
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "BadgeChangeListener#mUnreadCountChange2", new Runnable(this, g) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.c

            /* renamed from: a  reason: collision with root package name */
            private final a f12070a;
            private final int b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12070a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12070a = this;
                this.b = g;
            }
        });
    }
}
