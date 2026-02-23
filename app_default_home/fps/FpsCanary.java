package com.xunmeng.pinduoduo.app_default_home.fps;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import com.aimi.android.common.util.RandomUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FpsCanary implements android.arch.lifecycle.f {
    private volatile boolean mMonitorStarted = false;
    private final Runnable stopRunnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.fps.a

        /* renamed from: a  reason: collision with root package name */
        private final FpsCanary f7220a;

        @Override // java.lang.Runnable
        public void run() {
            this.f7220a.stop();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7220a = this;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static FpsCanary f7219a = new FpsCanary();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    void onActivityStop(LifecycleOwner lifecycleOwner) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723j", "0");
        lifecycleOwner.getLifecycle().b(this);
        stop();
    }

    public void start(String str, long j, boolean z, Lifecycle lifecycle) {
        if (this.mMonitorStarted) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722i", "0");
        } else if (z && RandomUtils.getInstance().inSample(0.02f)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722M", "0");
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722N", "0");
            this.mMonitorStarted = true;
            lifecycle.a(this);
            b.a().b(str);
            HandlerBuilder.getMainHandler(ThreadBiz.Home).postDelayed("FpsCanary#stop", this.stopRunnable, Math.min(j, (long) VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT));
        }
    }

    public void stop() {
        if (!this.mMonitorStarted) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722S", "0");
        this.mMonitorStarted = false;
        HandlerBuilder.getMainHandler(ThreadBiz.Home).removeCallbacks(this.stopRunnable);
        b.a().c();
    }

    public static FpsCanary getInstance() {
        return a.f7219a;
    }
}
