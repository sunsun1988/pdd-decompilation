package com.xunmeng.pinduoduo.chat.sync.a;

import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public long f12866a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.sync.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class RunnableC0555a implements Runnable {
        private final Runnable b;

        public RunnableC0555a(Runnable runnable) {
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.f12866a = Thread.currentThread().getId();
                this.b.run();
            } catch (Exception e) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "exception_name", e.getClass().getName());
                l.I(hashMap, "exception_message", Log.getStackTraceString(e));
                l.I(hashMap, "user_id", com.aimi.android.common.auth.b.g());
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("SyncTaskQueue", f.e(hashMap));
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f12868a = new a();
    }

    public void c(Runnable runnable) {
        if (runnable != null) {
            ThreadPool.getInstance().getSubBizSingleExecutor(SubThreadBiz.ChatSyncTask).submit(ThreadBiz.Chat, "SyncTaskQueue#addTask", new RunnableC0555a(runnable));
        }
    }

    private a() {
    }

    public static a b() {
        return b.f12868a;
    }
}
