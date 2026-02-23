package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.mediaengine.base.JniLibLoader;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f10623a = false;
    private Runnable k = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.e

        /* renamed from: a  reason: collision with root package name */
        private final d f10625a;

        @Override // java.lang.Runnable
        public void run() {
            this.f10625a.f();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f10625a = this;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f10624a = new d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
        this.f10623a = JniLibLoader.loadLib("PDD.CheckSoDownLoadHelper");
        PLog.logI("chat_voice_android_CheckSoDownLoadHelper", "loadSo=" + this.f10623a, "0");
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(cVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.i

            /* renamed from: a  reason: collision with root package name */
            private final d f10629a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10629a.h((com.xunmeng.pinduoduo.chat.api.foundation.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10629a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
        cVar.accept(Boolean.valueOf(this.f10623a));
    }

    /* renamed from: c */
    public void f() {
        if (!com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.c()) {
            this.f10623a = false;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Xi", "0");
            return;
        }
        this.f10623a = JniLibLoader.loadLib("PDD.CheckSoDownLoadHelper");
        PLog.logI("chat_voice_android_CheckSoDownLoadHelper", "hasSo=" + this.f10623a, "0");
    }

    public void d(final com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        if (!com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.c()) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(cVar, f.f10626a);
        } else if (this.f10623a) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(cVar, g.f10627a);
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "CheckSoDownLoadHelper#checkSoLoad", new Runnable(this, cVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.h

                /* renamed from: a  reason: collision with root package name */
                private final d f10628a;
                private final com.xunmeng.pinduoduo.chat.api.foundation.c b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10628a.g(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10628a = this;
                    this.b = cVar;
                }
            });
        }
    }

    public void e() {
        if (com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.j()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "CheckSoDownLoadHelper#startCheck", this.k);
    }

    public static d b() {
        return a.f10624a;
    }
}
