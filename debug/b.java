package com.xunmeng.pinduoduo.debug;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static void a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> i;
        if (context == null) {
            Log.i("Pdd.AppDebugUtils", "context is null");
            return;
        }
        ActivityManager activityManager = (ActivityManager) l.P(context, "activity");
        if (activityManager == null || (i = d.i(activityManager)) == null) {
            return;
        }
        Iterator V = l.V(i);
        while (V.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) V.next();
            if (runningAppProcessInfo.uid != Process.myUid()) {
                Log.i("Pdd.AppDebugUtils", h.h("target process uid is: %s, not equal with current process uid: %s, ignore", Integer.valueOf(runningAppProcessInfo.uid), Integer.valueOf(Process.myUid())));
            } else if (runningAppProcessInfo.pid != Process.myPid()) {
                Log.i("Pdd.AppDebugUtils", h.h("kill process pid: %s", Integer.valueOf(runningAppProcessInfo.pid)));
                Process.killProcess(runningAppProcessInfo.pid);
            }
        }
    }
}
