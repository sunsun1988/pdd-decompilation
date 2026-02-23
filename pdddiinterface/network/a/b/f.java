package com.xunmeng.pinduoduo.pdddiinterface.network.a.b;

import com.xunmeng.core.log.Logger;
import java.io.File;
import java.io.IOException;
import okhttp3.aa;
import okhttp3.ag;
import okio.m;
import okio.u;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f extends ag {
    private aa d;
    private File e;
    private byte[] f;
    private long g;
    private long h;
    private boolean i = true;

    @Override // okhttp3.ag
    public long b() {
        if (this.i) {
            return this.e.length();
        }
        return this.g;
    }

    @Override // okhttp3.ag
    public void c(okio.d dVar) throws IOException {
        if (this.i) {
            u uVar = null;
            try {
                try {
                    uVar = m.g(this.e);
                    long j = this.h;
                    long j2 = 0;
                    loop0: while (true) {
                        long j3 = 0;
                        while (true) {
                            long g = uVar.g(dVar.e(), j);
                            if (g == -1) {
                                break loop0;
                            }
                            dVar.ar();
                            j2 += g;
                            j3 += g;
                            Logger.logD(com.pushsdk.a.d, "\u0005\u00074jO\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(this.h), Long.valueOf(j3), Long.valueOf(j2));
                            j = this.h;
                            if (j3 >= j) {
                                break;
                            }
                            j -= j3;
                        }
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00074jY", "0");
                        Thread.sleep(100L);
                    }
                } catch (InterruptedException e) {
                    Logger.logI("GlobalFactory.SpeedLimit", e.toString(), "0");
                }
                return;
            } finally {
                okhttp3.internal.c.l(uVar);
            }
        }
        int i = ((int) ((this.g - 1) / this.h)) + 1;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            try {
                int min = (int) Math.min(this.g - i2, this.h);
                dVar.e().aA(this.f, i2, min);
                dVar.ar();
                i2 += min;
                Logger.logD(com.pushsdk.a.d, "\u0005\u00074km\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(min), Integer.valueOf(i2));
                Thread.sleep(100L);
            } catch (InterruptedException e2) {
                Logger.logI("GlobalFactory.SpeedLimit", e2.toString(), "0");
                return;
            }
        }
    }

    public f(aa aaVar, File file, long j) {
        this.d = aaVar;
        this.e = file;
        this.h = (1024 * j) / 10;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074jl\u0005\u0007%d", "0", Long.valueOf(j));
    }

    public f(aa aaVar, byte[] bArr, long j) {
        this.d = aaVar;
        this.f = bArr;
        this.g = bArr.length;
        this.h = (1024 * j) / 10;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074jN\u0005\u0007%d", "0", Long.valueOf(j));
    }

    @Override // okhttp3.ag
    public aa a() {
        return this.d;
    }
}
