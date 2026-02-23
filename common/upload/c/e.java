package com.xunmeng.pinduoduo.common.upload.c;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import java.util.zip.Checksum;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements Checksum {
    private static final long[] c = new long[TDnsSourceType.kDSourceProxy];
    private long d = 0;

    static {
        for (int i = 0; i < 256; i++) {
            long j = i;
            for (int i2 = 0; i2 < 8; i2++) {
                if ((j & 1) == 1) {
                    j = (j >>> 1) ^ (-3932672073523589310L);
                } else {
                    j >>>= 1;
                }
            }
            c[i] = j;
        }
    }

    public void a(byte[] bArr, int i) {
        this.d ^= -1;
        int i2 = 0;
        while (i > 0) {
            long[] jArr = c;
            long j = this.d;
            this.d = (j >>> 8) ^ jArr[((int) (bArr[i2] ^ j)) & 255];
            i2++;
            i--;
        }
        this.d ^= -1;
    }

    public void b(byte b) {
        long j = this.d ^ (-1);
        this.d = j;
        long j2 = (j >>> 8) ^ c[((int) (b ^ j)) & 255];
        this.d = j2;
        this.d = j2 ^ (-1);
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        this.d = 0L;
    }

    @Override // java.util.zip.Checksum
    public void update(int i) {
        b((byte) (i & 255));
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            b(bArr[i]);
            i2--;
            i++;
        }
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.d;
    }
}
