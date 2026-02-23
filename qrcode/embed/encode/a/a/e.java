package com.xunmeng.pinduoduo.qrcode.embed.encode.a.a;

import com.xunmeng.pinduoduo.aop_defensor.i;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class e extends g {
    private final short f;
    private final short g;

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.g
    void a(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, byte[] bArr) {
        aVar.e(this.f, this.g);
    }

    public String toString() {
        short s = this.f;
        short s2 = this.g;
        int i = (s & ((1 << s2) - 1)) | (1 << s2);
        return '<' + i.a(Integer.toBinaryString(i | (1 << this.g)), 1) + '>';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(g gVar, int i, int i2) {
        super(gVar);
        this.f = (short) i;
        this.g = (short) i2;
    }
}
