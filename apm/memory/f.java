package com.xunmeng.pinduoduo.apm.memory;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.memory.SMapsCollector;
import com.xunmeng.pinduoduo.apm.nleak.protocol.SoLeakRecord;
import com.xunmeng.pinduoduo.app.ProcessNameUtil;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f6682a = new f();
    public MessageReceiver b = null;
    public final List<SoLeakRecord> c = new ArrayList();

    private void k(Map<String, String> map, PriorityQueue<SMapsCollector.ItemDetail> priorityQueue, String str) {
        int size;
        if (priorityQueue == null) {
            size = 0;
        } else {
            size = priorityQueue.size();
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size && !priorityQueue.isEmpty(); i++) {
            SMapsCollector.ItemDetail poll = priorityQueue.poll();
            if (poll != null) {
                sb.append(poll.itemName);
                sb.append(":");
                sb.append(poll.pss);
                sb.append(";");
            }
        }
        l.I(map, str, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void g(int i, String str, String str2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Logger.logI("Pdd.MemoryCollector", com.xunmeng.pinduoduo.aop_defensor.h.h("reportJavaLeak ,level[%d],type[%s],process[%s]", Integer.valueOf(i), str, str2), "0");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "level", String.valueOf(i));
        l.I(linkedHashMap, "type", str);
        l.I(linkedHashMap, "process", str2);
        String n = com.xunmeng.pinduoduo.api_router.a.a.a().n();
        try {
            JSONObject a2 = k.a(n);
            l.I(linkedHashMap, "activityName", a2.optString("activityName"));
            l.I(linkedHashMap, "pageUrl", com.xunmeng.basiccomponent.memorymonitorwrapper.d.e.m(a2.optString("page_url")));
        } catch (JSONException e) {
            Logger.e("Pdd.MemoryCollector", "parse page stack failed " + n, e);
        }
        ITracker.PMMReport().customReport(new c.a().q(90453L).l(linkedHashMap).v());
        Logger.logI("Pdd.MemoryCollector", "collect memory cost:" + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void h(int i, String str, String str2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        e c = e.c();
        Logger.logI("Pdd.MemoryCollector", com.xunmeng.pinduoduo.aop_defensor.h.h("collect memory,level[%d],type[%s],process[%s]", Integer.valueOf(i), str, str2), "0");
        SMapsCollector.a a2 = SMapsCollector.a(i.a(Process.myPid()), c);
        Logger.logI("Pdd.MemoryCollector", "total pss:" + a2.f6677a, "0");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "level", String.valueOf(i));
        l.I(linkedHashMap, "type", str);
        l.I(linkedHashMap, "process", str2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        l.I(linkedHashMap3, "total_pss", Long.valueOf(a2.f6677a));
        Map<String, SMapsCollector.SummaryData> map = a2.b;
        String str3 = com.pushsdk.a.d;
        long j = 0;
        if (map != null && !a2.b.values().isEmpty()) {
            Iterator<SMapsCollector.SummaryData> it = a2.b.values().iterator();
            while (it.hasNext()) {
                SMapsCollector.SummaryData next = it.next();
                Iterator<SMapsCollector.SummaryData> it2 = it;
                String str4 = str3;
                l.I(linkedHashMap3, next.type, Long.valueOf(next.totalPssSize));
                Logger.logI("Pdd.MemoryCollector", "classification:" + next.type + " pss:" + next.totalPssSize, "0");
                if (next.totalPssSize > j) {
                    j = next.totalPssSize;
                    str3 = next.type;
                } else {
                    str3 = str4;
                }
                it = it2;
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            l.I(linkedHashMap, "top_category", str3);
            l.I(linkedHashMap3, "top_category_size", Long.valueOf(j));
        }
        String uuid = UUID.randomUUID().toString();
        l.I(linkedHashMap3, "so_total", Long.valueOf(com.xunmeng.basiccomponent.memorymonitorwrapper.d.e.l(uuid, "smaps", new ArrayList(this.c))));
        l.I(linkedHashMap2, "reportId", uuid);
        k(linkedHashMap2, a2.c, "top_item");
        k(linkedHashMap2, a2.d, "top_so_item");
        ITracker.PMMReport().customReport(new c.a().q(70031L).l(linkedHashMap).n(linkedHashMap2).o(linkedHashMap3).v());
        Logger.logI("Pdd.MemoryCollector", "collect memory cost:" + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
    }

    public void e(Message0 message0) {
        f(message0.payload.optInt("level", -1), message0.payload.optString("type"), message0.payload.optString("process"));
    }

    public void d() {
        if (b.a()) {
            this.b = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.apm.memory.f.1
                @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
                public void onReceive(Message0 message0) {
                    if (TextUtils.equals(message0.name, "AEPM_MEM_LEAK_NOTICE")) {
                        if (b.a()) {
                            f.this.e(message0);
                        } else {
                            MessageCenter.getInstance().unregister(f.this.b);
                        }
                    }
                }
            };
            MessageCenter.getInstance().register(this.b, "AEPM_MEM_LEAK_NOTICE");
            com.xunmeng.pinduoduo.apm.nleak.b.a().c(new com.xunmeng.pinduoduo.apm.nleak.b.e() { // from class: com.xunmeng.pinduoduo.apm.memory.f.2
                private final List<SoLeakRecord> b = new ArrayList();

                @Override // com.xunmeng.pinduoduo.apm.nleak.b.e
                public void c() {
                    this.b.clear();
                }

                @Override // com.xunmeng.pinduoduo.apm.nleak.b.e
                public void d(SoLeakRecord soLeakRecord) {
                    this.b.add(soLeakRecord);
                }

                @Override // com.xunmeng.pinduoduo.apm.nleak.b.e
                public void e() {
                    f.this.c.clear();
                    f.this.c.addAll(this.b);
                }

                @Override // com.xunmeng.pinduoduo.apm.nleak.b.e
                public String f() {
                    return "SmapsCollector";
                }
            });
        }
    }

    public void f(final int i, final String str, final String str2) {
        if (!TextUtils.equals(str2, ProcessNameUtil.currentProcessName())) {
            Logger.logI("Pdd.MemoryCollector", com.xunmeng.pinduoduo.aop_defensor.h.h("do not collect memory,level[%d],type[%s],process[%s]", Integer.valueOf(i), str, str2), "0");
        } else if (TextUtils.equals("NATIVE", str)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.HX, "MemoryCollector#reportNativeLeak", new Runnable(this, i, str, str2) { // from class: com.xunmeng.pinduoduo.apm.memory.g

                /* renamed from: a  reason: collision with root package name */
                private final f f6685a;
                private final int b;
                private final String c;
                private final String d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6685a.h(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6685a = this;
                    this.b = i;
                    this.c = str;
                    this.d = str2;
                }
            });
        } else if (TextUtils.equals("JVM", str)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.HX, "MemoryCollector#reportJavaLeak", new Runnable(this, i, str, str2) { // from class: com.xunmeng.pinduoduo.apm.memory.h

                /* renamed from: a  reason: collision with root package name */
                private final f f6686a;
                private final int b;
                private final String c;
                private final String d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6686a.g(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6686a = this;
                    this.b = i;
                    this.c = str;
                    this.d = str2;
                }
            });
        }
    }
}
