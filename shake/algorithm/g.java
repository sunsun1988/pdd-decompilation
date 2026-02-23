package com.xunmeng.pinduoduo.shake.algorithm;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.shake.algorithm.h;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static h a(h.a aVar, String str) {
        char c;
        switch (l.i(str)) {
            case -2001639899:
                if (l.R(str, "GRAVITY_SHAKE_ALGORITHM")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1820256057:
                if (l.R(str, "PDD_SHAKE_ALGORITHM")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -376782729:
                if (l.R(str, "ACCELERATION_SHAKE_ALGORITHM")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1008979220:
                if (l.R(str, "PDD_SHAKE_ALGORITHM_V2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1692124775:
                if (l.R(str, "SELF_OPTIMIZE_SHAKE_ALGORITHM")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            return new d(aVar);
                        }
                        return new e(aVar);
                    }
                    return new a(aVar);
                }
                return new b(aVar);
            }
            return new d(aVar);
        }
        return new c(aVar);
    }
}
