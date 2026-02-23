package com.xunmeng.pinduoduo.arch.vita.utils;

import android.app.PddActivityThread;
import com.xunmeng.pinduoduo.arch.vita.constants.VitaConstants;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(List list) {
        String str = com.pushsdk.a.d;
        StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                sb.append(",");
                sb.append(f.a((String) V.next()));
            }
        }
        String sb2 = sb.toString();
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) > 0) {
            sb2 = com.xunmeng.pinduoduo.aop_defensor.i.a(sb2, 1);
        }
        k.a k = com.xunmeng.pinduoduo.arch.vita.b.a.k();
        if (k != null) {
            String currentProcessName = PddActivityThread.currentProcessName();
            q a2 = q.a("eventType", VitaConstants.SubComponentUpdateStatus.REAL_MANUAL_REQUEST.value + com.pushsdk.a.d);
            if (currentProcessName != null) {
                str = currentProcessName;
            }
            k.a("sub_component_update", a2.b("processName", str).c(), q.a("comps", sb2).c(), null, null);
        }
    }

    public static void a(Map<String, String> map, Map<String, String> map2) {
        com.xunmeng.pinduoduo.arch.vita.b.a.k().a("backup_component_decompress", map, map2, null, null);
    }

    public static void b(final List<String> list) {
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "ReportUtil#reportManualRequestData", new Runnable(list) { // from class: com.xunmeng.pinduoduo.arch.vita.utils.n

            /* renamed from: a  reason: collision with root package name */
            private final List f8592a;

            @Override // java.lang.Runnable
            public void run() {
                m.d(this.f8592a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8592a = list;
            }
        });
    }

    public static void c(String str, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        k.a k = com.xunmeng.pinduoduo.arch.vita.b.a.k();
        if (k == null) {
            return;
        }
        k.a(str, map, map2, map3, map4);
    }
}
