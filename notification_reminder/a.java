package com.xunmeng.pinduoduo.notification_reminder;

import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.floatwindow.b.b {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(String str) {
        c.a().b(NewBaseApplication.c(), str);
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.b
    public void a(final String str) {
        ThreadPool.getInstance().computeTask(ThreadBiz.HX, "notification_reminder", new Runnable(str) { // from class: com.xunmeng.pinduoduo.notification_reminder.b

            /* renamed from: a  reason: collision with root package name */
            private final String f18354a;

            @Override // java.lang.Runnable
            public void run() {
                a.c(this.f18354a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18354a = str;
            }
        });
    }
}
