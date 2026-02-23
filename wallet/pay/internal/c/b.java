package com.xunmeng.pinduoduo.wallet.pay.internal.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.wallet.common.util.g;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private static b f;
    private boolean g;

    public void b(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kf\u0005\u0007%s", "0", Boolean.valueOf(z));
        this.g = z;
    }

    public boolean c() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ko\u0005\u0007%s", "0", Boolean.valueOf(this.g));
        return this.g;
    }

    public void d() {
        this.g = false;
        g.a().putLong("wallet_pay_last_pay_detain_time", TimeStamp.getRealLocalTimeV2());
    }

    public static b a() {
        if (f == null) {
            f = new b();
        }
        return f;
    }

    public long e() {
        return g.a().e("wallet_pay_last_pay_detain_time");
    }
}
