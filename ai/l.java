package com.xunmeng.pinduoduo.ai;

import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {
    public static String a(String str) {
        String path = r.a(str).getPath();
        if (path != null && path.startsWith("/")) {
            return com.xunmeng.pinduoduo.aop_defensor.i.a(path, 1);
        }
        return path;
    }
}
