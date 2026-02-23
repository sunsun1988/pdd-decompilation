package com.xunmeng.pinduoduo.q.b;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public void a(final com.xunmeng.pinduoduo.q.b bVar, Context context, final String str, final Map<String, Long> map, final Map<String, String> map2, final Map<String, Long> map3, final Map<String, Long> map4, final Map<String, String> map5, final a aVar, final com.xunmeng.pinduoduo.q.c cVar) {
        if (!TextUtils.isEmpty(str) && !l.R("html_cold_start", str)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "AppStartKibanaReport#reportAppStartTime", new Runnable() { // from class: com.xunmeng.pinduoduo.q.b.c.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.f();
                        }
                        long a2 = b.a(bVar.r(), map);
                        map2.putAll(cVar.b());
                        if (!map2.containsKey("isSplashShown")) {
                            map2.put("isSplashShown", "0");
                        }
                        d dVar = new d(map, map2, map3, map4, map5, a2, str);
                        dVar.a(aVar);
                        dVar.b();
                    } catch (Exception e) {
                        Logger.i("ColdStart.AppStartKibanaReport", e);
                    }
                }
            });
        }
    }
}
