package com.xunmeng.pinduoduo.lego.dependency;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class k {
    public static int a(Object obj) {
        if (obj instanceof String) {
            return com.xunmeng.pinduoduo.aop_defensor.h.c((String) obj);
        }
        if (obj instanceof Integer) {
            return p.b((Integer) obj);
        }
        return 0;
    }
}
