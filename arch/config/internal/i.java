package com.xunmeng.pinduoduo.arch.config.internal;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.security.MessageDigest;
import okio.ByteString;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    public static void a(String str, long j) {
        String str2 = Thread.currentThread().getName() + " : " + str;
        if (j > 0) {
            Logger.logI("PinRC.StartupCost", str2 + " cost: " + (SystemClock.elapsedRealtime() - j) + "ms", "0");
            return;
        }
        Logger.logI("PinRC.StartupCost", str2, "0");
    }

    public static boolean b(byte[] bArr, String str) {
        try {
            return ByteString.of(MessageDigest.getInstance("md5").digest(bArr)).hex().equalsIgnoreCase(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public static long c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        long j = 0;
        for (int i = 0; i < l.m(str); i++) {
            int charAt = str.charAt(i) - '0';
            if (charAt < 0 || charAt > 9) {
                return -1L;
            }
            j = (j * 10) + charAt;
        }
        return j;
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            String str2 = com.pushsdk.a.d;
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                str2 = str2 + hexString;
            }
            return str2;
        } catch (Exception e) {
            Logger.e("PinRC.StartupCost", "md5 exception", e);
            return com.pushsdk.a.d;
        }
    }
}
