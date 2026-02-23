package com.xunmeng.pinduoduo.goods.titan.price;

import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.push.b;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private int c;
    private b d;

    public void a(b bVar) {
        if (this.d != null) {
            b();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fo", "0");
        this.c = i.u(10082, bVar, true);
        this.d = bVar;
    }

    public void b() {
        if (this.d != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073FT", "0");
            i.v(10082, this.c);
            this.d = null;
        }
    }
}
