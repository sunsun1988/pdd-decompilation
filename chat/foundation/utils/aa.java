package com.xunmeng.pinduoduo.chat.foundation.utils;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aa {

    /* renamed from: a  reason: collision with root package name */
    public static aa f11352a = new aa();
    private List<ScheduledFuture> d = new CopyOnWriteArrayList();

    public void c(ScheduledFuture scheduledFuture) {
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.d.remove(scheduledFuture);
        }
    }

    private aa() {
    }

    public ScheduledFuture<?> b(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduleWithFixedDelay = ThreadPool.getInstance().scheduleWithFixedDelay(ThreadBiz.Chat, "MallChatTimer#scheduleAtFixedRate", runnable, j, j2, timeUnit);
        this.d.add(scheduleWithFixedDelay);
        return scheduleWithFixedDelay;
    }
}
