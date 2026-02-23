package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a implements g {
    private static char c(char c, char c2) {
        if (j.c(c) && j.c(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.g
    public void b(h hVar) {
        if (j.e(hVar.d(), hVar.f19677a) >= 2) {
            hVar.i(c(hVar.d().charAt(hVar.f19677a), hVar.d().charAt(hVar.f19677a + 1)));
            hVar.f19677a += 2;
            return;
        }
        char f = hVar.f();
        int b = j.b(hVar.d(), hVar.f19677a, a());
        if (b != a()) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b == 5) {
                                hVar.i((char) 231);
                                hVar.l(5);
                                return;
                            }
                            throw new IllegalStateException("Illegal mode: " + b);
                        }
                        hVar.i((char) 240);
                        hVar.l(4);
                        return;
                    }
                    hVar.i((char) 238);
                    hVar.l(3);
                    return;
                }
                hVar.i((char) 239);
                hVar.l(2);
                return;
            }
            hVar.i((char) 230);
            hVar.l(1);
        } else if (j.d(f)) {
            hVar.i((char) 235);
            hVar.i((char) ((f - 128) + 1));
            hVar.f19677a++;
        } else {
            hVar.i((char) (f + 1));
            hVar.f19677a++;
        }
    }

    public int a() {
        return 0;
    }
}
