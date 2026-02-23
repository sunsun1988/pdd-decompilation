package com.xunmeng.pinduoduo.goods.aa;

import android.os.Build;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static boolean a() {
        if (!NewAppConfig.e() && Build.VERSION.SDK_INT >= 21) {
            return true;
        }
        return false;
    }
}
