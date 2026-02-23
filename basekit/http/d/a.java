package com.xunmeng.pinduoduo.basekit.http.d;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString().toUpperCase(Locale.US);
    }

    public static byte[] b(String str) {
        int m = l.m(str);
        byte[] bArr = new byte[m / 2];
        for (int i = 0; i < m; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }
}
