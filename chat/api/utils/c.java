package com.xunmeng.pinduoduo.chat.api.utils;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.security.MessageDigest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static String a(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return b(str.getBytes());
    }

    public static String b(byte[] bArr) {
        byte[] bArr2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr);
            bArr2 = messageDigest.digest();
        } catch (Exception e) {
            PLog.logE("SHA1Util", Log.getStackTraceString(e), "0");
            bArr2 = null;
        }
        return c(bArr2);
    }

    public static String c(byte[] bArr) {
        String str = com.pushsdk.a.d;
        if (bArr != null) {
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (l.m(hexString) == 1) {
                    str = str + "0" + hexString;
                } else {
                    str = str + hexString;
                }
            }
        }
        return str;
    }
}
