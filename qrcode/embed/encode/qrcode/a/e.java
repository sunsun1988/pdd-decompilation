package com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.ErrorCorrectionLevel;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class e {
    private static final int[][] k = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] l = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    private static final int[][] m = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, ErrorCode.EVENT_DATA_ENCODED, -1}, new int[]{6, 26, 52, 78, ErrorCode.EVENT_TRANSFER_ERROR, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, ErrorCode.EVENT_DATA_ENCODED, 150}, new int[]{6, 24, 50, 76, 102, TDnsSourceType.kDSourceSession, 154}, new int[]{6, 28, 54, 80, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, 142, 170}};
    private static final int[][] n = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static void a(b bVar) {
        bVar.g((byte) -1);
    }

    private static boolean o(int i) {
        if (i == -1) {
            return true;
        }
        return false;
    }

    private static void r(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (o(bVar.c(i4, i2))) {
                bVar.e(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    private static void s(int i, int i2, b bVar) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (o(bVar.c(i, i4))) {
                bVar.e(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    private static void t(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.e(i + i4, i2 + i3, l[i3][i4]);
            }
        }
    }

    private static void u(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.e(i + i4, i2 + i3, k[i3][i4]);
            }
        }
    }

    static void d(ErrorCorrectionLevel errorCorrectionLevel, int i, b bVar) throws WriterException {
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        i(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.a(); i2++) {
            boolean c = aVar.c((aVar.a() - 1) - i2);
            int[][] iArr = n;
            bVar.f(iArr[i2][0], iArr[i2][1], c);
            if (i2 < 8) {
                bVar.f((bVar.b() - i2) - 1, 8, c);
            } else {
                bVar.f(8, (bVar.a() - 7) + (i2 - 8), c);
            }
        }
    }

    static int h(int i, int i2) {
        if (i2 != 0) {
            int g = g(i2);
            int i3 = i << (g - 1);
            while (g(i3) >= g) {
                i3 ^= i2 << (g(i3) - g);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    private static void p(b bVar) {
        int i = 8;
        while (i < bVar.b() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (o(bVar.c(i, 6))) {
                bVar.e(i, 6, i3);
            }
            if (o(bVar.c(6, i))) {
                bVar.e(6, i, i3);
            }
            i = i2;
        }
    }

    private static void v(b bVar) throws WriterException {
        int length = k[0].length;
        u(0, 0, bVar);
        u(bVar.b() - length, 0, bVar);
        u(0, bVar.b() - length, bVar);
        r(0, 7, bVar);
        r(bVar.b() - 8, 7, bVar);
        r(0, bVar.b() - 8, bVar);
        s(7, 0, bVar);
        s((bVar.a() - 7) - 1, 0, bVar);
        s(7, bVar.a() - 7, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, ErrorCorrectionLevel errorCorrectionLevel, com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar2, int i, b bVar) throws WriterException {
        a(bVar);
        c(aVar2, bVar);
        d(errorCorrectionLevel, i, bVar);
        e(aVar2, bVar);
        f(aVar, i, bVar);
    }

    static void c(com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar, b bVar) throws WriterException {
        v(bVar);
        q(bVar);
        w(aVar, bVar);
        p(bVar);
    }

    static void e(com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar, b bVar) throws WriterException {
        if (aVar.a() < 7) {
            return;
        }
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2 = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        j(aVar, aVar2);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean c = aVar2.c(i);
                i--;
                bVar.f(i2, (bVar.a() - 11) + i3, c);
                bVar.f((bVar.a() - 11) + i3, i2, c);
            }
        }
    }

    static void f(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, int i, b bVar) throws WriterException {
        boolean z;
        int b = bVar.b() - 1;
        int a2 = bVar.a() - 1;
        int i2 = 0;
        int i3 = -1;
        while (b > 0) {
            if (b == 6) {
                b--;
            }
            while (a2 >= 0 && a2 < bVar.a()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = b - i4;
                    if (o(bVar.c(i5, a2))) {
                        if (i2 < aVar.a()) {
                            z = aVar.c(i2);
                            i2++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && d.e(i, i5, a2)) {
                            z = !z;
                        }
                        bVar.f(i5, a2, z);
                    }
                }
                a2 += i3;
            }
            i3 = -i3;
            a2 += i3;
            b -= 2;
        }
        if (i2 == aVar.a()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i2 + '/' + aVar.a());
    }

    static int g(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    static void i(ErrorCorrectionLevel errorCorrectionLevel, int i, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar) throws WriterException {
        if (f.g(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.e(bits, 5);
            aVar.e(h(bits, 1335), 10);
            com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2 = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
            aVar2.e(21522, 15);
            aVar.g(aVar2);
            if (aVar.a() == 15) {
                return;
            }
            throw new WriterException("should not happen but we got: " + aVar.a());
        }
        throw new WriterException("Invalid mask pattern");
    }

    static void j(com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2) throws WriterException {
        aVar2.e(aVar.a(), 6);
        aVar2.e(h(aVar.a(), 7973), 12);
        if (aVar2.a() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar2.a());
    }

    private static void q(b bVar) throws WriterException {
        if (bVar.c(8, bVar.a() - 8) != 0) {
            bVar.e(8, bVar.a() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    private static void w(com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a aVar, b bVar) {
        if (aVar.a() < 2) {
            return;
        }
        int a2 = aVar.a() - 1;
        int[][] iArr = m;
        int[] iArr2 = iArr[a2];
        int length = iArr[a2].length;
        for (int i = 0; i < length; i++) {
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr2[i];
                int i4 = iArr2[i2];
                if (i4 != -1 && i3 != -1 && o(bVar.c(i4, i3))) {
                    t(i4 - 2, i3 - 2, bVar);
                }
            }
        }
    }
}
