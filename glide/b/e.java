package com.xunmeng.pinduoduo.glide.b;

import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.j;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements z {
    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        j c;
        af a2 = aVar.a();
        try {
            HttpUrl j = a2.j();
            if (j != null && (c = aVar.c()) != null) {
                com.xunmeng.basiccomponent.cdn.i.b.f2342a.put(j.toString(), c.toString());
            }
        } catch (Exception unused) {
        }
        try {
            ah b = aVar.b(a2);
            if (!b.q()) {
                return b;
            }
            return b.y().v(new h(a2.j(), b.x(), b.p())).C();
        } catch (Exception e) {
            throw e;
        }
    }
}
