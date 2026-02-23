package com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a;

import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import com.xunmeng.pinduoduo.qrcode.embed.encode.common.CharacterSetECI;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.ErrorCorrectionLevel;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.Mode;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class c {
    private static final int[] n = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    static byte[] f(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.c(com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.a.e).a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) l.b(iArr, length + i3);
        }
        return bArr2;
    }

    private static com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a p(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2) throws WriterException {
        return u(q(mode, aVar, aVar2, u(q(mode, aVar, aVar2, com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a.e(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    private static boolean s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a u(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a e = com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a.e(i2);
            if (v(i, e, errorCorrectionLevel)) {
                return e;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.c$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19685a;

        static {
            int[] iArr = new int[Mode.values().length];
            f19685a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19685a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19685a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19685a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static f a(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        String str2;
        com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a p;
        int m;
        CharacterSetECI characterSetECIByName;
        if (map != null && map.containsKey(EmbedEncodeHintType.CHARACTER_SET)) {
            str2 = l.h(map, EmbedEncodeHintType.CHARACTER_SET).toString();
        } else {
            str2 = "ISO-8859-1";
        }
        Mode r = r(str, str2);
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        if (r == Mode.BYTE && !l.R("ISO-8859-1", str2) && (characterSetECIByName = CharacterSetECI.getCharacterSetECIByName(str2)) != null) {
            w(characterSetECIByName, aVar);
        }
        g(r, aVar);
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2 = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        i(str, r, aVar2, str2);
        if (map != null && map.containsKey(EmbedEncodeHintType.QR_VERSION)) {
            p = com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a.e(h.c(l.h(map, EmbedEncodeHintType.QR_VERSION).toString()));
            if (!v(q(r, aVar, aVar2, p), p, errorCorrectionLevel)) {
                throw new WriterException("Data too big for requested version");
            }
        } else {
            p = p(errorCorrectionLevel, r, aVar, aVar2);
        }
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar3 = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        aVar3.f(aVar);
        if (r == Mode.BYTE) {
            m = aVar2.b();
        } else {
            m = l.m(str);
        }
        h(m, p, r, aVar3);
        aVar3.f(aVar2);
        a.b d = p.d(errorCorrectionLevel);
        int b = p.b() - d.c();
        c(b, aVar3);
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a e = e(aVar3, p.b(), b, d.b());
        f fVar = new f();
        fVar.c(errorCorrectionLevel);
        fVar.b(r);
        fVar.d(p);
        int c = p.c();
        b bVar = new b(c, c);
        int t = t(e, errorCorrectionLevel, p, bVar);
        fVar.e(t);
        e.b(e, errorCorrectionLevel, p, t, bVar);
        fVar.f(bVar);
        return fVar;
    }

    static int b(int i) {
        int[] iArr = n;
        if (i < iArr.length) {
            return l.b(iArr, i);
        }
        return -1;
    }

    static void c(int i, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar) throws WriterException {
        int i2;
        int i3 = i * 8;
        if (aVar.a() <= i3) {
            for (int i4 = 0; i4 < 4 && aVar.a() < i3; i4++) {
                aVar.d(false);
            }
            int a2 = aVar.a() & 7;
            if (a2 > 0) {
                while (a2 < 8) {
                    aVar.d(false);
                    a2++;
                }
            }
            int b = i - aVar.b();
            for (int i5 = 0; i5 < b; i5++) {
                if ((i5 & 1) == 0) {
                    i2 = 236;
                } else {
                    i2 = 17;
                }
                aVar.e(i2, 8);
            }
            if (aVar.a() == i3) {
                return;
            }
            throw new WriterException("Bits size does not equal capacity");
        }
        throw new WriterException("data bits cannot fit in the QR Code" + aVar.a() + " > " + i3);
    }

    static void d(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 < i3) {
            int i5 = i % i3;
            int i6 = i3 - i5;
            int i7 = i / i3;
            int i8 = i7 + 1;
            int i9 = i2 / i3;
            int i10 = i9 + 1;
            int i11 = i7 - i9;
            int i12 = i8 - i10;
            if (i11 == i12) {
                if (i3 == i6 + i5) {
                    if (i == ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                        if (i4 < i6) {
                            iArr[0] = i9;
                            iArr2[0] = i11;
                            return;
                        }
                        iArr[0] = i10;
                        iArr2[0] = i12;
                        return;
                    }
                    throw new WriterException("Total bytes mismatch");
                }
                throw new WriterException("RS blocks mismatch");
            }
            throw new WriterException("EC bytes mismatch");
        }
        throw new WriterException("Block ID too large");
    }

    static com.xunmeng.pinduoduo.qrcode.embed.encode.common.a e(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, int i, int i2, int i3) throws WriterException {
        if (aVar.b() == i2) {
            ArrayList<a> arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                d(i, i2, i3, i7, iArr, iArr2);
                int b = l.b(iArr, 0);
                byte[] bArr = new byte[b];
                aVar.h(i4 * 8, bArr, 0, b);
                byte[] f = f(bArr, l.b(iArr2, 0));
                arrayList.add(new a(bArr, f));
                i5 = Math.max(i5, b);
                i6 = Math.max(i6, f.length);
                i4 += l.b(iArr, 0);
            }
            if (i2 == i4) {
                com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2 = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
                for (int i8 = 0; i8 < i5; i8++) {
                    for (a aVar3 : arrayList) {
                        byte[] a2 = aVar3.a();
                        if (i8 < a2.length) {
                            aVar2.e(a2[i8], 8);
                        }
                    }
                }
                for (int i9 = 0; i9 < i6; i9++) {
                    for (a aVar4 : arrayList) {
                        byte[] b2 = aVar4.b();
                        if (i9 < b2.length) {
                            aVar2.e(b2[i9], 8);
                        }
                    }
                }
                if (i == aVar2.b()) {
                    return aVar2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + aVar2.b() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    static void i(String str, Mode mode, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, String str2) throws WriterException {
        int b = l.b(AnonymousClass1.f19685a, mode.ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b == 4) {
                        m(str, aVar);
                        return;
                    }
                    throw new WriterException("Invalid mode: " + mode);
                }
                l(str, aVar, str2);
                return;
            }
            k(str, aVar);
            return;
        }
        j(str, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[LOOP:0: B:4:0x0008->B:17:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0044 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m(java.lang.String r6, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a r7) throws com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException {
        /*
            java.lang.String r0 = "Shift_JIS"
            byte[] r6 = r6.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L4d
            int r0 = r6.length
            r1 = 0
        L8:
            if (r1 >= r0) goto L4c
            r2 = r6[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r1 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            r3 = 33088(0x8140, float:4.6366E-41)
            r4 = -1
            if (r2 < r3) goto L24
            r5 = 40956(0x9ffc, float:5.7392E-41)
            if (r2 > r5) goto L24
        L22:
            int r2 = r2 - r3
            goto L33
        L24:
            r3 = 57408(0xe040, float:8.0446E-41)
            if (r2 < r3) goto L32
            r3 = 60351(0xebbf, float:8.457E-41)
            if (r2 > r3) goto L32
            r3 = 49472(0xc140, float:6.9325E-41)
            goto L22
        L32:
            r2 = -1
        L33:
            if (r2 == r4) goto L44
            int r3 = r2 >> 8
            int r3 = r3 * 192
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r3 + r2
            r2 = 13
            r7.e(r3, r2)
            int r1 = r1 + 2
            goto L8
        L44:
            com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException r6 = new com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException
            java.lang.String r7 = "Invalid byte sequence"
            r6.<init>(r7)
            throw r6
        L4c:
            return
        L4d:
            r6 = move-exception
            com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException r7 = new com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException
            r7.<init>(r6)
            goto L55
        L54:
            throw r7
        L55:
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a.c.m(java.lang.String, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a):void");
    }

    private static Mode r(String str, String str2) {
        if (l.R("Shift_JIS", str2) && s(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < l.m(str); i++) {
            char charAt = str.charAt(i);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else if (b(charAt) != -1) {
                z = true;
            } else {
                return Mode.BYTE;
            }
        }
        if (z) {
            return Mode.ALPHANUMERIC;
        }
        if (z2) {
            return Mode.NUMERIC;
        }
        return Mode.BYTE;
    }

    private static void w(CharacterSetECI characterSetECI, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar) {
        aVar.e(Mode.ECI.getBits(), 4);
        aVar.e(characterSetECI.getValue(), 8);
    }

    static void g(Mode mode, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar) {
        aVar.e(mode.getBits(), 4);
    }

    static void h(int i, com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar, Mode mode, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(aVar);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            aVar2.e(i, characterCountBits);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    static void j(CharSequence charSequence, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar) {
        int t = l.t(charSequence);
        int i = 0;
        while (i < t) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < t) {
                aVar.e((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < t) {
                    aVar.e((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.e(charAt, 4);
                }
            }
        }
    }

    static void k(CharSequence charSequence, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar) throws WriterException {
        int t = l.t(charSequence);
        int i = 0;
        while (i < t) {
            int b = b(charSequence.charAt(i));
            if (b != -1) {
                int i2 = i + 1;
                if (i2 < t) {
                    int b2 = b(charSequence.charAt(i2));
                    if (b2 != -1) {
                        aVar.e((b * 45) + b2, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    aVar.e(b, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    static void l(String str, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                aVar.e(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    private static int o(b bVar) {
        return d.a(bVar) + d.b(bVar) + d.c(bVar) + d.d(bVar);
    }

    private static int q(Mode mode, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2, com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar3) {
        return aVar.a() + mode.getCharacterCountBits(aVar3) + aVar2.a();
    }

    private static int t(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, ErrorCorrectionLevel errorCorrectionLevel, com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar2, b bVar) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            e.b(aVar, errorCorrectionLevel, aVar2, i3, bVar);
            int o = o(bVar);
            if (o < i) {
                i2 = i3;
                i = o;
            }
        }
        return i2;
    }

    private static boolean v(int i, com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (aVar.b() - aVar.d(errorCorrectionLevel).c() >= (i + 7) / 8) {
            return true;
        }
        return false;
    }
}
