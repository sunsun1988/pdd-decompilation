package com.xunmeng.pinduoduo.apm.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private int h;
    private int i = -1;
    private int j = -1;
    private List<a> k = new ArrayList();
    private b l;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class a {
        private String b;
        private String c;
        private long d = -1;

        public long a() {
            String a2 = i.a(this.c);
            if (TextUtils.isEmpty(this.b)) {
                Logger.logE("CPUCore", "curIdleTimeStr is empty, idleStateTimePath:" + this.c, "0");
                return this.d;
            }
            long a3 = com.xunmeng.pinduoduo.apm.common.c.b.a(a2);
            if (a3 == this.d) {
                Logger.logW("CPUCore", "curIdleTime == lastIdleTime: " + a3 + ", idleStateTimePath:" + this.c, "0");
            }
            this.d = a3;
            return a3;
        }

        public a(String str) {
            this.c = str + "/time";
            String a2 = i.a(str + "/name");
            this.b = a2;
            TextUtils.isEmpty(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class b {
        private String b;

        public long a() {
            long j;
            Exception e;
            BufferedReader bufferedReader = null;
            try {
                try {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.b));
                        j = 0;
                        while (true) {
                            try {
                                String readLine = bufferedReader2.readLine();
                                if (readLine == null) {
                                    break;
                                } else if (!TextUtils.isEmpty(readLine)) {
                                    String[] split = readLine.split("\\s+");
                                    if (split.length < 2) {
                                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071Vu\u0005\u0007%s", "0", readLine);
                                    } else {
                                        Long valueOf = Long.valueOf(com.xunmeng.pinduoduo.apm.common.c.b.a(split[0]));
                                        Long valueOf2 = Long.valueOf(com.xunmeng.pinduoduo.apm.common.c.b.a(split[1]));
                                        if (valueOf.longValue() != 0 && valueOf2.longValue() != 0) {
                                            j += valueOf2.longValue() * 10 * 1000;
                                        }
                                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071Vw\u0005\u0007%s\u0005\u0007%s", "0", valueOf, valueOf2);
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                bufferedReader = bufferedReader2;
                                Logger.logE("CPUCore", "totalTime timeInStatePath: " + this.b + ", exception, e:" + e, "0");
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return j;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                throw th;
                            }
                        }
                        bufferedReader2.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    j = 0;
                    e = e3;
                }
            } catch (IOException unused2) {
            }
            return j;
        }

        public b(String str) {
            this.b = str;
        }
    }

    public int a() {
        String str = "/sys/devices/system/cpu/cpu" + this.h + "/cpuidle";
        File file = new File(str);
        if (!file.isDirectory()) {
            Logger.logE("CPUCore", "cpuIdleDir invalid, cpuIdlePath:" + str, "0");
            return -1;
        }
        File[] listFiles = file.listFiles(new FileFilter() { // from class: com.xunmeng.pinduoduo.apm.c.c.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.getName().startsWith("state");
            }
        });
        if (listFiles != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                this.k.add(new a(file2.getAbsolutePath()));
            }
            this.l = new b("/sys/devices/system/cpu/cpu" + this.h + "/cpufreq/stats/time_in_state");
            this.i = com.xunmeng.pinduoduo.apm.common.c.a.a(i.a("/sys/devices/system/cpu/cpu" + this.h + "/cpufreq/cpuinfo_min_freq"));
            this.j = com.xunmeng.pinduoduo.apm.common.c.a.a(i.a("/sys/devices/system/cpu/cpu" + this.h + "/cpufreq/cpuinfo_max_freq"));
            return 0;
        }
        Logger.logE("CPUCore", "listFiles invalid, cpuIdlePath:" + str, "0");
        return -2;
    }

    public int e() {
        return (int) i.b("/sys/devices/system/cpu/cpu" + this.h + "/cpufreq/scaling_cur_freq");
    }

    public long f() {
        Iterator V = l.V(this.k);
        long j = 0;
        while (V.hasNext()) {
            long a2 = ((a) V.next()).a();
            if (a2 > 0) {
                j += a2;
            }
        }
        return j;
    }

    public long g() {
        b bVar = this.l;
        if (bVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071W0", "0");
            return 0L;
        }
        return bVar.a();
    }

    public c(int i) {
        this.h = -1;
        this.h = i;
    }

    public f b(long j) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - j > 3) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Vv\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(currentTimeMillis), Long.valueOf(j));
        }
        f fVar = new f();
        fVar.f6501a = this.h;
        fVar.c = c() / 1000;
        fVar.d = d() / 1000;
        fVar.b = e() / 1000;
        fVar.e = j;
        fVar.f = g();
        fVar.g = f();
        return fVar;
    }

    public int c() {
        return this.i;
    }

    public int d() {
        return this.j;
    }
}
