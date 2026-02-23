package com.xunmeng.pinduoduo.web.parallelrequesthtml;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PipedInputStream;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends PipedInputStream {

    /* renamed from: a  reason: collision with root package name */
    private BufferedInputStream f26080a;
    private BufferedInputStream b;
    private boolean c;
    private boolean d;
    private final WeakReference<a> e;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    @Override // java.io.PipedInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        Logger.logI("Uno.Parallel-Request.ParallelRequestStream", "close: netStreamReadComplete=" + this.c + ", memStreamReadComplete=" + this.d, "0");
        Object obj = null;
        BufferedInputStream bufferedInputStream = this.f26080a;
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        this.f26080a = null;
        BufferedInputStream bufferedInputStream2 = this.b;
        if (bufferedInputStream2 != null) {
            bufferedInputStream2.close();
        }
        this.b = null;
        a aVar = this.e.get();
        if (aVar != null) {
            aVar.a();
        }
        if (0 != 0) {
            Logger.e("Uno.Parallel-Request.ParallelRequestStream", "throw error:", (Throwable) null);
            if (obj instanceof IOException) {
                throw null;
            }
            throw new IOException((Throwable) null);
        }
    }

    @Override // java.io.PipedInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i;
        try {
            BufferedInputStream bufferedInputStream = this.f26080a;
            if (bufferedInputStream != null && !this.d) {
                i = bufferedInputStream.read();
            } else {
                i = -1;
            }
            if (i == -1) {
                this.d = true;
                BufferedInputStream bufferedInputStream2 = this.b;
                if (bufferedInputStream2 != null && !this.c && (i = bufferedInputStream2.read()) == -1) {
                    this.c = true;
                }
            }
        } catch (Throwable th) {
            Logger.logI("Uno.Parallel-Request.ParallelRequestStream", "read error:" + l.r(th), "0");
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException(th);
        }
        return i;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.PipedInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        int length = bArr.length;
        if ((i | i2) >= 0 && i <= length && length - i >= i2) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    int read = read();
                    if (read == -1) {
                        if (i3 == 0) {
                            i3 = -1;
                        }
                        return i3;
                    }
                    bArr[i + i3] = (byte) read;
                    i3++;
                } catch (IOException e) {
                    if (i3 != 0) {
                        return i3;
                    }
                    throw e;
                }
            }
            return i2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public e(a aVar, ByteArrayOutputStream byteArrayOutputStream, BufferedInputStream bufferedInputStream) {
        this.c = true;
        this.d = true;
        if (bufferedInputStream != null) {
            this.b = bufferedInputStream;
            this.c = false;
        }
        if (byteArrayOutputStream != null) {
            this.f26080a = new BufferedInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            this.d = false;
        }
        this.e = new WeakReference<>(aVar);
    }
}
