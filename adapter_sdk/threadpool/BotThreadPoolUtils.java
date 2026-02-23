package com.xunmeng.pinduoduo.adapter_sdk.threadpool;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.xunmeng.pinduoduo.adapter_sdk.BotPddHandler;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotThreadPoolUtils {
    private static final String TAG = "BotThreadPoolUtils";

    public static BotPddHandler getMainHandler(ThreadBiz threadBiz) {
        return new BotPddHandler(ThreadPool.getInstance().getMainHandler(threadBiz));
    }

    public static BotPddHandler newMainHandler(ThreadBiz threadBiz) {
        return new BotPddHandler(ThreadPool.getInstance().newMainHandler(threadBiz));
    }

    @Deprecated
    public static void addIoTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        ThreadPool.getInstance().ioTask(threadBiz, str, runnable);
    }

    @Deprecated
    public static void addTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        ThreadPool.getInstance().computeTask(threadBiz, str, runnable);
    }

    public static void computeTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        ThreadPool.getInstance().computeTask(threadBiz, str, runnable);
    }

    public static void destroyHandlerThread(SubThreadBiz subThreadBiz) {
        ThreadPool.getInstance().destroySubBizHandlerThread(subThreadBiz);
    }

    public static BotPddHandler getWorkerHandler(ThreadBiz threadBiz) {
        return new BotPddHandler(ThreadPool.getInstance().getWorkerHandler(threadBiz));
    }

    public static void ioTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        ThreadPool.getInstance().ioTask(threadBiz, str, runnable);
    }

    public static void ioTaskDelay(ThreadBiz threadBiz, String str, Runnable runnable, long j) {
        ThreadPool.getInstance().ioTaskDelay(threadBiz, str, runnable, j);
    }

    public static BotPddHandler newHandler(ThreadBiz threadBiz, Looper looper, final BotPddCallback botPddCallback) {
        return new BotPddHandler(ThreadPool.getInstance().newHandler(threadBiz, looper, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.adapter_sdk.threadpool.BotThreadPoolUtils.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                BotPddCallback botPddCallback2 = BotPddCallback.this;
                if (botPddCallback2 != null) {
                    botPddCallback2.handleMessage(message);
                }
            }
        }));
    }

    public static Handler newHandler2(ThreadBiz threadBiz, String str, Looper looper, BotPddCallback botPddCallback) {
        return ThreadPool.getInstance().newHandler2(threadBiz, looper, str);
    }

    public static BotPddHandler newMainHandler(ThreadBiz threadBiz, final BotPddCallback botPddCallback) {
        return new BotPddHandler(ThreadPool.getInstance().newMainHandler(threadBiz, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.adapter_sdk.threadpool.BotThreadPoolUtils.3
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                BotPddCallback botPddCallback2 = BotPddCallback.this;
                if (botPddCallback2 != null) {
                    botPddCallback2.handleMessage(message);
                }
            }
        }));
    }

    public static Handler newMainHandler2(ThreadBiz threadBiz, String str) {
        return ThreadPool.getInstance().newMainHandler2(threadBiz, str);
    }

    public static BotPddHandler newWorkerHandler(ThreadBiz threadBiz, final BotPddCallback botPddCallback) {
        return new BotPddHandler(ThreadPool.getInstance().newWorkerHandler(threadBiz, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.adapter_sdk.threadpool.BotThreadPoolUtils.2
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                BotPddCallback botPddCallback2 = BotPddCallback.this;
                if (botPddCallback2 != null) {
                    botPddCallback2.handleMessage(message);
                }
            }
        }));
    }

    public static Handler newWorkerHandler2(ThreadBiz threadBiz, String str) {
        return ThreadPool.getInstance().newWorkerHandler2(threadBiz, str);
    }

    public static HandlerThread obtainHandlerThread(SubThreadBiz subThreadBiz) {
        return ThreadPool.getInstance().obtainSubBizHandlerThread(subThreadBiz);
    }

    public static void scheduleTask(ThreadBiz threadBiz, String str, Runnable runnable, long j, TimeUnit timeUnit) {
        ThreadPool.getInstance().scheduleTask(threadBiz, str, runnable, j, timeUnit);
    }
}
