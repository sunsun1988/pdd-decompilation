package com.xunmeng.pinduoduo.pdddiinterface.network.a.b;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f18968a;
    private final com.xunmeng.pinduoduo.pdddiinterface.network.c b;
    private long c;
    private long d;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this.f18968a;
        if (outputStream != null) {
            outputStream.close();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this.f18968a;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        OutputStream outputStream = this.f18968a;
        if (outputStream != null) {
            outputStream.write(i);
        }
        long j = this.c;
        if (j < 0) {
            this.b.g(-1L, -1L);
            return;
        }
        long j2 = this.d + 1;
        this.d = j2;
        this.b.g(j2, j);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        OutputStream outputStream = this.f18968a;
        if (outputStream != null) {
            outputStream.write(bArr, i, i2);
        }
        long j = this.c;
        if (j < 0) {
            this.b.g(-1L, -1L);
            return;
        }
        if (i2 < bArr.length) {
            this.d += i2;
        } else {
            this.d += bArr.length;
        }
        this.b.g(this.d, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(OutputStream outputStream, com.xunmeng.pinduoduo.pdddiinterface.network.c cVar, long j) {
        this.f18968a = outputStream;
        this.b = cVar;
        this.c = j;
    }
}
