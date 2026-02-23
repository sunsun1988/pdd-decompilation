package com.xunmeng.pinduoduo.almighty.e;

import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends cc.suitalk.ipcinvoker.event.a<Bundle> {
    private static final a f = new a();
    private static final Bundle g = new Bundle();

    public static void d() {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00071Sk", "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#OnABChanged", b.f6330a);
    }
}
