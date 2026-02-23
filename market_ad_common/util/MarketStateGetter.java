package com.xunmeng.pinduoduo.market_ad_common.util;

import android.app.KeyguardManager;
import android.app.PddActivityThread;
import android.content.Context;
import android.os.PowerManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.i;
import com.xunmeng.router.ModuleService;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MarketStateGetter implements com.xunmeng.pinduoduo.market_common_interface.e, ModuleService {
    private String TAG = "MarketStateGetter";
    private KeyguardManager keyguardManager;
    private PowerManager pm;

    public boolean isScreenOn(Context context) {
        try {
            if (this.pm == null) {
                this.pm = (PowerManager) context.getSystemService("power");
            }
            PowerManager powerManager = this.pm;
            if (powerManager != null) {
                return powerManager.isScreenOn();
            }
            return false;
        } catch (Throwable th) {
            Logger.e(this.TAG, th);
            return false;
        }
    }

    private int getStatus() {
        FutureTask futureTask = new FutureTask(new Callable<Integer>() { // from class: com.xunmeng.pinduoduo.market_ad_common.util.MarketStateGetter.1
            @Override // java.util.concurrent.Callable
            /* renamed from: b */
            public Integer call() throws Exception {
                return Integer.valueOf(MarketStateGetter.this.getMarketStatus());
            }
        });
        e.a(futureTask, "MarketSateGetter#getStatus");
        try {
            return p.b((Integer) futureTask.get(10L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            futureTask.cancel(true);
            return 0;
        }
    }

    public boolean isScreenLocked(Context context) {
        if (this.keyguardManager == null) {
            this.keyguardManager = (KeyguardManager) l.P(context, "keyguard");
        }
        KeyguardManager keyguardManager = this.keyguardManager;
        if (keyguardManager != null) {
            try {
                return keyguardManager.inKeyguardRestrictedInputMode();
            } catch (Throwable th) {
                Logger.e("MarketStateGetter", th);
                return false;
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.market_common_interface.e
    public int getCurrentStatus() {
        if (!i.a()) {
            return 0;
        }
        return getStatus();
    }

    public int getMarketStatus() {
        int i;
        int i2;
        if (isScreenOn(PddActivityThread.getApplication())) {
            i = 0;
        } else {
            i = 10;
        }
        if (isScreenLocked(PddActivityThread.getApplication())) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        return i + i2;
    }
}
