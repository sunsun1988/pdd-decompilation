package com.xunmeng.pinduoduo.chat.service.init;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f12832a = new h();

    private h() {
    }

    @Override // java.lang.Runnable
    public void run() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatServiceImpl#computeMallUnreadCount1", i.f12833a);
    }
}
