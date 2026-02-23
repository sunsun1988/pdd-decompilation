package com.xunmeng.pinduoduo.amui.cache;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static int j(byte[] bArr, char c) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == c) {
                return i;
            }
        }
        return -1;
    }

    public static String c(String str, int i) {
        return g(i) + str;
    }

    private static String g(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(TimeStamp.getRealLocalTimeV2()));
        while (sb.length() < 13) {
            sb.insert(0, "0");
        }
        return ((Object) sb) + "-" + i + ' ';
    }

    private static boolean h(byte[] bArr) {
        if (bArr != null && bArr.length > 15 && bArr[13] == 45 && j(bArr, ' ') > 14) {
            return true;
        }
        return false;
    }

    private static byte[] k(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        if (i3 >= 0) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
            return bArr2;
        }
        throw new IllegalArgumentException(i + " > " + i2);
    }

    public static boolean a(String str) {
        if (!TextUtils.isEmpty(str) && b(str.getBytes())) {
            return true;
        }
        return false;
    }

    public static boolean b(byte[] bArr) {
        String[] i = i(bArr);
        if (i != null && i.length == 2) {
            String str = i[0];
            while (str.startsWith("0")) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 1, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
            }
            if (TimeStamp.getRealLocalTimeV2() > com.xunmeng.pinduoduo.aop_defensor.h.d(str) + (com.xunmeng.pinduoduo.aop_defensor.h.d(i[1]) * 1000)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] d(byte[] bArr, int i) {
        byte[] bytes = g(i).getBytes();
        byte[] bArr2 = new byte[bytes.length + bArr.length];
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
        return bArr2;
    }

    public static String e(String str) {
        if (!TextUtils.isEmpty(str) && h(str.getBytes())) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, str.indexOf(32) + 1, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        }
        return str;
    }

    public static byte[] f(byte[] bArr) {
        if (h(bArr)) {
            return k(bArr, j(bArr, ' ') + 1, bArr.length);
        }
        return bArr;
    }

    private static String[] i(byte[] bArr) {
        if (h(bArr)) {
            return new String[]{new String(k(bArr, 0, 13)), new String(k(bArr, 14, j(bArr, ' ')))};
        }
        return null;
    }
}
