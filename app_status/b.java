package com.xunmeng.pinduoduo.app_status;

import android.os.Build;
import android.os.PowerManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static boolean a() {
        PowerManager powerManager = (PowerManager) l.P(NewBaseApplication.getContext(), "power");
        if (Build.VERSION.SDK_INT >= 20) {
            try {
                return powerManager.isInteractive();
            } catch (Exception e) {
                Logger.e("AppStatusApiWrapper", e);
                return false;
            }
        }
        return powerManager.isScreenOn();
    }
}
