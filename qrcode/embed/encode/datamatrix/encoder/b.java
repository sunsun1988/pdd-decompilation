package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b implements g {
    private static char c(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        if (i2 <= 255) {
            return (char) i2;
        }
        return (char) (i2 - 256);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.g
    public void b(h hVar) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!hVar.n()) {
                break;
            }
            sb.append(hVar.f());
            hVar.f19677a++;
            int b = j.b(hVar.d(), hVar.f19677a, a());
            if (b != a()) {
                hVar.l(b);
                break;
            }
        }
        int length = sb.length() - 1;
        int j = hVar.j() + length + 1;
        hVar.r(j);
        if (hVar.p().k() - j > 0) {
            z = true;
        } else {
            z = false;
        }
        if (hVar.n() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else if (length <= 1555) {
                sb.setCharAt(0, (char) ((length / 250) + 249));
                sb.insert(1, (char) (length % 250));
            } else {
                throw new IllegalStateException("Message length not in valid ranges: " + length);
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            hVar.i(c(sb.charAt(i), hVar.j() + 1));
        }
    }

    public int a() {
        return 5;
    }
}
