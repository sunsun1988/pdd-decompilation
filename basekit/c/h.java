package com.xunmeng.pinduoduo.basekit.c;

import android.app.Activity;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    public static boolean a(Activity activity) {
        boolean z;
        String configuration = activity.getResources().getConfiguration().toString();
        if (!TextUtils.isEmpty(configuration) && configuration.contains("miui-magic-windows")) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI("Pdd.XiaoMiMultiWindowCompat", "isXmMagicWindow:" + z, "0");
        return z;
    }
}
