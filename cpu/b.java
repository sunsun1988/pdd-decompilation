package com.xunmeng.pinduoduo.cpu;

import android.content.Context;
import android.os.Process;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static volatile boolean e;
    private static final boolean f;
    private static boolean g;
    private static List<ThreadConsumption> h;

    static {
        boolean z = false;
        f = (com.aimi.android.common.build.a.f883a || AbTest.instance().isFlowControl("apm_cpu_stat_59700", false) || com.xunmeng.pinduoduo.bridge.a.e() || !com.aimi.android.common.build.a.Y()) ? true : true;
    }

    public static synchronized void a(Context context) {
        boolean z;
        boolean z2;
        synchronized (b.class) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("initPolling abStatCpu:");
                boolean z3 = f;
                sb.append(z3);
                sb.append(" inited:");
                sb.append(e);
                Logger.logI("CpuConsumption", sb.toString(), "0");
                if (z3 && !e) {
                    if (com.aimi.android.common.build.b.i()) {
                        if (!com.aimi.android.common.build.a.f883a && !AbTest.instance().isFlowControl("apm_cpu_native_main_59700", false) && !com.xunmeng.pinduoduo.bridge.a.e()) {
                            z2 = false;
                            g = z2;
                        }
                        z2 = true;
                        g = z2;
                    } else {
                        if (!com.aimi.android.common.build.a.f883a && !AbTest.instance().isFlowControl("apm_cpu_native_other_59700", false) && !com.xunmeng.pinduoduo.bridge.a.e()) {
                            z = false;
                            g = z;
                        }
                        z = true;
                        g = z;
                    }
                    Logger.logI("CpuConsumption", "abNative:" + g, "0");
                    if (g && !Injector.a(context)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073fv", "0");
                        g = false;
                    }
                    com.xunmeng.pinduoduo.threadhelper.e.a();
                    e = true;
                }
            } finally {
            }
        }
    }

    public static void b(Context context) {
        if (!e) {
            a(context);
        }
        if (e) {
            e.a();
        }
    }

    public static Map<String, a> d() {
        List arrayList;
        try {
            if (e) {
                if (g) {
                    arrayList = Injector.b();
                } else {
                    arrayList = new ArrayList();
                }
                Logger.logI("CpuConsumption", "diedThreads: " + arrayList, "0");
                List<ThreadConsumption> i = i();
                Logger.logI("CpuConsumption", "aliveThreads: " + i, "0");
                Map<String, d> b = e.b();
                Logger.logI("CpuConsumption", "tasks: " + b, "0");
                return j(arrayList, i, b);
            }
        } catch (Throwable th) {
            Logger.e("CpuConsumption", "getCpuConsumptions", th);
        }
        return new HashMap();
    }

    private static List<ThreadConsumption> i() {
        ArrayList arrayList = new ArrayList();
        try {
            File[] listFiles = new File("/proc/self/task").listFiles();
            if (listFiles != null && listFiles.length != 0) {
                for (File file : listFiles) {
                    String substring = file.getAbsolutePath().substring(file.getAbsolutePath().lastIndexOf("/") + 1);
                    String c = com.xunmeng.pinduoduo.threadhelper.e.c(m(new File("/proc/" + Process.myPid() + "/task/" + substring + "/comm")));
                    ThreadConsumption threadConsumption = new ThreadConsumption();
                    threadConsumption.consumption = c.b().c(Process.myPid(), Integer.parseInt(substring));
                    threadConsumption.nativeName = c;
                    threadConsumption.nativeTid = Integer.parseInt(substring);
                    arrayList.add(threadConsumption);
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private static Map<String, a> j(List<ThreadConsumption> list, List<ThreadConsumption> list2, Map<String, d> map) {
        HashMap hashMap = new HashMap();
        List<ThreadConsumption> list3 = h;
        if (list3 != null && l.u(list3) != 0) {
            l(k(h, list), hashMap);
        }
        List<ThreadConsumption> list4 = h;
        if (list4 != null && l.u(list4) != 0) {
            l(k(h, list2), hashMap);
        }
        h = list2;
        for (Map.Entry<String, d> entry : map.entrySet()) {
            String key = entry.getKey();
            a aVar = (a) l.h(hashMap, key);
            if (aVar == null) {
                aVar = new a(key);
                l.I(hashMap, key, aVar);
            }
            aVar.e.putAll(entry.getValue().b);
            aVar.b += entry.getValue().c;
            aVar.f.putAll(entry.getValue().e);
            aVar.c += entry.getValue().d;
        }
        Logger.logI("CpuConsumption", "consumptions: " + hashMap, "0");
        return hashMap;
    }

    private static List<ThreadConsumption> k(List<ThreadConsumption> list, List<ThreadConsumption> list2) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ThreadConsumption threadConsumption = (ThreadConsumption) V.next();
            l.I(hashMap, Integer.valueOf(threadConsumption.nativeTid), threadConsumption);
        }
        Iterator V2 = l.V(list2);
        while (V2.hasNext()) {
            ThreadConsumption threadConsumption2 = (ThreadConsumption) V2.next();
            ThreadConsumption threadConsumption3 = (ThreadConsumption) l.h(hashMap, Integer.valueOf(threadConsumption2.nativeTid));
            if (threadConsumption3 == null) {
                arrayList.add(threadConsumption2);
            } else {
                arrayList.add(new ThreadConsumption(threadConsumption2, threadConsumption2.consumption - threadConsumption3.consumption));
            }
        }
        return arrayList;
    }

    private static String m(File file) {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file), 4096);
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e2) {
                            ThrowableExtension.printStackTrace(e2);
                        }
                        return com.pushsdk.a.d;
                    }
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        ThrowableExtension.printStackTrace(e3);
                    }
                    return readLine;
                } catch (IOException e4) {
                    e = e4;
                    bufferedReader = bufferedReader2;
                    Logger.i("CpuConsumption", e);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e5) {
                            ThrowableExtension.printStackTrace(e5);
                        }
                    }
                    return com.pushsdk.a.d;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e6) {
                            ThrowableExtension.printStackTrace(e6);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e7) {
            e = e7;
        }
    }

    private static void l(List<ThreadConsumption> list, Map<String, a> map) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ThreadConsumption threadConsumption = (ThreadConsumption) V.next();
            if (!com.xunmeng.pinduoduo.threadhelper.e.f(threadConsumption.nativeName) && !threadConsumption.nativeName.startsWith("Tool#Pdd-") && !threadConsumption.nativeName.startsWith("Tool#IO-") && threadConsumption.nativeTid != Process.myPid()) {
                String e2 = com.xunmeng.pinduoduo.threadhelper.e.e(threadConsumption.nativeName);
                a aVar = (a) l.h(map, e2);
                if (aVar == null) {
                    aVar = new a(e2);
                    l.I(map, e2, aVar);
                }
                Long l = (Long) l.h(aVar.d, threadConsumption.nativeName);
                if (l == null) {
                    l.I(aVar.d, threadConsumption.nativeName, Long.valueOf(threadConsumption.consumption));
                } else {
                    l.I(aVar.d, threadConsumption.nativeName, Long.valueOf(p.c(l) + threadConsumption.consumption));
                }
                aVar.b += threadConsumption.consumption;
            }
        }
    }

    public static void c() {
        e.c();
    }
}
