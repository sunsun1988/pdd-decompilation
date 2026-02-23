package com.xunmeng.pinduoduo.basekit.message.apm;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static boolean c;

    public static void a(final String str, final int i) {
        if (i < 10) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "MessageReportUtil#recordMessageInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.message.apm.d.1
            @Override // java.lang.Runnable
            public void run() {
                String b = c.b();
                if (!TextUtils.isEmpty(b)) {
                    Map map = (Map) JSONFormatUtils.c(b, new TypeToken<Map<String, Integer>>() { // from class: com.xunmeng.pinduoduo.basekit.message.apm.e_1$1$1
                    });
                    if (map != null) {
                        Integer num = (Integer) l.h(map, str);
                        if (num == null) {
                            l.I(map, str, Integer.valueOf(i));
                        } else {
                            l.I(map, str, Integer.valueOf(Math.max(p.b(num), i)));
                        }
                        c.a(map.toString());
                        return;
                    }
                    return;
                }
                HashMap hashMap = new HashMap();
                l.I(hashMap, str, Integer.valueOf(i));
                c.a(hashMap.toString());
            }
        });
    }

    public static void b() {
        if (!com.aimi.android.common.build.b.i() && c) {
            return;
        }
        c = true;
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "MessageReportUtil#reportMessageErrorInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.message.apm.d.2
            @Override // java.lang.Runnable
            public void run() {
                String b = c.b();
                c.c();
                Map map = (Map) JSONFormatUtils.c(b, new TypeToken<Map<String, Integer>>() { // from class: com.xunmeng.pinduoduo.basekit.message.apm.e_1$2$1
                });
                if (map != null && l.M(map) > 0) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        Integer num = (Integer) entry.getValue();
                        if (num != null && p.b(num) >= 10) {
                            HashMap hashMap = new HashMap(4);
                            l.I(hashMap, "message_name", str);
                            HashMap hashMap2 = new HashMap(4);
                            l.I(hashMap2, "message_size_num", Float.valueOf(num.floatValue()));
                            ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30815).o(10001).p("send message over ten times").D(hashMap2).B(hashMap).F());
                        }
                    }
                }
            }
        });
    }
}
