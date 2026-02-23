package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d;

import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class r {
    private a f;

    /* renamed from: a  reason: collision with root package name */
    public boolean f10637a = false;
    private Runnable g = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.s

        /* renamed from: a  reason: collision with root package name */
        private final r f10638a;

        @Override // java.lang.Runnable
        public void run() {
            this.f10638a.e();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f10638a = this;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(long j);
    }

    public r(a aVar) {
        this.f = aVar;
    }

    public void b() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("RtcTimer#setDuration", this.g, 1000L);
        this.f10637a = true;
    }

    public void c() {
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i c = com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p.b().c();
        if (c.b <= 0) {
            return;
        }
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2() - c.b;
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(realLocalTimeV2);
        }
    }

    public void d() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.g);
        this.f10637a = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        c();
        b();
    }
}
