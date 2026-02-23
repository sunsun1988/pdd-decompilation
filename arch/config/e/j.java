package com.xunmeng.pinduoduo.arch.config.e;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import okhttp3.aa;
import okhttp3.ah;
import okhttp3.ai;
import okhttp3.z;
import okio.k;
import okio.m;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j implements z {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    static class a extends ai {
        private final ai d;
        private okio.e e;

        @Override // okhttp3.ai
        public synchronized okio.e c() {
            okio.e eVar;
            eVar = this.e;
            if (eVar == null) {
                eVar = m.b(new k(this.d.c()));
                this.e = eVar;
            }
            return eVar;
        }

        @Override // okhttp3.ai
        public aa a() {
            return this.d.a();
        }

        public a(ai aiVar) {
            this.d = aiVar;
        }

        @Override // okhttp3.ai
        public long b() {
            return -1L;
        }
    }

    public static byte[] a(byte[] bArr) throws IOException {
        GZIPInputStream gZIPInputStream;
        GZIPInputStream gZIPInputStream2 = null;
        if (bArr == null) {
            return null;
        }
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] d = com.xunmeng.pinduoduo.arch.config.e.a.d(gZIPInputStream);
            com.xunmeng.pinduoduo.arch.foundation.b.d.a(gZIPInputStream);
            return d;
        } catch (Throwable th2) {
            th = th2;
            gZIPInputStream2 = gZIPInputStream;
            com.xunmeng.pinduoduo.arch.foundation.b.d.a(gZIPInputStream2);
            throw th;
        }
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        ah b = aVar.b(aVar.a());
        if (b.q()) {
            return b.y().v(new a(b.x())).C();
        }
        return b;
    }
}
