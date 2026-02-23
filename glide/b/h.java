package com.xunmeng.pinduoduo.glide.b;

import com.bumptech.glide.i.i;
import com.xunmeng.core.log.Logger;
import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.aa;
import okhttp3.ai;
import okio.m;
import okio.u;
import okio.v;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends ai {
    public final HttpUrl d;
    public final ai e;
    int f;
    long g = 0;
    long h = 0;
    private okio.e p;

    private u q(u uVar) {
        return new okio.h(uVar) { // from class: com.xunmeng.pinduoduo.glide.b.h.1
            @Override // okio.h, okio.u
            public v k() {
                if (h.this.g < h.this.h) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073xf\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", h.this.d.toString(), Long.valueOf(h.this.g), Long.valueOf(h.this.h), i.a());
                }
                return super.k();
            }

            @Override // okio.h, okio.u
            public long g(okio.c cVar, long j) throws IOException {
                long g = super.g(cVar, j);
                h hVar = h.this;
                hVar.h = hVar.e.b();
                if (g == -1) {
                    h hVar2 = h.this;
                    hVar2.g = hVar2.h;
                } else {
                    h.this.g += g;
                }
                return g;
            }
        };
    }

    @Override // okhttp3.ai
    public aa a() {
        return this.e.a();
    }

    @Override // okhttp3.ai
    public long b() {
        return this.e.b();
    }

    @Override // okhttp3.ai
    public okio.e c() {
        if (this.p == null) {
            this.p = m.b(q(this.e.c()));
        }
        return this.p;
    }

    @Override // okhttp3.ai, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.g;
        if (j < this.h) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073xg\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(this.h), this.d.toString());
        }
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(HttpUrl httpUrl, ai aiVar, int i) {
        this.d = httpUrl;
        this.e = aiVar;
        this.f = i;
    }
}
