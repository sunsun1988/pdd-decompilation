package com.xunmeng.pinduoduo.adapter_sdk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.threadpool.BotPddCallback;
import com.xunmeng.pinduoduo.threadpool.PddExecutor;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.l;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotThreadPool {
    private static final String TAG = "BotThreadPool";

    public static BotPddHandler getMainHandler(String str) {
        Logger.logI(TAG, "getMainHandler=" + str, "0");
        return new BotPddHandler(ThreadPool.getInstance().getMainHandler(ThreadBiz.PA));
    }

    public static BotPddHandler getWorkerHandler(String str) {
        Logger.logI(TAG, "getWorkerHandler=" + str, "0");
        return new BotPddHandler(ThreadPool.getInstance().getWorkerHandler(ThreadBiz.PA));
    }

    public static BotPddHandler newMainHandler(String str) {
        Logger.logI(TAG, "newMainHandler=" + str, "0");
        return new BotPddHandler(ThreadPool.getInstance().newMainHandler(ThreadBiz.PA));
    }

    @Deprecated
    public static void addIoTask(Runnable runnable) {
        ThreadPool.getInstance().ioTask(ThreadBiz.PA, "BotThreadPool#addIoTask", runnable);
    }

    @Deprecated
    public static void addTask(Runnable runnable) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PA, "BotThreadPool#addTask", runnable);
    }

    public static void computeTask(String str, Runnable runnable) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PA, str, runnable);
    }

    public static void destroyPowerStatsHandlerThread() {
        ThreadPool.getInstance().destroySubBizHandlerThread(SubThreadBiz.PowerStats);
    }

    public static String getRuntimeMemInfo() {
        return l.b();
    }

    public static PddExecutor getSubBizExecutor(SubThreadBiz subThreadBiz) {
        return ThreadPool.getInstance().getSubBizExecutor(subThreadBiz);
    }

    public static Handler getUiHandler() {
        return ThreadPool.getInstance().getMainHandler2(ThreadBiz.PA);
    }

    public static Handler getWorkerHandler() {
        return ThreadPool.getInstance().getWorkerHandler2(ThreadBiz.PA);
    }

    public static void ioTask(String str, Runnable runnable) {
        ThreadPool.getInstance().ioTask(ThreadBiz.PA, str, runnable);
    }

    public static void ioTaskDelay(String str, Runnable runnable, long j) {
        ThreadPool.getInstance().ioTaskDelay(ThreadBiz.PA, str, runnable, j);
    }

    public static boolean isMainThread() {
        return ThreadPool.isMainThread();
    }

    public static BotPddHandler newHandler(String str, Looper looper, final BotPddCallback botPddCallback) {
        return new BotPddHandler(ThreadPool.getInstance().newHandler(ThreadBiz.PA, looper, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.adapter_sdk.BotThreadPool.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                BotPddCallback botPddCallback2 = BotPddCallback.this;
                if (botPddCallback2 != null) {
                    botPddCallback2.handleMessage(message);
                }
            }
        }));
    }

    public static Handler newHandler2(String str, Looper looper, BotPddCallback botPddCallback) {
        return ThreadPool.getInstance().newHandler2(ThreadBiz.PA, looper, str);
    }

    public static BotPddHandler newMainHandler(String str, final BotPddCallback botPddCallback) {
        return new BotPddHandler(ThreadPool.getInstance().newMainHandler(ThreadBiz.PA, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.adapter_sdk.BotThreadPool.3
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                BotPddCallback botPddCallback2 = BotPddCallback.this;
                if (botPddCallback2 != null) {
                    botPddCallback2.handleMessage(message);
                }
            }
        }));
    }

    public static Handler newMainHandler2(String str) {
        return ThreadPool.getInstance().newMainHandler2(ThreadBiz.PA, str);
    }

    public static BotPddHandler newWorkerHandler(String str, final BotPddCallback botPddCallback) {
        return new BotPddHandler(ThreadPool.getInstance().newWorkerHandler(ThreadBiz.PA, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.adapter_sdk.BotThreadPool.2
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                BotPddCallback botPddCallback2 = BotPddCallback.this;
                if (botPddCallback2 != null) {
                    botPddCallback2.handleMessage(message);
                }
            }
        }));
    }

    public static Handler newWorkerHandler2(String str) {
        return ThreadPool.getInstance().newWorkerHandler2(ThreadBiz.PA, str);
    }

    public static HandlerThread obtainPowerStatsHandlerThread() {
        return ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.PowerStats);
    }

    public static void periodTask(String str, Runnable runnable, long j, long j2) {
        ThreadPool.getInstance().periodTask(ThreadBiz.PA, str, runnable, j, j2);
    }

    @Deprecated
    public static void post(Runnable runnable) {
        ThreadPool.getInstance().ioTask(ThreadBiz.PA, "BotThreadPool#post", runnable);
    }

    @Deprecated
    public static void postDelayed(Runnable runnable, long j) {
        ThreadPool.getInstance().delayTask(ThreadBiz.PA, "BotThreadPool#postDelayed", runnable, j);
    }

    public static void postTaskWithView(View view, String str, Runnable runnable) {
        ThreadPool threadPool = ThreadPool.getInstance();
        ThreadBiz threadBiz = ThreadBiz.PA;
        threadPool.postTaskWithView(view, threadBiz, "BotThreadPool#postTaskWithView#" + str, runnable);
    }

    public static void removeUiTask(Runnable runnable) {
        ThreadPool.getInstance().removeUiTask(runnable);
    }

    public static void scheduleTask(String str, Runnable runnable, long j, TimeUnit timeUnit) {
        ThreadPool.getInstance().scheduleTask(ThreadBiz.PA, str, runnable, j, timeUnit);
    }

    public static void uiTask(String str, Runnable runnable) {
        ThreadPool threadPool = ThreadPool.getInstance();
        ThreadBiz threadBiz = ThreadBiz.PA;
        threadPool.uiTask(threadBiz, "BotThreadPool#uiTask" + str, runnable);
    }

    public static void uiTaskDelay(String str, Runnable runnable, long j) {
        ThreadPool threadPool = ThreadPool.getInstance();
        ThreadBiz threadBiz = ThreadBiz.PA;
        threadPool.uiTaskDelay(threadBiz, "BotThreadPool#uiTaskDelay" + str, runnable, j);
    }

    @Deprecated
    public static void allowCoreThreadTimeOut(boolean z) {
    }

    @Deprecated
    public static void foregroundChangeInBaseActivity(boolean z) {
    }

    @Deprecated
    public static void removePendingTask(Runnable runnable) {
    }
}
