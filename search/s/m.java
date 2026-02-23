package com.xunmeng.pinduoduo.search.s;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    public static boolean a(int i, int i2) {
        boolean b = b(i2);
        if (b || i2 == 29989) {
            PLog.logE("RiskControlUtils", ImString.format(R.string.app_search_suspect_hit_risk_control_hint, Integer.valueOf(i), Integer.valueOf(i2)), "0");
        }
        return b;
    }

    private static boolean b(int i) {
        if (i != 54001 && i != 40001) {
            return false;
        }
        return true;
    }
}
