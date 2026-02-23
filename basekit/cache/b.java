package com.xunmeng.pinduoduo.basekit.cache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements Closeable {
    private final InputStream c;
    private final Charset d;
    private byte[] e;
    private int f;
    private int g;

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void h() throws IOException {
        byte[] bArr = this.e;
        if (bArr == null) {
            return;
        }
        int read = this.c.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f = 0;
            this.g = read;
            return;
        }
        throw new EOFException();
    }

    public String a() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.c) {
            if (this.e != null) {
                if (this.f >= this.g) {
                    h();
                }
                for (int i3 = this.f; i3 != this.g; i3++) {
                    byte[] bArr2 = this.e;
                    if (bArr2[i3] == 10) {
                        if (i3 != this.f) {
                            i2 = i3 - 1;
                            if (bArr2[i2] == 13) {
                                byte[] bArr3 = this.e;
                                int i4 = this.f;
                                String str = new String(bArr3, i4, i2 - i4, this.d);
                                this.f = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        byte[] bArr32 = this.e;
                        int i42 = this.f;
                        String str2 = new String(bArr32, i42, i2 - i42, this.d);
                        this.f = i3 + 1;
                        return str2;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.g - this.f) + 80) { // from class: com.xunmeng.pinduoduo.basekit.cache.b.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i5;
                        if (this.count > 0 && this.buf[this.count - 1] == 13) {
                            i5 = this.count - 1;
                        } else {
                            i5 = this.count;
                        }
                        return new String(this.buf, 0, i5, b.this.d);
                    }
                };
                loop1: while (true) {
                    byte[] bArr4 = this.e;
                    int i5 = this.f;
                    byteArrayOutputStream.write(bArr4, i5, this.g - i5);
                    this.g = -1;
                    h();
                    i = this.f;
                    while (i != this.g) {
                        bArr = this.e;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f;
                if (i != i6) {
                    byteArrayOutputStream.write(bArr, i6, i - i6);
                }
                this.f = i + 1;
                return byteArrayOutputStream.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.c) {
            if (this.e != null) {
                this.e = null;
                this.c.close();
            }
        }
    }

    public b(InputStream inputStream, int i, Charset charset) {
        if (inputStream != null) {
            if (charset != null) {
                if (i >= 0) {
                    if (!charset.equals(Charset.forName("US-ASCII")) && !charset.equals(Charset.forName("UTF-8")) && !charset.equals(Charset.forName("ISO_8859_1"))) {
                        throw new IllegalArgumentException("Unsupported encoding");
                    }
                    this.c = inputStream;
                    this.d = charset;
                    this.e = new byte[i];
                    return;
                }
                throw new IllegalArgumentException("capacity <= 0");
            }
            throw new NullPointerException("charset == null");
        }
        throw new NullPointerException("in == null");
    }
}
