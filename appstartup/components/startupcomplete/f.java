package com.xunmeng.pinduoduo.appstartup.components.startupcomplete;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.c;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.j;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    private static List<a> g;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements c.a {
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f$2$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        public class AnonymousClass1 implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ PddHandler f8116a;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", "开始监听IDLE，超时时间：%s ...", Long.valueOf(AnonymousClass2.this.b));
                final j jVar = new j(this.f8116a);
                this.f8116a.postDelayed("StartupStageComponent#init_onStartupComplete_run", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.2.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.c();
                        f.e(true);
                        f.a(AnonymousClass2.this.c, jVar);
                    }
                }, AnonymousClass2.this.b);
                com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.d(new a.InterfaceC0444a() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.2.1.2
                    @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.InterfaceC0444a
                    public void a() {
                        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.Startup, "StartupIdleComponent#init#onHomeRendered") { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.2.1.2.1
                            @Override // android.os.MessageQueue.IdleHandler
                            public boolean queueIdle() {
                                com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.c();
                                f.e(false);
                                f.a(AnonymousClass2.this.c, jVar);
                                return false;
                            }
                        });
                    }
                });
            }

            AnonymousClass1(PddHandler pddHandler) {
                this.f8116a = pddHandler;
            }
        }

        AnonymousClass2(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.c.a
        public void a(boolean z) {
            f.d(z);
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Startup);
            mainHandler.post("StartupStageComponent#init_onStartupComplete", new AnonymousClass1(mainHandler));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(long j, long j2, boolean z) {
        com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", "进程启动，初始化StartupIdleComponent", new Object[0]);
        com.xunmeng.pinduoduo.appstartup.components.startupcomplete.a.b(z);
        c.g(new AnonymousClass2(j, j2));
    }

    public static void a(long j, j jVar) {
        if (jVar.d(j, new j.a() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.1
            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.j.a
            public void a(boolean z) {
                f.f(z);
            }
        })) {
            com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", "开始监听USER_IDLE，超时时间：%s ...", Long.valueOf(j));
        }
    }

    @Deprecated
    public static synchronized void c(a aVar) {
        synchronized (f.class) {
            if (g.f8119a == StartupStage.USER_IDLE) {
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", "注册启动IDLE监听[%s]，直接回调启动USER_IDLE", aVar.getClass().getName());
                aVar.a(false);
                aVar.b(false);
                aVar.c(false);
            } else if (g.f8119a == StartupStage.IDLE) {
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", "注册启动IDLE监听[%s]，直接回调启动IDLE，开始监听USER_IDLE...", aVar.getClass().getName());
                aVar.a(false);
                aVar.b(false);
                h(aVar);
            } else if (g.f8119a == StartupStage.COMPLETE) {
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", "注册启动IDLE监听[%s]，直接回调启动完成，开始监听IDLE/USER_IDLE...", aVar.getClass().getName());
                aVar.a(false);
                h(aVar);
            } else {
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", "注册启动IDLE监听[%s], 开始监听...", aVar.getClass().getName());
                h(aVar);
            }
        }
    }

    public static synchronized void d(boolean z) {
        String str;
        synchronized (f.class) {
            if (g.f8119a == StartupStage.DEFAULT) {
                g.f8119a = StartupStage.COMPLETE;
                StringBuilder sb = new StringBuilder();
                sb.append("启动完成");
                if (z) {
                    str = "(超时)";
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                sb.append(", 进行COMPLETE回调");
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", sb.toString(), new Object[0]);
                List<a> list = g;
                if (list != null && !list.isEmpty()) {
                    Iterator V = l.V(g);
                    while (V.hasNext()) {
                        ((a) V.next()).a(z);
                    }
                }
            }
        }
    }

    public static synchronized void e(boolean z) {
        String str;
        synchronized (f.class) {
            if (g.f8119a == StartupStage.COMPLETE) {
                g.f8119a = StartupStage.IDLE;
                StringBuilder sb = new StringBuilder();
                sb.append("启动IDLE结束");
                if (z) {
                    str = "(超时)";
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                sb.append(", 进行IDLE回调");
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", sb.toString(), new Object[0]);
                List<a> list = g;
                if (list != null && !list.isEmpty()) {
                    Iterator V = l.V(g);
                    while (V.hasNext()) {
                        ((a) V.next()).b(z);
                    }
                }
            }
        }
    }

    public static synchronized void f(boolean z) {
        String str;
        synchronized (f.class) {
            if (g.f8119a == StartupStage.IDLE) {
                g.f8119a = StartupStage.USER_IDLE;
                StringBuilder sb = new StringBuilder();
                sb.append("启动USER_IDLE结束");
                if (z) {
                    str = "(超时)";
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                sb.append(", 进行USER_IDLE回调");
                com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Idle", sb.toString(), new Object[0]);
                List<a> list = g;
                if (list != null && !list.isEmpty()) {
                    Iterator V = l.V(g);
                    while (V.hasNext()) {
                        ((a) V.next()).c(z);
                    }
                    g.clear();
                }
                g = null;
            }
        }
    }

    private static void h(a aVar) {
        if (g == null) {
            g = new LinkedList();
        }
        g.add(aVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static abstract class a {
        public void a(boolean z) {
        }

        public void b(boolean z) {
        }

        public void c(boolean z) {
        }
    }
}
