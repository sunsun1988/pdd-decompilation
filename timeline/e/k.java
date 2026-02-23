package com.xunmeng.pinduoduo.timeline.e;

import android.content.Context;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    public void a() {
        if (com.xunmeng.pinduoduo.social.common.n.a.d().m()) {
            ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.PXQ, "IdlePreloadTask#preload") { // from class: com.xunmeng.pinduoduo.timeline.e.k.1
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    Context context = NewBaseApplication.getContext();
                    android.support.v4.app.a.getDrawable(context, R.drawable.pdd_res_0x7f0704a5);
                    android.support.v4.app.a.getDrawable(context, R.drawable.pdd_res_0x7f0704d2);
                    return false;
                }
            });
        }
    }
}
