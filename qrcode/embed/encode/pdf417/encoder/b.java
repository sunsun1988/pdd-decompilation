package com.xunmeng.pinduoduo.qrcode.embed.encode.pdf417.encoder;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b {
    private final byte[] c;
    private int d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.d;
            this.d = i3 + 1;
            e(i3, z);
        }
    }

    private void e(int i, boolean z) {
        this.c[i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] b(int i) {
        int length = this.c.length * i;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = this.c[i2 / i];
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i) {
        this.c = new byte[i];
    }
}
