package com.xunmeng.pinduoduo.patch;

import android.content.Context;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(Context context) {
        g.a(context);
        if (AbTest.instance().isFlowControl("ab_upgrade_quick_down_patch_6580", false)) {
            try {
                e.a();
            } catch (Throwable th) {
                Logger.e("PatchExtManager", th);
                e.b(th);
            }
        }
    }
}
