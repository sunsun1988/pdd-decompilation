package com.xunmeng.pinduoduo.apm.process_record;

import android.os.Process;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.apm.process_record.ProcessRecord;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a h;
    private long i = -1;
    private int j = -1;
    private Object k = new Object();
    private int l = 0;
    private int m = 0;

    public static a a() {
        if (h == null) {
            synchronized (a.class) {
                if (h == null) {
                    h = new a();
                }
            }
        }
        return h;
    }

    public void d(ExceptionBean exceptionBean, boolean z) {
        if (z) {
            return;
        }
        try {
            int myPid = Process.myPid();
            int i = this.j;
            if (i != -1 && i != myPid) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.ProcessRecord.ProcessInfoAcquireHelper", "process pid change! maybe fork? ignore this crash!");
            } else if (exceptionBean.getPid() != myPid) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.ProcessRecord.ProcessInfoAcquireHelper", "not current process crash!");
            } else {
                synchronized (this.k) {
                    ProcessRecord.ProcessExceptionType processExceptionType = ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_UNKNOWN;
                    if (exceptionBean.getCrashType() == 0) {
                        processExceptionType = ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_NATIVE_CRASH;
                        this.m++;
                    } else if (exceptionBean.getCrashType() == 1) {
                        processExceptionType = ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_JVM_CRASH;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("KEY_EXCEPTION_NAME", exceptionBean.getExceptionName());
                    hashMap.put("KEY_STACK", exceptionBean.getCrashStacks());
                    hashMap.put("KEY_IS_APP_START_BY_USER", String.valueOf(exceptionBean.isAppStartByUser()));
                    hashMap.put("KEY_IS_FOREGROUND", String.valueOf(exceptionBean.isAppForeground()));
                    c.b(new ProcessRecord.ProcessExceptionInfo(processExceptionType, exceptionBean.getCrashTime(), hashMap));
                }
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.ProcessRecord.ProcessInfoAcquireHelper", "onCrashHappen callback error!", th);
        }
    }

    public void f(com.xunmeng.pinduoduo.apm.anr.b bVar, boolean z) {
        if (z) {
            return;
        }
        try {
            int myPid = Process.myPid();
            int i = this.j;
            if (i != -1 && i != myPid) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.ProcessRecord.ProcessInfoAcquireHelper", "process pid change! maybe fork? ignore this ANR!");
            } else if (bVar.K() != myPid) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.ProcessRecord.ProcessInfoAcquireHelper", "not current process anr!");
            } else {
                synchronized (this.k) {
                    this.l++;
                    HashMap hashMap = new HashMap();
                    hashMap.put("KEY_IS_FOREGROUND", String.valueOf(bVar.D()));
                    c.b(new ProcessRecord.ProcessExceptionInfo(ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_ANR, bVar.t(), hashMap));
                }
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.ProcessRecord.ProcessInfoAcquireHelper", "onAnrHappen callback error!", th);
        }
    }

    private a() {
    }

    public void b() {
        this.i = System.currentTimeMillis();
        this.j = Process.myPid();
        PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.process_record.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c.a();
                    c.e();
                } catch (Throwable th) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.ProcessRecord.ProcessInfoAcquireHelper", "onPapmInited callback error!", th);
                }
            }
        });
    }

    public void c() {
        try {
            int myPid = Process.myPid();
            int i = this.j;
            if (i != -1 && i != myPid) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.ProcessRecord.ProcessInfoAcquireHelper", "process pid change! maybe fork? ignore this crash!");
                return;
            }
            synchronized (this.k) {
                int i2 = this.m - 1;
                this.m = i2;
                if (i2 >= 0) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.ProcessRecord.ProcessInfoAcquireHelper", "get detail info before!");
                    return;
                }
                c.b(new ProcessRecord.ProcessExceptionInfo(ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_NATIVE_CRASH, System.currentTimeMillis(), null));
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.ProcessRecord.ProcessInfoAcquireHelper", "onNativeCrashHappen fast callback error!", th);
        }
    }

    public void e() {
        try {
            int myPid = Process.myPid();
            int i = this.j;
            if (i != -1 && i != myPid) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.ProcessRecord.ProcessInfoAcquireHelper", "process pid change! maybe fork? ignore this ANR!");
                return;
            }
            synchronized (this.k) {
                int i2 = this.l - 1;
                this.l = i2;
                if (i2 >= 0) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.ProcessRecord.ProcessInfoAcquireHelper", "get detail info before!");
                    return;
                }
                c.b(new ProcessRecord.ProcessExceptionInfo(ProcessRecord.ProcessExceptionType.PROCESS_EXCEPTION_TYPE_ANR, System.currentTimeMillis(), null));
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.ProcessRecord.ProcessInfoAcquireHelper", "onAnrHappen fast callback error!", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long g() {
        return this.i;
    }
}
