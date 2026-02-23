package com.xunmeng.pinduoduo.apm.crash.processexit;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.b.e;
import com.xunmeng.pinduoduo.apm.common.c;
import com.xunmeng.pinduoduo.apm.common.protocol.EventType;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.apm.common.utils.m;
import com.xunmeng.pinduoduo.apm.crash.core.h;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.apm.crash.processexit.a;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ProcessExitMonitor {
    static final String EXIT_ANR = "exit_anr";
    static final String EXIT_CRASH = "exit_crash";
    static final String EXIT_CRASH_NATIVE = "exit_crash_native";
    static final String EXIT_DEPENDENCY_DIED = "exit_dependency_died";
    static final String EXIT_EXCESSIVE_RESOURCE_USAGE = "exit_excessive_resource_usage";
    static final String EXIT_FREEZER = "exit_freezer";
    static final String EXIT_INITIALIZATION_FAILURE = "exit_initialization_failure";
    static final String EXIT_LOW_MEMORY = "exit_low_memory";
    static final String EXIT_OTHER = "exit_other";
    static final String EXIT_PERMISSION_CHANGE = "exit_permission_change";
    static final String EXIT_SELF = "exit_self";
    static final String EXIT_SIGNALED = "exit_signaled";
    static final String EXIT_UNKNOWN = "exit_unknown";
    static final String KEY_PID = "cache_pid";
    static final String KEY_PROCESS_STATE = "cache_process_state";
    static final String TAG = "Papm.ApplicationExitInfo";
    private static volatile ProcessExitMonitor instance;
    private int hasCarryExitInfoPid;
    private final ExceptionBean exceptionBean = new ExceptionBean();
    private final ExceptionBean cacheExceptionBean = (ExceptionBean) g.d(l.Q(c.h().x(), KEY_PROCESS_STATE, null), ExceptionBean.class);
    private final int cachePid = c.h().x().getInt(KEY_PID, 0);

    private ExceptionBean getCacheExceptionBean(int i) {
        ExceptionBean exceptionBean = this.cacheExceptionBean;
        if (exceptionBean == null) {
            com.xunmeng.pinduoduo.apm.common.b.d(TAG, "cacheExceptionBean is null");
            return null;
        }
        int i2 = this.cachePid;
        if (i2 != i) {
            com.xunmeng.pinduoduo.apm.common.b.f(TAG, "cache pid:%d, exit pid:%d, not match, return", Integer.valueOf(i2), Integer.valueOf(i));
            return null;
        }
        return exceptionBean;
    }

    private Map<String, String> getExitInfoMap(ApplicationExitInfo applicationExitInfo) {
        String sb;
        String str;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "applicationExitInfo", applicationExitInfo.toString());
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                if (applicationExitInfo.getReason() == 5) {
                    str = m.a(traceInputStream);
                } else {
                    if (applicationExitInfo.getReason() == 6) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(traceInputStream));
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            } else if (readLine.contains("ABI:")) {
                                for (int i = 0; i < 50; i++) {
                                    sb2.append(bufferedReader.readLine());
                                    sb2.append("\n");
                                }
                            }
                        }
                        sb = sb2.toString();
                        bufferedReader.close();
                    } else {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(traceInputStream));
                        StringBuilder sb3 = new StringBuilder();
                        while (true) {
                            String readLine2 = bufferedReader2.readLine();
                            if (readLine2 == null) {
                                break;
                            }
                            sb3.append(readLine2);
                            sb3.append("\n");
                        }
                        sb = sb3.toString();
                        bufferedReader2.close();
                    }
                    str = sb;
                }
                if (str != null) {
                    hashMap.put("traceInputStream", str);
                }
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.i(TAG, "read traceInputStream throw " + th);
        }
        return hashMap;
    }

    public static ProcessExitMonitor instance() {
        if (instance != null) {
            return instance;
        }
        synchronized (ProcessExitMonitor.class) {
            if (instance != null) {
                return instance;
            }
            instance = new ProcessExitMonitor();
            return instance;
        }
    }

    private void logProcessExitDependencyDied(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_DEPENDENCY_DIED, applicationExitInfo)), EXIT_DEPENDENCY_DIED, applicationExitInfo);
    }

    private void logProcessExitExcessiveResourceUsage(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_EXCESSIVE_RESOURCE_USAGE, applicationExitInfo)), EXIT_EXCESSIVE_RESOURCE_USAGE, applicationExitInfo);
    }

    private void logProcessExitFreezer(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_FREEZER, applicationExitInfo)), EXIT_FREEZER, applicationExitInfo);
    }

    private void logProcessExitInitializationFailure(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_INITIALIZATION_FAILURE, applicationExitInfo)), EXIT_INITIALIZATION_FAILURE, applicationExitInfo);
    }

    private void logProcessExitLowMemory(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_LOW_MEMORY, applicationExitInfo)), EXIT_LOW_MEMORY, applicationExitInfo);
    }

    private void logProcessExitOther(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_OTHER, applicationExitInfo)), EXIT_OTHER, applicationExitInfo);
    }

    private void logProcessExitPermissionChange(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_PERMISSION_CHANGE, applicationExitInfo)), EXIT_PERMISSION_CHANGE, applicationExitInfo);
    }

    private void logProcessExitSelf(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_SELF, applicationExitInfo)), EXIT_SELF, applicationExitInfo);
    }

    private void logProcessExitSignaled(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable(getThrowableMessage(EXIT_SIGNALED, applicationExitInfo)), EXIT_SIGNALED, applicationExitInfo);
    }

    private void logProcessExitUnknown(ApplicationExitInfo applicationExitInfo) {
        logProcessExit(new Throwable("exit_unknown: " + applicationExitInfo), EXIT_UNKNOWN, applicationExitInfo);
    }

    public ApplicationExitInfo getApplicationExitInfo(int i) {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        try {
            Application n = c.h().n();
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) n.getSystemService("activity")).getHistoricalProcessExitReasons(n.getPackageName(), i, 1);
            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                return historicalProcessExitReasons.get(0);
            }
            return null;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j(TAG, "getApplicationExitInfo error!", th);
            return null;
        }
    }

    public Map<String, String> getCacheProcessExitInfo(int i) {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        try {
            Application n = c.h().n();
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) n.getSystemService("activity")).getHistoricalProcessExitReasons(n.getPackageName(), i, 1);
            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                this.hasCarryExitInfoPid = i;
                return getExitInfoMap(historicalProcessExitReasons.get(0));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public Map<String, String> getCacheProcessExitInfo(ApplicationExitInfo applicationExitInfo) {
        if (Build.VERSION.SDK_INT >= 30 && applicationExitInfo != null) {
            try {
                this.hasCarryExitInfoPid = applicationExitInfo.getPid();
                return getExitInfoMap(applicationExitInfo);
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.j(TAG, "getCacheProcessExitInfo error!", th);
            }
        }
        return null;
    }

    public void onProcessExitHappen(ApplicationExitInfo applicationExitInfo) {
        String str;
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        int reason = applicationExitInfo.getReason();
        String applicationExitInfo2 = applicationExitInfo.toString();
        a D = com.xunmeng.pinduoduo.apm.crash.core.a.l().p().D();
        if (D != null) {
            if (D.f6599a != null) {
                Iterator V = l.V(D.f6599a);
                while (V.hasNext()) {
                    if (applicationExitInfo2.contains((String) V.next())) {
                        com.xunmeng.pinduoduo.apm.common.b.d(TAG, "ignore upload processExit, description:" + applicationExitInfo2);
                        return;
                    }
                }
            }
            if (D.b != null && (str = (String) l.h(D.b, String.valueOf(reason))) != null && !AbTest.isTrue(str, false) && applicationExitInfo.getImportance() != 100) {
                com.xunmeng.pinduoduo.apm.common.b.d(TAG, "ignore upload processExit, reason:" + reason);
                return;
            }
        }
        if (reason == 6) {
            logProcessExitAnr(applicationExitInfo);
        } else if (reason == 4) {
            logProcessExitCrash(applicationExitInfo);
        } else if (reason == 5) {
            logProcessExitCrashNative(applicationExitInfo);
        } else if (reason == 12) {
            logProcessExitDependencyDied(applicationExitInfo);
        } else if (reason == 9) {
            logProcessExitExcessiveResourceUsage(applicationExitInfo);
        } else if (reason == 1) {
            logProcessExitSelf(applicationExitInfo);
        } else if (reason == 14) {
            logProcessExitFreezer(applicationExitInfo);
        } else if (reason == 7) {
            logProcessExitInitializationFailure(applicationExitInfo);
        } else if (reason == 3) {
            logProcessExitLowMemory(applicationExitInfo);
        } else if (reason == 13) {
            logProcessExitOther(applicationExitInfo);
        } else if (reason == 8) {
            logProcessExitPermissionChange(applicationExitInfo);
        } else if (reason == 2) {
            logProcessExitSignaled(applicationExitInfo);
        } else if (reason == 0) {
            logProcessExitUnknown(applicationExitInfo);
        }
    }

    public void saveCurrentProcessState() {
        Map<String, String> A;
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.apm.crash.core.a.l().o() && (A = com.xunmeng.pinduoduo.apm.crash.core.a.l().p().A(3)) != null && !A.isEmpty()) {
            hashMap.putAll(A);
        }
        Map<String, String> l = c.h().l();
        if (l != null && !l.isEmpty()) {
            hashMap.putAll(l);
        }
        Map<String, String> r = c.h().o().r();
        if (!r.isEmpty()) {
            hashMap.putAll(r);
        }
        this.exceptionBean.setId(UUID.randomUUID().toString().replace("-", com.pushsdk.a.d));
        this.exceptionBean.setCrashType(1);
        this.exceptionBean.setCrashProcessName(c.h().p());
        this.exceptionBean.setAppStartByUser(c.h().o().w());
        this.exceptionBean.setUserActionSign(c.h().A());
        this.exceptionBean.setAppVersion(c.h().o().b());
        this.exceptionBean.setDetailVersionCode(c.h().o().c());
        this.exceptionBean.setInternalNo(com.xunmeng.pinduoduo.apm.common.protocol.a.a().e());
        this.exceptionBean.setTotalMemory((float) com.xunmeng.pinduoduo.apm.common.utils.c.f(c.h().n()));
        this.exceptionBean.setExtraInfo(hashMap);
        this.exceptionBean.setChannel(c.h().o().e());
        this.exceptionBean.setSubType(c.h().o().f());
        SharedPreferences.Editor edit = c.h().x().edit();
        edit.putString(KEY_PROCESS_STATE, g.f(this.exceptionBean));
        edit.putInt(KEY_PID, Process.myPid());
        edit.apply();
        com.xunmeng.pinduoduo.apm.common.b.d(TAG, "save current process state");
    }

    private ProcessExitMonitor() {
    }

    private boolean checkUpdateExitInfo2Server(ApplicationExitInfo applicationExitInfo) {
        EventType eventType;
        if (applicationExitInfo.getPid() == this.hasCarryExitInfoPid) {
            return true;
        }
        int i = -1;
        String str = null;
        if (applicationExitInfo.getReason() == 6) {
            com.xunmeng.pinduoduo.apm.anr.a L = com.xunmeng.pinduoduo.apm.crash.core.a.l().L();
            if (L != null) {
                i = L.l;
                str = L.m;
                eventType = EventType.ANR;
            }
            eventType = null;
        } else {
            ExceptionBean M = com.xunmeng.pinduoduo.apm.crash.core.a.l().M();
            if (M != null) {
                i = M.getPid();
                str = M.getId();
                eventType = EventType.CRASH;
            }
            eventType = null;
        }
        com.xunmeng.pinduoduo.apm.common.b.f(TAG, "checkUpdateExitInfo2Server, lastCrashId:%s, exitPid:%s, crashId:%s", Integer.valueOf(i), Integer.valueOf(applicationExitInfo.getPid()), str);
        if (str != null && i == applicationExitInfo.getPid()) {
            com.xunmeng.pinduoduo.apm.common.d.b.e(str, eventType, getExitInfoMap(applicationExitInfo));
            return true;
        }
        return false;
    }

    private String getThrowableMessage(String str, ApplicationExitInfo applicationExitInfo) {
        String str2;
        String applicationExitInfo2 = applicationExitInfo.toString();
        int indexOf = applicationExitInfo2.indexOf("subreason=");
        String str3 = null;
        if (indexOf != -1) {
            str2 = i.b(applicationExitInfo2, indexOf, applicationExitInfo2.indexOf(")", indexOf) + 1);
        } else {
            str2 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ApplicationExitInfo(");
        sb.append("reason=");
        sb.append(applicationExitInfo.getReason());
        sb.append("(");
        sb.append(str);
        sb.append(")");
        if (str2 != null) {
            sb.append(" ");
            sb.append(str2);
        }
        sb.append(" importance=");
        sb.append(applicationExitInfo.getImportance());
        sb.append(" description=");
        sb.append(applicationExitInfo.getDescription());
        sb.append(" status=");
        sb.append(applicationExitInfo.getStatus());
        sb.append(")");
        a D = com.xunmeng.pinduoduo.apm.crash.core.a.l().p().D();
        if (D != null && D.c != null) {
            Iterator V = l.V(D.c);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                a.C0366a c0366a = (a.C0366a) V.next();
                if (c0366a.f6600a != null && Pattern.compile(c0366a.f6600a).matcher(applicationExitInfo2).matches()) {
                    str3 = c0366a.b;
                    break;
                }
            }
            if (str3 != null) {
                sb.append(" tag=");
                sb.append(str3);
            }
        }
        return sb.toString();
    }

    private void logProcessExit(ExceptionBean exceptionBean, String str, final ApplicationExitInfo applicationExitInfo) {
        boolean z;
        Map<String, String> extraInfo = exceptionBean.getExtraInfo();
        if (extraInfo == null) {
            extraInfo = new HashMap<>();
        }
        extraInfo.putAll(getExitInfoMap(applicationExitInfo));
        l.I(extraInfo, "stackMd5", com.xunmeng.pinduoduo.apm.common.utils.b.e(exceptionBean.getCrashStacks()));
        Map<String, String> i = com.xunmeng.pinduoduo.apm.crash.core.b.i(String.valueOf(applicationExitInfo.getPid()));
        if (i != null) {
            extraInfo.putAll(i);
        }
        exceptionBean.setExtraInfo(extraInfo);
        exceptionBean.setCrashTime(applicationExitInfo.getTimestamp());
        if (applicationExitInfo.getImportance() == 100) {
            z = true;
        } else {
            z = false;
        }
        exceptionBean.setAppForeground(z);
        exceptionBean.setUserId(c.h().o().k());
        exceptionBean.setThreadBases(com.xunmeng.pinduoduo.apm.crash.core.c.g(exceptionBean.getCrashStacks(), exceptionBean.getCrashThreadId(), exceptionBean.getCrashThreadName()));
        JSONObject k = com.xunmeng.pinduoduo.apm.crash.core.c.k(str, exceptionBean);
        if (k == null) {
            com.xunmeng.pinduoduo.apm.common.b.d(TAG, "logProcessExit but java Crash is null, return.");
            return;
        }
        final String c = h.c(k, com.xunmeng.pinduoduo.apm.crash.core.a.R());
        com.xunmeng.pinduoduo.apm.common.d.b.b(k, new e() { // from class: com.xunmeng.pinduoduo.apm.crash.processexit.ProcessExitMonitor.1
            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void g(int i2, String str2) {
                com.xunmeng.pinduoduo.apm.common.b.f(ProcessExitMonitor.TAG, "upload process exit failed, errorCode:%d, error:%s, applicationExitInfo:%s, ", Integer.valueOf(i2), str2, applicationExitInfo);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void f() {
                com.xunmeng.pinduoduo.apm.common.b.d(ProcessExitMonitor.TAG, "upload process exit success:" + applicationExitInfo);
                new File(c).delete();
            }
        }, c.h().o().g());
    }

    private void logProcessExit(Throwable th, String str, ApplicationExitInfo applicationExitInfo) {
        ExceptionBean cacheExceptionBean = getCacheExceptionBean(applicationExitInfo.getPid());
        if (cacheExceptionBean == null) {
            return;
        }
        String l = com.xunmeng.pinduoduo.apm.crash.core.c.l(th);
        cacheExceptionBean.setExceptionName(th.getClass().getName());
        cacheExceptionBean.setExceptionInfo(l.r(th));
        cacheExceptionBean.setCrashStacks(l);
        cacheExceptionBean.setCrashThreadName(Thread.currentThread().getName());
        cacheExceptionBean.setCrashThreadId(Thread.currentThread().getId());
        logProcessExit(cacheExceptionBean, str, applicationExitInfo);
    }

    private void logProcessExitAnr(ApplicationExitInfo applicationExitInfo) {
        if (checkUpdateExitInfo2Server(applicationExitInfo)) {
            return;
        }
        logProcessExit(new Throwable(getThrowableMessage(EXIT_ANR, applicationExitInfo)), EXIT_ANR, applicationExitInfo);
    }

    private void logProcessExitCrash(ApplicationExitInfo applicationExitInfo) {
        if (checkUpdateExitInfo2Server(applicationExitInfo)) {
            return;
        }
        logProcessExit(new Throwable(getThrowableMessage(EXIT_CRASH, applicationExitInfo)), EXIT_CRASH, applicationExitInfo);
    }

    private void logProcessExitCrashNative(ApplicationExitInfo applicationExitInfo) {
        if (checkUpdateExitInfo2Server(applicationExitInfo)) {
            return;
        }
        logProcessExit(new Throwable(getThrowableMessage(EXIT_CRASH_NATIVE, applicationExitInfo)), EXIT_CRASH_NATIVE, applicationExitInfo);
    }
}
