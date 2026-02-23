package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements g {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(h hVar, StringBuilder sb) {
        hVar.h(g(sb, 0));
        sb.delete(0, 3);
    }

    int e(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        } else if (c >= '0' && c <= '9') {
            sb.append((char) ((c - '0') + 4));
            return 1;
        } else if (c >= 'A' && c <= 'Z') {
            sb.append((char) ((c - 'A') + 14));
            return 1;
        } else if (c >= 0 && c <= 31) {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        } else if (c >= '!' && c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        } else if (c >= ':' && c <= '@') {
            sb.append((char) 1);
            sb.append((char) ((c - ':') + 15));
            return 2;
        } else if (c >= '[' && c <= '_') {
            sb.append((char) 1);
            sb.append((char) ((c - '[') + 22));
            return 2;
        } else if (c >= '`' && c <= 127) {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        } else if (c >= 128) {
            sb.append("\u0001\u001e");
            return e((char) (c - TDnsSourceType.kDSourceSession), sb) + 2;
        } else {
            throw new IllegalArgumentException("Illegal character: " + c);
        }
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder.g
    public void b(h hVar) {
        int b;
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!hVar.n()) {
                break;
            }
            char f = hVar.f();
            hVar.f19677a++;
            int e = e(f, sb);
            int j = hVar.j() + ((sb.length() / 3) * 2);
            hVar.r(j);
            int k = hVar.p().k() - j;
            if (!hVar.n()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (k < 2 || k > 2)) {
                    e = f(hVar, sb, sb2, e);
                }
                while (sb.length() % 3 == 1 && ((e <= 3 && k != 1) || e > 3)) {
                    e = f(hVar, sb, sb2, e);
                }
            } else if (sb.length() % 3 == 0 && (b = j.b(hVar.d(), hVar.f19677a, a())) != a()) {
                hVar.l(b);
                break;
            }
        }
        d(hVar, sb);
    }

    private int f(h hVar, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        hVar.f19677a--;
        int e = e(hVar.f(), sb2);
        hVar.s();
        return e;
    }

    private static String g(CharSequence charSequence, int i) {
        int charAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (charAt / TDnsSourceType.kDSourceProxy), (char) (charAt % TDnsSourceType.kDSourceProxy)});
    }

    void d(h hVar, StringBuilder sb) {
        int length = sb.length() % 3;
        int j = hVar.j() + ((sb.length() / 3) * 2);
        hVar.r(j);
        int k = hVar.p().k() - j;
        if (length == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                c(hVar, sb);
            }
            if (hVar.n()) {
                hVar.i((char) 254);
            }
        } else if (k == 1 && length == 1) {
            while (sb.length() >= 3) {
                c(hVar, sb);
            }
            if (hVar.n()) {
                hVar.i((char) 254);
            }
            hVar.f19677a--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                c(hVar, sb);
            }
            if (k > 0 || hVar.n()) {
                hVar.i((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        hVar.l(0);
    }

    public int a() {
        return 1;
    }
}
