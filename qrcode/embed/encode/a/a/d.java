package com.xunmeng.pinduoduo.qrcode.embed.encode.a.a;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    static final String[] f19672a = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};
    static final int[][] b = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};
    static final int[][] c;
    private static final int[][] e;
    private final byte[] f;

    static {
        int[][] iArr = (int[][]) Array.newInstance(int.class, 5, TDnsSourceType.kDSourceProxy);
        e = iArr;
        iArr[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            e[0][i] = (i - 65) + 2;
        }
        e[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            e[1][i2] = (i2 - 97) + 2;
        }
        e[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            e[2][i3] = (i3 - 48) + 2;
        }
        int[][] iArr2 = e;
        iArr2[2][44] = 12;
        iArr2[2][46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, ErrorCode.EVENT_DATA_ENCODED, 127};
        for (int i4 = 0; i4 < 28; i4++) {
            e[3][l.b(iArr3, i4)] = i4;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, ErrorCode.EVENT_NETWORK_NO_CALLBACK};
        for (int i5 = 0; i5 < 31; i5++) {
            if (l.b(iArr4, i5) > 0) {
                e[4][l.b(iArr4, i5)] = i5;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance(int.class, 6, 6);
        c = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = c;
        iArr7[0][4] = 0;
        iArr7[1][4] = 0;
        iArr7[1][0] = 28;
        iArr7[3][4] = 0;
        iArr7[2][4] = 0;
        iArr7[2][0] = 15;
    }

    private Collection<f> g(Iterable<f> iterable, int i) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            h(fVar, i, linkedList);
        }
        return k(linkedList);
    }

    private void h(f fVar, int i, Collection<f> collection) {
        boolean z;
        char c2 = (char) (this.f[i] & 255);
        if (l.b(e[fVar.b()], c2) > 0) {
            z = true;
        } else {
            z = false;
        }
        f fVar2 = null;
        for (int i2 = 0; i2 <= 4; i2++) {
            int b2 = l.b(e[i2], c2);
            if (b2 > 0) {
                if (fVar2 == null) {
                    fVar2 = fVar.h(i);
                }
                if (!z || i2 == fVar.b() || i2 == 2) {
                    collection.add(fVar2.e(i2, b2));
                }
                if (!z && l.b(c[fVar.b()], i2) >= 0) {
                    collection.add(fVar2.f(i2, b2));
                }
            }
        }
        if (fVar.c() > 0 || l.b(e[fVar.b()], c2) == 0) {
            collection.add(fVar.g(i));
        }
    }

    private static Collection<f> i(Iterable<f> iterable, int i, int i2) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            j(fVar, i, i2, linkedList);
        }
        return k(linkedList);
    }

    private static Collection<f> k(Iterable<f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (f fVar : iterable) {
            boolean z = true;
            Iterator V = l.V(linkedList);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                f fVar2 = (f) V.next();
                if (fVar2.i(fVar)) {
                    z = false;
                    break;
                } else if (fVar.i(fVar2)) {
                    V.remove();
                }
            }
            if (z) {
                linkedList.add(fVar);
            }
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.a d() {
        /*
            r8 = this;
            com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.f r0 = com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.f.f19674a
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = 0
        L8:
            byte[] r3 = r8.f
            int r4 = r3.length
            if (r2 >= r4) goto L4c
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L15
            r5 = r3[r4]
            goto L16
        L15:
            r5 = 0
        L16:
            r3 = r3[r2]
            r6 = 13
            if (r3 == r6) goto L38
            r6 = 44
            r7 = 32
            if (r3 == r6) goto L34
            r6 = 46
            if (r3 == r6) goto L30
            r6 = 58
            if (r3 == r6) goto L2c
        L2a:
            r3 = 0
            goto L3d
        L2c:
            if (r5 != r7) goto L2a
            r3 = 5
            goto L3d
        L30:
            if (r5 != r7) goto L2a
            r3 = 3
            goto L3d
        L34:
            if (r5 != r7) goto L2a
            r3 = 4
            goto L3d
        L38:
            r3 = 10
            if (r5 != r3) goto L2a
            r3 = 2
        L3d:
            if (r3 <= 0) goto L45
            java.util.Collection r0 = i(r0, r2, r3)
            r2 = r4
            goto L49
        L45:
            java.util.Collection r0 = r8.g(r0, r2)
        L49:
            int r2 = r2 + 1
            goto L8
        L4c:
            com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.d$1 r1 = new com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.d$1
            r1.<init>()
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.f r0 = (com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.f) r0
            byte[] r1 = r8.f
            com.xunmeng.pinduoduo.qrcode.embed.encode.common.a r0 = r0.j(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.qrcode.embed.encode.a.a.d.d():com.xunmeng.pinduoduo.qrcode.embed.encode.common.a");
    }

    public d(byte[] bArr) {
        this.f = bArr;
    }

    private static void j(f fVar, int i, int i2, Collection<f> collection) {
        f h = fVar.h(i);
        collection.add(h.e(4, i2));
        if (fVar.b() != 4) {
            collection.add(h.f(4, i2));
        }
        if (i2 == 3 || i2 == 4) {
            collection.add(h.e(2, 16 - i2).e(2, 1));
        }
        if (fVar.c() > 0) {
            collection.add(fVar.g(i).g(i + 1));
        }
    }
}
