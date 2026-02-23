package com.xunmeng.pinduoduo.number.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.cdn_test.j;
import com.xunmeng.pinduoduo.number.api.NumberStatus;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends b {
    private Map<Integer, com.xunmeng.pinduoduo.number.b.b.b> j = new HashMap();

    private String k(int i) {
        String g = new com.xunmeng.pinduoduo.number.b.a.c().a(i).b(this.g.g).c(this.g.s().get()).d(j.a(f)).e(com.xunmeng.pinduoduo.number.util.a.a()).f(com.xunmeng.pinduoduo.number.api.a.c()).k(com.xunmeng.pinduoduo.number.api.a.b()).l(com.xunmeng.pinduoduo.number.api.a.a()).g();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074ew\u0005\u0007%s", "0", g);
        return g;
    }

    private void l(final int i, String str, final com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.b.b.b> bVar) {
        final int i2 = this.g.e;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eH\u0005\u0007%d", "0", Integer.valueOf(i2));
        this.g.i = NumberStatus.DATA_PENDING;
        com.xunmeng.pinduoduo.number.util.b.a(80, i2, "data_request");
        final long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.number.util.b.b(i2, "data_request", 0, currentTimeMillis, i);
        QuickCall.n(str).p(com.xunmeng.pinduoduo.aj.c.b()).r(k(i)).E(false).L().w(new QuickCall.b<com.xunmeng.pinduoduo.number.b.b.b>() { // from class: com.xunmeng.pinduoduo.number.a.c.1
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                Logger.e("PhoneNumber.FinishState", "data fail", iOException);
                c.this.g.i = NumberStatus.DATA_FAILED;
                com.xunmeng.pinduoduo.number.util.b.a(110, i2, "data_request");
                com.xunmeng.pinduoduo.number.util.b.b(i2, "data_request", 3, currentTimeMillis, i);
                bVar.accept(null);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<com.xunmeng.pinduoduo.number.b.b.b> fVar) {
                com.xunmeng.pinduoduo.number.b.b.b h;
                if (fVar == null) {
                    h = null;
                } else {
                    h = fVar.h();
                }
                if (h == null) {
                    onFailure(new IOException("resp is null"));
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ev\u0005\u0007%b", "0", Boolean.valueOf(h.f()));
                c.this.g.i = NumberStatus.DATA_RETURNED;
                com.xunmeng.pinduoduo.number.util.b.a(90, i2, "data_request");
                if (h.f()) {
                    com.xunmeng.pinduoduo.number.util.b.a(100, i2, "data_request");
                    if (!TextUtils.isEmpty(h.b)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eI", "0");
                        c.this.g.i = NumberStatus.DATA_LOGIN_SUCCEED;
                        com.xunmeng.pinduoduo.number.util.b.a(140, i2, "data_request");
                        com.xunmeng.pinduoduo.number.util.b.b(i2, "data_request", 1, currentTimeMillis, i);
                    } else if (!TextUtils.isEmpty(h.d)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eJ", "0");
                        c.this.g.i = NumberStatus.DATA_BIND_SUCCEED;
                        com.xunmeng.pinduoduo.number.util.b.a(160, i2, "data_request");
                        com.xunmeng.pinduoduo.number.util.b.b(i2, "data_request", 5, currentTimeMillis, i);
                    } else if (!TextUtils.isEmpty(h.c)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074f0", "0");
                    }
                } else {
                    com.xunmeng.pinduoduo.number.util.b.b(i2, "data_request", 2, currentTimeMillis, i);
                }
                bVar.accept(h);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public com.xunmeng.pinduoduo.number.api.c b() {
        return this.g.h;
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public void c(com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.api.c> bVar) {
        this.g.t(bVar);
        this.g.u(b());
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public com.xunmeng.pinduoduo.number.b.b.b d(int i, String str) {
        return (com.xunmeng.pinduoduo.number.b.b.b) l.h(this.j, Integer.valueOf(i));
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public void e(final int i, String str, com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.b.b.b> bVar) {
        this.g.v(i, bVar);
        if (this.j.containsKey(Integer.valueOf(i))) {
            this.g.w(i, (com.xunmeng.pinduoduo.number.b.b.b) l.h(this.j, Integer.valueOf(i)));
        } else {
            l(i, str, new com.xunmeng.pinduoduo.number.api.b(this, i) { // from class: com.xunmeng.pinduoduo.number.a.d

                /* renamed from: a  reason: collision with root package name */
                private final c f18591a;
                private final int b;

                @Override // com.xunmeng.pinduoduo.number.api.b
                public void accept(Object obj) {
                    this.f18591a.i(this.b, (com.xunmeng.pinduoduo.number.b.b.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18591a = this;
                    this.b = i;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, com.xunmeng.pinduoduo.number.b.b.b bVar) {
        l.I(this.j, Integer.valueOf(i), bVar);
        this.g.w(i, (com.xunmeng.pinduoduo.number.b.b.b) l.h(this.j, Integer.valueOf(i)));
    }

    @Override // com.xunmeng.pinduoduo.number.a.a
    public void a(String str) {
    }
}
