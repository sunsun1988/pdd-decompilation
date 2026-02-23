package com.xunmeng.pinduoduo.web.resourceprefetch;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {
    public static void a(String str, boolean z) {
        String str2;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", str);
        if (z) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "start_prefetch_success", str2);
        e(hashMap, null);
    }

    public static void b(String str, String str2, boolean z) {
        String str3;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "json_path", str2);
        if (z) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "json_download_success", str3);
        e(hashMap, null);
    }

    public static void c(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "json_path", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "src", str3);
        e(hashMap, hashMap2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(Map map, Map map2) {
        String str;
        if (!com.xunmeng.pinduoduo.fastjs.utils.e.d()) {
            str = "0";
        } else {
            str = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "is_low_end", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764z\u0005\u0007%s\u0005\u0007%s", "0", map, map2);
        ITracker.PMMReport().customReport(new c.a().q(70174L).l(map).n(map2).o(null).p(null).v());
    }

    private static void e(final Map<String, String> map, final Map<String, String> map2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "ResourcePrefetchMonitorModel#report", new Runnable(map, map2) { // from class: com.xunmeng.pinduoduo.web.resourceprefetch.k

            /* renamed from: a  reason: collision with root package name */
            private final Map f26117a;
            private final Map b;

            @Override // java.lang.Runnable
            public void run() {
                j.d(this.f26117a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26117a = map;
                this.b = map2;
            }
        });
    }
}
