package com.xunmeng.pinduoduo.oaid.a;

import com.xunmeng.pinduoduo.oaid.interfaces.IThreadPool;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m implements IThreadPool {
    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IThreadPool
    public void computeTask(String str, Runnable runnable) {
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IThreadPool
    public void ioTask(String str, Runnable runnable) {
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, str, runnable);
    }
}
