package com.xunmeng.pinduoduo.net_interface.hera;

import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static PddHandler b;

    public static PddHandler a() {
        if (b == null) {
            synchronized (c.class) {
                if (b == null) {
                    b = HandlerBuilder.generate(ThreadBiz.Network, ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.QuickCall).getLooper()).build();
                }
            }
        }
        return b;
    }
}
