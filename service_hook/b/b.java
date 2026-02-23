package com.xunmeng.pinduoduo.service_hook.b;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.app.ProcessNameUtil;
import com.xunmeng.pinduoduo.app_status.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    static String b() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(h.d(String.valueOf(System.currentTimeMillis()))));
    }

    public static void a(String str, Throwable th) {
        c(str, th, b(), c.a());
    }

    private static void c(final String str, final Throwable th, final String str2, final boolean z) {
        ThreadPool.getInstance().ioTask(ThreadBiz.SA, "ClipboardReporter#reportSync", new Runnable() { // from class: com.xunmeng.pinduoduo.service_hook.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                String stackTraceString = Log.getStackTraceString(th);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074OP\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, "6", Boolean.valueOf(z), str2, stackTraceString);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("perm", "6");
                linkedHashMap.put("method", str);
                linkedHashMap.put("trace", stackTraceString);
                linkedHashMap.put("foreground", String.valueOf(z));
                linkedHashMap.put("caller_time", str2);
                linkedHashMap.put("process", ProcessNameUtil.currentProcessName());
                ITracker.error().e(30123).f("caller_report").d(101).c(NewBaseApplication.getContext()).g(linkedHashMap).l();
            }
        });
    }
}
