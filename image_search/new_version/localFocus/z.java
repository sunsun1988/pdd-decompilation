package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import android.os.Build;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z {
    public static boolean a() {
        if (AbTest.instance().isFlowControl("image_search_force_simple_local_focus_60900", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073K3", "0");
            return true;
        } else if (Build.VERSION.SDK_INT >= 26) {
            return false;
        } else {
            return true;
        }
    }
}
