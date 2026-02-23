package com.xunmeng.pinduoduo.arch.config.logic;

import android.os.SystemClock;
import android.text.TextUtils;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.exception.FrozenUpgradeException;
import com.xunmeng.pinduoduo.arch.config.exception.RetryStrategy;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8259a;
    private static final int[] i = {1, 5, 15, 30, 60, 120, 240, 480, 960};
    private String g;
    private Set<String> f = new CopyOnWriteArraySet();
    private AtomicInteger h = new AtomicInteger(0);
    private int j = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean b(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, this, f8259a, false, 4199);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.f.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f8259a, false, 4204).f1422a) {
            return;
        }
        if (TextUtils.equals(str, this.g)) {
            int[] iArr = i;
            int i2 = iArr[Math.min(this.h.get(), iArr.length - 1)];
            int i3 = i2 * 1000;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072oT\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i3));
            SystemClock.sleep(i3);
            this.j = i2;
            if (i2 != 5 && i2 != iArr[iArr.length - 1]) {
                com.xunmeng.pinduoduo.arch.config.b.c.c(false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000730Q\u0005\u0007%s", "0", Integer.valueOf(i2));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072pt", "0");
            }
            com.xunmeng.pinduoduo.arch.config.b.c.c(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072WP", "0");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pt", "0");
        } else {
            com.xunmeng.pinduoduo.arch.config.b.c.c(false);
            this.g = null;
            if (this.h.get() != 0) {
                this.h.set(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void e(String str, FrozenUpgradeException frozenUpgradeException) {
        if (com.android.efix.d.c(new Object[]{str, frozenUpgradeException}, this, f8259a, false, 4209).f1422a) {
            return;
        }
        if (frozenUpgradeException.strategy.f8159a == RetryStrategy.StrategyCode.NO_MORE) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pu\u0005\u0007%s", "0", str);
            this.f.add(str);
        } else if (frozenUpgradeException.strategy.f8159a == RetryStrategy.StrategyCode.SLEEP) {
            if (!TextUtils.equals(this.g, str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072pz\u0005\u0007%s", "0", str);
                this.h.set(0);
                this.g = str;
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072q0\u0005\u0007%s", "0", str);
                this.h.incrementAndGet();
            }
        }
    }

    public int d() {
        return this.j;
    }
}
