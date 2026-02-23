package com.xunmeng.pinduoduo.qrcode.embed.encode.a.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b extends g {
    private final short f;
    private final short g;

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.g
    public void a(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.g;
            if (i < s) {
                if (i == 0 || (i == 31 && s <= 62)) {
                    aVar.e(31, 5);
                    short s2 = this.g;
                    if (s2 > 62) {
                        aVar.e(s2 - 31, 16);
                    } else if (i == 0) {
                        aVar.e(Math.min((int) s2, 31), 5);
                    } else {
                        aVar.e(s2 - 31, 5);
                    }
                }
                aVar.e(bArr[this.f + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append((int) this.f);
        sb.append("::");
        sb.append((this.f + this.g) - 1);
        sb.append('>');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(g gVar, int i, int i2) {
        super(gVar);
        this.f = (short) i;
        this.g = (short) i2;
    }
}
