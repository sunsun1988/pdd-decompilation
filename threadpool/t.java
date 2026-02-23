package com.xunmeng.pinduoduo.threadpool;

import android.os.Handler;
import android.os.Looper;
import com.xunmeng.pinduoduo.threadpool.PddHandler;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface t {
    PddHandler e(ThreadBiz threadBiz, Looper looper, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride);

    PddHandler f(ThreadBiz threadBiz, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride);

    Handler g(ThreadBiz threadBiz, Looper looper, String str, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride);

    Handler h(ThreadBiz threadBiz, String str, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride);

    PddHandler i(ThreadBiz threadBiz);

    PddHandler j(ThreadBiz threadBiz);
}
