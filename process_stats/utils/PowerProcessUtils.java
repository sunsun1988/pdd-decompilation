package com.xunmeng.pinduoduo.process_stats.utils;

import android.app.ActivityManager;
import android.app.PddActivityThread;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PowerProcessUtils {
    private static final String TAG = "PowerIpc.PowerProcessUtils";
    private static final long UPDATE_TIMEOUT = 1500;
    private static List<ProcInfo> sProcInfoCacheList = new ArrayList();
    private static long sUpdateTime;

    public static boolean isProcessAlive(String str) {
        return isProcessAlive(str, -1);
    }

    public static List<ProcInfo> getRunningAppProcesses(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    arrayList.add(new ProcInfo(runningAppProcessInfo.processName, runningAppProcessInfo.pid));
                }
            }
        } catch (Exception e) {
            Logger.e(TAG, e);
        }
        return arrayList;
    }

    public static List<ProcInfo> fastGetRunningAppProcess() {
        if (SystemClock.uptimeMillis() - sUpdateTime > UPDATE_TIMEOUT) {
            synchronized (PowerProcessUtils.class) {
                if (SystemClock.uptimeMillis() - sUpdateTime > UPDATE_TIMEOUT) {
                    sProcInfoCacheList = getRunningAppProcesses(PddActivityThread.getApplication());
                    sUpdateTime = SystemClock.uptimeMillis();
                }
            }
            Logger.logI(TAG, "update proc list " + l.u(sProcInfoCacheList) + " " + sProcInfoCacheList, "0");
        }
        return sProcInfoCacheList;
    }

    public static boolean isProcessAlive(String str, int i) {
        Iterator V = l.V(fastGetRunningAppProcess());
        while (V.hasNext()) {
            ProcInfo procInfo = (ProcInfo) V.next();
            if (i <= 0 || procInfo.pid == i) {
                if (TextUtils.equals(str, procInfo.name)) {
                    return true;
                }
            }
        }
        return false;
    }
}
