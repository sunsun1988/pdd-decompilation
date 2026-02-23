package com.xunmeng.pinduoduo.rocket.biz;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.rocket.biz.b;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f19984a = com.xunmeng.pinduoduo.rocket.a.f19975a + ".report";
    public static boolean b = false;

    public static void c(final b bVar) {
        ThreadPool.getInstance().singleTask(ThreadBiz.Startup, "PddRocketReport#reportRocketPerformance", new Runnable() { // from class: com.xunmeng.pinduoduo.rocket.biz.c.1
            @Override // java.lang.Runnable
            public void run() {
                String str;
                Object obj;
                Object obj2;
                Long l;
                try {
                    if (c.b) {
                        PLog.logI(c.f19984a, "\u0005\u00074Gz", "0");
                        return;
                    }
                    c.b = true;
                    if (!b.this.m()) {
                        PLog.logW(c.f19984a, "\u0005\u00074GY\u0005\u0007%s", "0", b.this);
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("abs_process_start", Long.valueOf(b.this.f19982a));
                    hashMap.put("rel_rocket_create_start", Long.valueOf(b.this.b - b.this.f19982a));
                    hashMap.put("rel_rocket_exec_start", Long.valueOf(b.this.c - b.this.f19982a));
                    hashMap.put("rel_rocket_exec_end", Long.valueOf(b.this.d - b.this.f19982a));
                    hashMap.put("rel_rocket_home_ready", Long.valueOf(b.this.e - b.this.f19982a));
                    hashMap.put("rel_rocket_home_idle", Long.valueOf(b.this.f - b.this.f19982a));
                    hashMap.put("rel_rocket_user_idle", Long.valueOf(b.this.g - b.this.f19982a));
                    Map<b.a, Long> l2 = b.this.l();
                    if (AbTest.isTrue("ab_rocket_report_time_cost_6770", false)) {
                        for (Map.Entry<b.a, Long> entry : l2.entrySet()) {
                            if (entry.getKey().b && (l = l2.get(new b.a(entry.getKey().f19983a, false))) != null) {
                                hashMap.put("rel_task_" + entry.getKey().f19983a + "_time_cost", Long.valueOf(entry.getValue().longValue() - l.longValue()));
                            }
                        }
                    } else {
                        for (Map.Entry<b.a, Long> entry2 : l2.entrySet()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("rel_task_");
                            sb.append(entry2.getKey().f19983a);
                            if (entry2.getKey().b) {
                                str = "_end";
                            } else {
                                str = "_start";
                            }
                            sb.append(str);
                            hashMap.put(sb.toString(), Long.valueOf(entry2.getValue().longValue() - b.this.f19982a));
                        }
                    }
                    HashMap hashMap2 = new HashMap();
                    String str2 = "1";
                    if (!b.this.h) {
                        obj = "0";
                    } else {
                        obj = "1";
                    }
                    hashMap2.put("home_ready_timeout", obj);
                    if (!b.this.i) {
                        obj2 = "0";
                    } else {
                        obj2 = "1";
                    }
                    hashMap2.put("home_idle_timeout", obj2);
                    if (!b.this.j) {
                        str2 = "0";
                    }
                    hashMap2.put("user_idle_timeout", str2);
                    hashMap2.put("process", com.aimi.android.common.build.b.c);
                    String str3 = c.f19984a;
                    PLog.logI(str3, "[Monitor] Report performance data: " + hashMap + ", tag: " + hashMap2, "0");
                    if (AbTest.isTrue("ab_rocket_report_track_6740", true)) {
                        ITracker.PMMReport().customReport(new c.a().q(10469L).l(hashMap2).o(hashMap).v());
                    } else {
                        com.aimi.android.common.cmt.a.a().E(10469L, hashMap2, new HashMap(), hashMap);
                    }
                } catch (Throwable th) {
                    PLog.e(c.f19984a, th);
                    com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
                }
            }
        });
    }

    public static void d(final b bVar) {
        ThreadPool.getInstance().delayTask(ThreadBiz.Startup, "PddRocketReport#reportRocketTimeoutIfNeed", new Runnable() { // from class: com.xunmeng.pinduoduo.rocket.biz.c.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (com.xunmeng.pinduoduo.rocket.a.b == 3) {
                        PLog.logI(c.f19984a, "\u0005\u00074Gv", "0");
                        return;
                    }
                    HashSet<String> m = com.xunmeng.pinduoduo.rocket.a.m();
                    HashSet<String> n = com.xunmeng.pinduoduo.rocket.a.n();
                    HashSet hashSet = new HashSet(m);
                    hashSet.addAll(n);
                    Set<b.a> keySet = b.this.l().keySet();
                    HashSet hashSet2 = new HashSet();
                    HashSet hashSet3 = new HashSet();
                    for (b.a aVar : keySet) {
                        hashSet2.add(aVar.f19983a);
                        if (aVar.b) {
                            hashSet3.add(aVar.f19983a);
                        }
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("abs_process_start", String.valueOf(b.this.f19982a));
                    hashMap.put("abs_rocket_create_start", String.valueOf(b.this.b));
                    hashMap.put("abs_rocket_exec_start", String.valueOf(b.this.c));
                    hashMap.put("abs_rocket_exec_end", String.valueOf(b.this.d));
                    hashMap.put("abs_rocket_home_ready", String.valueOf(b.this.e));
                    hashMap.put("abs_rocket_home_idle", String.valueOf(b.this.f));
                    hashMap.put("abs_rocket_user_idle", String.valueOf(b.this.g));
                    hashMap.put("report_id", UUID.randomUUID().toString());
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        HashMap hashMap2 = new HashMap(hashMap);
                        String str2 = "unknown";
                        int i = 10000;
                        if (n.contains(str)) {
                            str2 = "discarded";
                            i = 10001;
                        } else if (hashSet3.contains(str)) {
                            str2 = "finished";
                            i = 10002;
                        } else if (hashSet2.contains(str)) {
                            str2 = "started";
                            i = 10003;
                        } else if (m.contains(str)) {
                            str2 = "not_start";
                            i = 10004;
                        }
                        hashMap2.put("task_name", str);
                        hashMap2.put("task_status", str2);
                        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(7777).p(str).B(hashMap2).F());
                    }
                    PLog.logI(c.f19984a, "\u0005\u00074H2", "0");
                } catch (Throwable th) {
                    PLog.e(c.f19984a, th);
                    com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
                }
            }
        }, 60000L);
    }
}
