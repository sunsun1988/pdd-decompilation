package com.xunmeng.pinduoduo.activity.a.a;

import android.app.Activity;
import android.os.Build;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends a {
    public void b(Activity activity) {
        if (activity != null && Build.VERSION.SDK_INT >= 31) {
            if (RomOsUtil.d() || RomOsUtil.c()) {
                a(activity, c.a());
                a(activity, c.b());
            }
        }
    }
}
