package com.xunmeng.pinduoduo.app_lego;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static float a(Object obj) {
        if (obj != null && (obj instanceof Number)) {
            return ((Number) obj).floatValue();
        }
        return 0.0f;
    }

    public static boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() >= 1;
        } else if (obj instanceof Boolean) {
            return p.g((Boolean) obj);
        } else {
            return false;
        }
    }
}
