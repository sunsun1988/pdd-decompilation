package com.xunmeng.pinduoduo.app;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ProcessNameUtil {
    private static String CURRENT_PROCESS_NAME;
    private static String PROCESS_NAME;

    public static String currentProcessName() {
        if (!TextUtils.isEmpty(CURRENT_PROCESS_NAME)) {
            return CURRENT_PROCESS_NAME;
        }
        String str = null;
        try {
            str = ActivityThread.currentActivityThread().getProcessName();
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
        if (TextUtils.isEmpty(str)) {
            str = currentProcessNameHighApi();
        }
        if (TextUtils.isEmpty(str)) {
            try {
                int myPid = Process.myPid();
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) ActivityThread.currentApplication().getSystemService("activity")).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        str = runningAppProcessInfo.processName;
                        String a2 = l.a(str);
                        CURRENT_PROCESS_NAME = a2;
                        return a2;
                    }
                }
            } catch (Throwable th2) {
                ThrowableExtension.printStackTrace(th2);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = getProcessName();
        }
        String a3 = l.a(str);
        CURRENT_PROCESS_NAME = a3;
        return a3;
    }

    private static String currentProcessNameHighApi() {
        if (Build.VERSION.SDK_INT > 17) {
            try {
                return ActivityThread.currentProcessName();
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
                return null;
            }
        }
        return null;
    }

    @Deprecated
    private static String getProcessName() {
        BufferedReader bufferedReader;
        Throwable th;
        if (!TextUtils.isEmpty(PROCESS_NAME)) {
            return PROCESS_NAME;
        }
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.getDefault(), "/proc/%d/cmdline", Integer.valueOf(Process.myPid()))));
            } catch (Throwable th2) {
                bufferedReader = null;
                th = th2;
            }
        } catch (Throwable th3) {
            ThrowableExtension.printStackTrace(th3);
        }
        try {
            PROCESS_NAME = bufferedReader.readLine().trim().intern();
            bufferedReader.close();
        } catch (Throwable th4) {
            th = th4;
            try {
                ThrowableExtension.printStackTrace(th);
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return PROCESS_NAME;
            } catch (Throwable th5) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th6) {
                        ThrowableExtension.printStackTrace(th6);
                    }
                }
                throw th5;
            }
        }
        return PROCESS_NAME;
    }
}
