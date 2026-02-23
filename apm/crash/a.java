package com.xunmeng.pinduoduo.apm.crash;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.b;
import com.xunmeng.pinduoduo.apm.common.c;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.crash.processexit.ProcessExitMonitor;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static boolean a() {
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return false;
    }

    public static void b() {
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        SharedPreferences x = c.h().x();
        Application n = c.h().n();
        int i = x.getInt("last_process_pid", 0);
        b.d("Papm.ApplicationExitInfo", "last process pid: " + i);
        x.edit().putInt("last_process_pid", Process.myPid()).commit();
        if (com.xunmeng.pinduoduo.apm.crash.core.a.l().p().C() && c.h().u()) {
            ProcessExitMonitor.instance().saveCurrentProcessState();
        }
        if (i == 0) {
            return;
        }
        List<ApplicationExitInfo> list = null;
        try {
            list = ((ActivityManager) n.getSystemService("activity")).getHistoricalProcessExitReasons(n.getPackageName(), i, 1);
        } catch (Throwable unused) {
        }
        if (list != null && !list.isEmpty()) {
            final ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) l.y(list, 0);
            if (applicationExitInfo == null) {
                b.d("Papm.ApplicationExitInfo", "applicationExitInfo is null.");
                return;
            }
            try {
                com.xunmeng.pinduoduo.apm.crash.processexit.b.a().b(applicationExitInfo);
            } catch (Exception e) {
                b.h("Papm.ApplicationExitInfo", "ExceptionExitReasonProcessor checkProcessExitReason error!", e);
            }
            try {
                com.xunmeng.pinduoduo.apm.crash.core.a.l().p().E(applicationExitInfo);
            } catch (Exception e2) {
                b.h("Papm.ApplicationExitInfo", "onFindLastProcessExitInfo callback error!", e2);
            }
            b.d("Papm.ApplicationExitInfo", "applicationExitInfo:\n" + applicationExitInfo.toString());
            long j = x.getLong("process_exit_info_report_time", 0L);
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - j < 120000) {
                b.d("Papm.ApplicationExitInfo", "process exit too frequent, return");
                return;
            } else if (applicationExitInfo.getReason() == 10) {
                b.d("Papm.ApplicationExitInfo", "reason user requested, return");
                return;
            } else if (!c.h().u()) {
                b.d("Papm.ApplicationExitInfo", "not main thread, not upload, return");
                return;
            } else {
                String description = applicationExitInfo.getDescription();
                if (!TextUtils.isEmpty(description) && description.startsWith("scheduleCrash for") && description.endsWith("failed")) {
                    b.d("Papm.ApplicationExitInfo", "scheduleCrash for xxx failed., return");
                    return;
                }
                x.edit().putLong("process_exit_info_report_time", currentTimeMillis).apply();
                final LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.put("processName", com.xunmeng.pinduoduo.apm.common.utils.b.d());
                linkedHashMap.put("reason", String.valueOf(applicationExitInfo.getReason()));
                linkedHashMap.put("status", String.valueOf(applicationExitInfo.getStatus()));
                linkedHashMap.put("importance", String.valueOf(applicationExitInfo.getImportance()));
                linkedHashMap.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
                final LinkedHashMap<String, String> linkedHashMap2 = new LinkedHashMap<>();
                linkedHashMap2.put("description", applicationExitInfo.getDescription());
                linkedHashMap2.put("timeStamp", String.valueOf(applicationExitInfo.getTimestamp()));
                linkedHashMap2.put("detailInfo", applicationExitInfo.toString());
                linkedHashMap2.put("brand", com.xunmeng.pinduoduo.apm.common.utils.b.p());
                PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.crash.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.xunmeng.pinduoduo.apm.crash.core.a.l().p().v(70058, linkedHashMap, linkedHashMap2);
                            if (com.xunmeng.pinduoduo.apm.crash.core.a.l().p().C() && c.h().u()) {
                                ProcessExitMonitor.instance().onProcessExitHappen(applicationExitInfo);
                            }
                        } catch (Throwable th) {
                            b.e("Papm.ApplicationExitInfo", "ApplicationExitInfo error.", th);
                        }
                    }
                });
                com.xunmeng.pinduoduo.apm.crash.core.a.l().p().B(linkedHashMap, linkedHashMap2);
                return;
            }
        }
        b.d("Papm.ApplicationExitInfo", "applicationExitInfo is not exit.");
    }
}
