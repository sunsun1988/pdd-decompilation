package com.xunmeng.pinduoduo.home.base.coupon.price;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.push.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private boolean d;
    private int e;

    public void a() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073GF", "0");
        i.v(10082, this.e);
    }

    public a(b bVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ge", "0");
        this.e = i.u(10082, bVar, true);
    }

    public void c(boolean z) {
        this.d = z;
    }

    public boolean b() {
        return this.d;
    }
}
