package com.xunmeng.pinduoduo.fastjs.a;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    protected ByteBuffer f14890a;
    protected boolean b;
    protected int c;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public boolean d() {
        if (!this.b && this.f14890a.position() == this.c) {
            return true;
        }
        return false;
    }

    public b(InputStream inputStream, int i) {
        super(inputStream);
        this.f14890a = ByteBuffer.wrap(new byte[i]);
        this.c = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read >= 0) {
            this.f14890a.put((byte) read);
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int read = super.read(bArr, i, i2);
            if (read > 0) {
                this.f14890a.put(bArr, i, read);
            }
            return read;
        } catch (IOException e) {
            this.b = true;
            throw e;
        }
    }
}
