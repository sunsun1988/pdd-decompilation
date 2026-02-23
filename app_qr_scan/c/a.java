package com.xunmeng.pinduoduo.app_qr_scan.c;

import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static HashMap<Integer, String> b;

    static {
        HashMap<Integer, String> hashMap = new HashMap<>();
        b = hashMap;
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, 1, "CODABAR");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 2, "CODE_39");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 3, "CODE_93");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 4, "CODE_128");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 6, "EAN_8");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 7, "EAN_13");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 8, "ITF");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 14, "UPC_A");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 15, "UPC_E");
        com.xunmeng.pinduoduo.aop_defensor.l.K(b, 11, "QR_CODE");
    }

    public static String a(int i) {
        if (b.containsKey(Integer.valueOf(i))) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.L(b, Integer.valueOf(i));
        }
        return null;
    }
}
