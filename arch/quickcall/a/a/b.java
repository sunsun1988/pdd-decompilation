package com.xunmeng.pinduoduo.arch.quickcall.a.a;

import com.xunmeng.core.log.Logger;
import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.ai;
import okhttp3.v;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements z {

    /* renamed from: a  reason: collision with root package name */
    private static final ai f8351a = ai.n(null, new byte[0]);

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        HttpUrl httpUrl;
        af a2 = aVar.a();
        ah b = aVar.b(a2);
        ah.a y = b.y();
        Object obj = "null";
        if (b.x() == null) {
            Object[] objArr = new Object[1];
            if (a2 == null) {
                httpUrl = "null";
            } else {
                httpUrl = a2.j();
            }
            objArr[0] = httpUrl;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072rg\u0005\u0007%s", "0", objArr);
            y.v(f8351a);
        }
        if (b.v() == null) {
            Object[] objArr2 = new Object[1];
            if (a2 != null) {
                obj = a2.j();
            }
            objArr2[0] = obj;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072rh\u0005\u0007%s", "0", objArr2);
            y.u(new v.a().i());
        }
        return y.C();
    }
}
