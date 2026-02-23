package com.xunmeng.pinduoduo.image_search.h;

import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Map<Integer, byte[]> d;

    public static byte[] a(int i, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073IV\u0005\u0007%s\u0005\u0007%f", "0", str, Float.valueOf(i / 1024.0f));
        return new byte[i];
    }

    public static synchronized byte[] b(int i, String str) {
        byte[] bArr;
        synchronized (a.class) {
            if (d == null) {
                d = new HashMap();
                Logger.logI("ImageSearch.AllocMonitor", "newBytesByPool sBytesPool: " + d, "0");
            }
            bArr = (byte[]) com.xunmeng.pinduoduo.aop_defensor.l.h(d, Integer.valueOf(i));
            if (bArr == null) {
                bArr = new byte[i];
                Logger.logI("ImageSearch.AllocMonitor", "newBytesByPool len: " + i, "0");
                if (com.xunmeng.pinduoduo.aop_defensor.l.M(d) > 4) {
                    d.clear();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(d, Integer.valueOf(i), bArr);
            }
        }
        return bArr;
    }

    public static synchronized void c() {
        synchronized (a.class) {
            if (d != null) {
                Logger.logI("ImageSearch.AllocMonitor", "cleanBytesPool sBytesPool: " + d, "0");
                d.clear();
                d = null;
            }
        }
    }
}
