package com.xunmeng.pinduoduo.pdddiinterface.network.a.b;

import com.xunmeng.core.log.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.aa;
import okhttp3.ag;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends ag {
    private aa d;
    private String e;
    private int f;
    private int g;
    private int h;
    private long i;

    @Override // okhttp3.ag
    public long b() {
        return this.g;
    }

    @Override // okhttp3.ag
    public void c(okio.d dVar) throws IOException {
        FileInputStream fileInputStream;
        int i;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(this.e);
        } catch (Throwable th) {
            th = th;
        }
        try {
            long j = this.i;
            if (j != 0 && fileInputStream.skip(j) != this.i) {
                throw new IOException("CustomInputStreamModel skip failed");
            }
            int i2 = ((this.g - 1) / this.h) + 1;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074jm\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.f), Integer.valueOf(this.g), Long.valueOf(this.i), Integer.valueOf(i2));
            byte[] bArr = new byte[this.h];
            for (int i3 = 0; i3 < i2; i3++) {
                if (i3 == i2 - 1) {
                    i = this.g - (this.h * i3);
                } else {
                    i = this.h;
                }
                int read = fileInputStream.read(bArr, 0, i);
                Logger.logD("galerie.upload.CustomInputStreamModel", "loop:" + i3 + " byteCount:" + read, "0");
                dVar.e().aA(bArr, 0, read);
                dVar.ar();
            }
            try {
                fileInputStream.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public a(aa aaVar, com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a aVar) {
        this.d = aaVar;
        this.e = aVar.a();
        this.f = aVar.b();
        this.g = aVar.c();
        this.h = aVar.d();
        this.i = aVar.e();
    }

    @Override // okhttp3.ag
    public aa a() {
        return this.d;
    }
}
