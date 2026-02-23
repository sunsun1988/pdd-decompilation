package com.xunmeng.pinduoduo.oaid.interfaces;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface IThreadPool {
    void computeTask(String str, Runnable runnable);

    void ioTask(String str, Runnable runnable);
}
