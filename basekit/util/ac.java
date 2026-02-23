package com.xunmeng.pinduoduo.basekit.util;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ac {
    private static List<Integer> b;

    public static String a(List<String> list) {
        if (b == null) {
            b = a.c("ZUI");
        }
        return a.g(b, list, com.pushsdk.a.d, true);
    }
}
