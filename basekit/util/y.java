package com.xunmeng.pinduoduo.basekit.util;

import java.util.List;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public class y {
    private static List<Integer> b;

    public static String a(List<String> list) {
        if (b == null) {
            b = a.c("EMUI");
        }
        return a.g(b, list, "com.vmall.client", false);
    }
}
