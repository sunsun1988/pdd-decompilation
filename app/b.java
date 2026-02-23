package com.xunmeng.pinduoduo.app;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f6778a;
    public static List<Message0> b;

    public static void c() {
        if (com.aimi.android.common.build.b.i()) {
            PLog.logD("AndromedaInit", "Waiting to init lazy in process: " + com.aimi.android.common.build.b.c + "...", "0");
            com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g.c(new com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i() { // from class: com.xunmeng.pinduoduo.app.b.1
                @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
                public void a(boolean z) {
                    PLog.logD(com.pushsdk.a.d, "\u0005\u00071WL", "0");
                    Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.app.b.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PLog.logD(com.pushsdk.a.d, "\u0005\u00071WJ\u0005\u0007%s", "0", com.aimi.android.common.build.b.c);
                            com.xunmeng.pinduoduo.basekit.message.a.b().c();
                            b.f6778a = true;
                            PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xc\u0005\u0007%s", "0", com.aimi.android.common.build.b.c);
                            if (b.b != null && !b.b.isEmpty()) {
                                PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xd\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(b.b)));
                                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b.b);
                                while (V.hasNext()) {
                                    com.xunmeng.pinduoduo.basekit.message.a.b().a((Message0) V.next());
                                }
                                PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xk\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(b.b)));
                            } else {
                                PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xl", "0");
                            }
                            b.b = null;
                            PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xm", "0");
                        }
                    };
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00071WM", "0");
                    ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.StartUpSingle, "AndromedaInit#lazy", runnable);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00071Xa", "0");
                }
            });
        } else {
            PLog.logD("AndromedaInit", "Waiting to init directly  in process: " + com.aimi.android.common.build.b.c + "...", "0");
            NoLogRunnable noLogRunnable = new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.app.b.2
                @Override // java.lang.Runnable
                public void run() {
                    PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xe\u0005\u0007%s", "0", com.aimi.android.common.build.b.c);
                    com.xunmeng.pinduoduo.basekit.message.a.b().c();
                    b.f6778a = true;
                    PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xf\u0005\u0007%s", "0", com.aimi.android.common.build.b.c);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    return ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    return z.a(this);
                }
            };
            PLog.logI(com.pushsdk.a.d, "\u0005\u00071WN", "0");
            ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.StartUpSingle, "AndromedaInit#directly", noLogRunnable);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00071WO", "0");
        }
        com.xunmeng.pinduoduo.basekit.message.b.b(new com.xunmeng.pinduoduo.basekit.message.c() { // from class: com.xunmeng.pinduoduo.app.b.3
            @Override // com.xunmeng.pinduoduo.basekit.message.c
            public void a(final Message0 message0) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u00071X8\u0005\u0007%s", "0", message0.name);
                NoLogRunnable noLogRunnable2 = new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.app.b.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (b.f6778a) {
                            com.xunmeng.pinduoduo.basekit.message.a.b().a(message0);
                            PLog.logD(com.pushsdk.a.d, "\u0005\u00071X3\u0005\u0007%s", "0", message0.name);
                            return;
                        }
                        if (b.b == null) {
                            b.b = new ArrayList();
                        }
                        b.b.add(message0);
                        PLog.logD(com.pushsdk.a.d, "\u0005\u00071Xu\u0005\u0007%s", "0", message0.name);
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.an
                    public String getSubName() {
                        return ao.a(this);
                    }

                    @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                    public boolean isNoLog() {
                        return z.a(this);
                    }
                };
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071X9", "0");
                ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.StartUpSingle, "AndromedaInit#directly_Send", noLogRunnable2);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071Xp", "0");
            }
        });
    }
}
