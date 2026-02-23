package com.xunmeng.pinduoduo.glide.monitor;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    private static final AtomicBoolean d = new AtomicBoolean(false);
    private static final AtomicInteger e = new AtomicInteger(0);

    public static void a() {
        e.set(0);
        d.set(false);
    }

    public static void b(long j, String str) {
        int incrementAndGet;
        if (com.aimi.android.common.util.j.l(NewBaseApplication.b) && (incrementAndGet = e.incrementAndGet()) >= com.xunmeng.pinduoduo.glide.config.c.c().j()) {
            d.set(true);
            Logger.logW("Image.PNetStatusMonitor", "from:" + str + ", failedCount:" + incrementAndGet + ", loadId:" + j, "0");
        }
    }

    public static boolean c() {
        return d.get();
    }
}
