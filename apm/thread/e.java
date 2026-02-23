package com.xunmeng.pinduoduo.apm.thread;

import android.content.Context;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static b c;
    private static Class<? extends b> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized b a() {
        b bVar;
        synchronized (e.class) {
            b bVar2 = c;
            if (bVar2 == null) {
                try {
                    try {
                        bVar = d.newInstance();
                        if (bVar == null) {
                            bVar = new b() { // from class: com.xunmeng.pinduoduo.apm.thread.e.1
                                @Override // com.xunmeng.pinduoduo.apm.thread.b
                                public void a(Map map) {
                                    c.a(this, map);
                                }
                            };
                        }
                    } catch (IllegalAccessException e) {
                        Logger.logE("TestAutomationHelper", Log.getStackTraceString(e), "0");
                        bVar = new b() { // from class: com.xunmeng.pinduoduo.apm.thread.e.1
                            @Override // com.xunmeng.pinduoduo.apm.thread.b
                            public void a(Map map) {
                                c.a(this, map);
                            }
                        };
                    }
                } catch (InstantiationException e2) {
                    Logger.logE("TestAutomationHelper", Log.getStackTraceString(e2), "0");
                    bVar = new b() { // from class: com.xunmeng.pinduoduo.apm.thread.e.1
                        @Override // com.xunmeng.pinduoduo.apm.thread.b
                        public void a(Map map) {
                            c.a(this, map);
                        }
                    };
                }
                c = bVar;
                return bVar;
            }
            return bVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Context context) {
        Thread.currentThread().setName("System#UI");
        com.xunmeng.pinduoduo.threadhelper.d.a(context);
    }
}
