package com.xunmeng.pinduoduo.basiccomponent.pquic.task;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basiccomponent.pquic.PQUIC;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import okio.m;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static volatile d i;
    private final ConcurrentHashMap<Long, c> h = new ConcurrentHashMap<>();

    public static d a() {
        if (i == null) {
            synchronized (d.class) {
                if (i == null) {
                    i = new d();
                }
            }
        }
        return i;
    }

    public void b(long j, c cVar) {
        l.J(this.h, Long.valueOf(j), cVar);
    }

    public c c(long j) {
        return (c) l.g(this.h, Long.valueOf(j));
    }

    public void d(long j) {
        this.h.remove(Long.valueOf(j));
    }

    public void e(final long j, final HttpResponse httpResponse, final boolean z, final HashMap<String, String> hashMap, final long j2) {
        if (httpResponse != null && hashMap != null) {
            if (!this.h.containsKey(Long.valueOf(j))) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072NQ\u0005\u0007%d", "0", Long.valueOf(j));
                return;
            }
            final c c = c(j);
            if (c == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Oj\u0005\u0007%d", "0", Long.valueOf(j));
                return;
            }
            b bVar = new b();
            c.d = bVar;
            try {
                byte[] bArr = httpResponse.body;
                bVar.j(bArr, bArr.length, z);
            } catch (IOException e) {
                bVar.i(new PquicIOException(1L, e.getMessage()));
            }
            final long currentTimeMillis = System.currentTimeMillis();
            com.xunmeng.pinduoduo.basiccomponent.pquic.base.l.a().post("PQUIC#OnResponse", new Runnable() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.task.d.1
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar = c.e;
                    com.xunmeng.pinduoduo.basiccomponent.pquic.report.c.ai(hashMap, cVar);
                    cVar.d = false;
                    if (cVar.ah == 0) {
                        cVar.ah = j2;
                    }
                    if (c.d == null) {
                        return;
                    }
                    if (c.c) {
                        c.d.b = Thread.currentThread().getId();
                        if (z) {
                            cVar.S = System.currentTimeMillis() - currentTimeMillis;
                            cVar.f8839a = true;
                        } else {
                            cVar.f8839a = false;
                        }
                    } else {
                        cVar.S = System.currentTimeMillis() - currentTimeMillis;
                        cVar.f8839a = true;
                    }
                    c.b.i(j, new a(httpResponse.statusCode, httpResponse.headers, m.b(c.d)), cVar);
                }
            });
            if (z) {
                d(j);
                return;
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072NM\u0005\u0007%d", "0", Long.valueOf(j));
    }

    public void f(final long j, byte[] bArr, boolean z, final HashMap<String, String> hashMap) {
        byte[] bArr2;
        if (!this.h.containsKey(Long.valueOf(j))) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Oo\u0005\u0007%d", "0", Long.valueOf(j));
            return;
        }
        if (bArr == null) {
            bArr2 = new byte[0];
        } else {
            bArr2 = bArr;
        }
        final c c = c(j);
        if (c != null && c.d != null) {
            try {
                c.d.j(bArr2, bArr2.length, z);
            } catch (IOException e) {
                b bVar = c.d;
                bVar.i(new PquicIOException(2L, com.pushsdk.a.d + e.getMessage()));
            }
            if (z) {
                final long currentTimeMillis = System.currentTimeMillis();
                com.xunmeng.pinduoduo.basiccomponent.pquic.base.l.a().post("PQUIC#OnResponseData", new Runnable() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.task.d.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (hashMap != null) {
                            com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar = c.e;
                            com.xunmeng.pinduoduo.basiccomponent.pquic.report.c.ai(hashMap, cVar);
                            cVar.S = System.currentTimeMillis() - currentTimeMillis;
                            cVar.d = false;
                            cVar.f8839a = true;
                            ((PQUIC.b) c.b).g(j, cVar);
                        }
                    }
                });
            }
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072OY\u0005\u0007%d", "0", Long.valueOf(j));
        }
        if (z) {
            d(j);
        }
    }

    public void g(final long j, final long j2, final boolean z, HashMap<String, String> hashMap, long j3) {
        if (!this.h.containsKey(Long.valueOf(j))) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072OZ\u0005\u0007%d", "0", Long.valueOf(j));
        } else if (hashMap == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072P0\u0005\u0007%d", "0", Long.valueOf(j));
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072P4\u0005\u0007%d", "0", Long.valueOf(j));
            final c c = c(j);
            if (c != null) {
                final com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar = c.e;
                com.xunmeng.pinduoduo.basiccomponent.pquic.report.c.ai(hashMap, cVar);
                if (cVar.ah == 0) {
                    cVar.ah = j3;
                }
                cVar.d = true;
                cVar.f8839a = true;
                final long currentTimeMillis = System.currentTimeMillis();
                if (c.c) {
                    if (c.d != null) {
                        c.d.i(new PquicIOException(j2, "OnFailure defaultMsg"));
                        com.xunmeng.pinduoduo.basiccomponent.pquic.base.l.a().post("PQUIC#OnFailure", new Runnable() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.task.d.3
                            @Override // java.lang.Runnable
                            public void run() {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                cVar.S = currentTimeMillis2 - currentTimeMillis;
                                ((PQUIC.b) c.b).g(j, cVar);
                            }
                        });
                    } else {
                        com.xunmeng.pinduoduo.basiccomponent.pquic.base.l.a().post("PQUIC#OnFailure", new Runnable() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.task.d.4
                            @Override // java.lang.Runnable
                            public void run() {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                cVar.S = currentTimeMillis2 - currentTimeMillis;
                                c.b.h(j, j2, z, cVar);
                            }
                        });
                    }
                } else {
                    if (c.d != null) {
                        try {
                            c.d.close();
                        } catch (Throwable th) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00072PC\u0005\u0007%s", "0", l.r(th));
                        }
                    }
                    com.xunmeng.pinduoduo.basiccomponent.pquic.base.l.a().post("PQUIC#OnFailure", new Runnable() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.task.d.5
                        @Override // java.lang.Runnable
                        public void run() {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            cVar.S = currentTimeMillis2 - currentTimeMillis;
                            c.b.h(j, j2, z, cVar);
                        }
                    });
                }
            }
            d(j);
        }
    }

    private d() {
    }
}
