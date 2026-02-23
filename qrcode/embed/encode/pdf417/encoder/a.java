package com.xunmeng.pinduoduo.qrcode.embed.encode.pdf417.encoder;

import java.lang.reflect.Array;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a {
    private final b[] d;
    private int e;
    private final int f;
    private final int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.e++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b() {
        return this.d[this.e];
    }

    public byte[][] c(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance(byte.class, this.f * i2, this.g * i);
        int i3 = this.f * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.d[i4 / i2].b(i);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i, int i2) {
        b[] bVarArr = new b[i];
        this.d = bVarArr;
        int length = bVarArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.d[i3] = new b(((i2 + 4) * 17) + 1);
        }
        this.g = i2 * 17;
        this.f = i;
        this.e = -1;
    }
}
