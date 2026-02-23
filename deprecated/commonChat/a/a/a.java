package com.xunmeng.pinduoduo.deprecated.commonChat.a.a;

import android.content.Context;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static void c() {
        ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "ConversationCreateInitialize#sync", b.f14313a, 5000L);
    }

    public static void a(Context context) {
        c();
    }
}
