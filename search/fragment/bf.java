package com.xunmeng.pinduoduo.search.fragment;

import android.content.Context;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bf extends MainIdleTask {

    /* renamed from: a  reason: collision with root package name */
    private Context f20233a;

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Context context = this.f20233a;
        if (context != null) {
            com.xunmeng.pinduoduo.search.s.ab.a(context);
            return false;
        }
        return false;
    }

    public bf(Context context, ThreadBiz threadBiz, String str) {
        super(threadBiz, str);
        this.f20233a = context;
    }
}
