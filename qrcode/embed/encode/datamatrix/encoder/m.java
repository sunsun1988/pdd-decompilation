package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class m extends c {
    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.c
    int e(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
        } else if (c == '*') {
            sb.append((char) 1);
        } else if (c == '>') {
            sb.append((char) 2);
        } else if (c == ' ') {
            sb.append((char) 3);
        } else if (c >= '0' && c <= '9') {
            sb.append((char) ((c - '0') + 4));
        } else if (c >= 'A' && c <= 'Z') {
            sb.append((char) ((c - 'A') + 14));
        } else {
            j.f(c);
        }
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.c, com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.g
    public void b(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.n()) {
                break;
            }
            char f = hVar.f();
            hVar.f19677a++;
            e(f, sb);
            if (sb.length() % 3 == 0) {
                c(hVar, sb);
                int b = j.b(hVar.d(), hVar.f19677a, a());
                if (b != a()) {
                    hVar.l(b);
                    break;
                }
            }
        }
        d(hVar, sb);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.c
    void d(h hVar, StringBuilder sb) {
        hVar.q();
        int k = hVar.p().k() - hVar.j();
        hVar.f19677a -= sb.length();
        if (hVar.o() > 1 || k > 1 || hVar.o() != k) {
            hVar.i((char) 254);
        }
        if (hVar.k() < 0) {
            hVar.l(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.c
    public int a() {
        return 3;
    }
}
