package com.xunmeng.pinduoduo.appstartup.appinit;

import android.content.Context;
import com.xunmeng.pinduoduo.appstartup.b.b;
import com.xunmeng.pinduoduo.e.d;
import com.xunmeng.pinduoduo.e.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class IdleMainProcessInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "IdleMainProcessInitTask#IdleMainProcessInitTask1", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.appinit.IdleMainProcessInitTask.1
            @Override // java.lang.Runnable
            public void run() {
                d.b();
                com.aimi.android.common.util.d.h();
                if (e.c("ab_remove_exit_6530", false)) {
                    com.aimi.android.common.util.d.b();
                }
            }
        });
        b.f8095a.b();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Startup).post("IdleMainProcessInitTask#IdleMainProcessInitTask2", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.appinit.IdleMainProcessInitTask.2
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.common.screenshot.a.d().e(context);
            }
        });
        HomeReadyMainProcessInitTask.a(context, true);
    }
}
