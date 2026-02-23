package com.xunmeng.pinduoduo.fastjs.a;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private InputStream f14889a;
    private boolean b;

    public abstract InputStream f() throws Throwable;

    protected abstract void g(Throwable th);

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    private void c() throws Throwable {
        if (this.b) {
            return;
        }
        this.f14889a = f();
        this.b = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.b) {
            this.f14889a.close();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            c();
            return this.f14889a.read();
        } catch (Throwable th) {
            g(th);
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            c();
            return this.f14889a.read(bArr, i, i2);
        } catch (Throwable th) {
            g(th);
            return -1;
        }
    }
}
