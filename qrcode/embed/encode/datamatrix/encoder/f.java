package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class f implements g {
    private static void c(h hVar, CharSequence charSequence) {
        try {
            int t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence);
            if (t == 0) {
                return;
            }
            boolean z = true;
            if (t == 1) {
                hVar.q();
                int k = hVar.p().k() - hVar.j();
                if (hVar.o() == 0 && k <= 2) {
                    return;
                }
            }
            if (t <= 4) {
                int i = t - 1;
                String e = e(charSequence, 0);
                if (!(!hVar.n()) || i > 2) {
                    z = false;
                }
                if (i <= 2) {
                    hVar.r(hVar.j() + i);
                    if (hVar.p().k() - hVar.j() >= 3) {
                        hVar.r(hVar.j() + com.xunmeng.pinduoduo.aop_defensor.l.m(e));
                        z = false;
                    }
                }
                if (z) {
                    hVar.s();
                    hVar.f19677a -= i;
                } else {
                    hVar.h(e);
                }
                return;
            }
            throw new IllegalStateException("Count must not exceed 4");
        } finally {
            hVar.l(0);
        }
    }

    private static void d(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c >= '@' && c <= '^') {
            sb.append((char) (c - '@'));
        } else {
            j.f(c);
        }
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.g
    public void b(h hVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.n()) {
                break;
            }
            d(hVar.f(), sb);
            hVar.f19677a++;
            if (sb.length() >= 4) {
                hVar.h(e(sb, 0));
                sb.delete(0, 4);
                if (j.b(hVar.d(), hVar.f19677a, a()) != a()) {
                    hVar.l(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        c(hVar, sb);
    }

    private static String e(CharSequence charSequence, int i) {
        char c;
        char c2;
        int t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence) - i;
        if (t != 0) {
            char charAt = charSequence.charAt(i);
            char c3 = 0;
            if (t >= 2) {
                c = charSequence.charAt(i + 1);
            } else {
                c = 0;
            }
            if (t >= 3) {
                c2 = charSequence.charAt(i + 2);
            } else {
                c2 = 0;
            }
            if (t >= 4) {
                c3 = charSequence.charAt(i + 3);
            }
            int i2 = (charAt << 18) + (c << '\f') + (c2 << 6) + c3;
            char c4 = (char) ((i2 >> 8) & 255);
            char c5 = (char) (i2 & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append((char) ((i2 >> 16) & 255));
            if (t >= 2) {
                sb.append(c4);
            }
            if (t >= 3) {
                sb.append(c5);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }

    public int a() {
        return 4;
    }
}
