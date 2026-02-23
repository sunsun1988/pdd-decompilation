package com.xunmeng.pinduoduo.app_widget;

import android.content.Context;
import android.content.IntentFilter;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_widget.desk_shortcut.receiver.ConfigurationChangedReceiver;
import com.xunmeng.pinduoduo.app_widget.utils.n;
import com.xunmeng.pinduoduo.app_widget.utils.p;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DdWidgetTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    public static String f7995a = "InitWidgetTask";
    private static final com.xunmeng.pinduoduo.market_push.c.b i = new com.xunmeng.pinduoduo.app_widget.subscribe.f();
    private static final MessageReceiver j = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.4
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (message0 != null && message0.payload != null) {
                int optInt = message0.payload.optInt("type");
                String str = DdWidgetTask.f7995a;
                Logger.logI(str, "onReceive logType " + optInt, "0");
                j.a().c(3);
            }
        }
    };
    public static int b = 0;
    private static final MessageReceiver k = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.5
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            String str = DdWidgetTask.f7995a;
            Logger.logI(str, "bk onReceive " + message0, "0");
            Logger.logI(DdWidgetTask.f7995a, message0.name, "0");
            DdWidgetTask.b = 1;
            j.a().c(7);
        }
    };
    private static final MessageReceiver l = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.6
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            String str = DdWidgetTask.f7995a;
            Logger.logI(str, "front onReceive " + message0, "0");
            DdWidgetTask.b = 2;
            if (l.R(BotMessageConstants.APP_GO_TO_FRONT, message0.name) && com.xunmeng.pinduoduo.app_widget.utils.i.v()) {
                ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetTask#frontReceiver", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.app_widget.stub.f.c().h();
                        if (com.xunmeng.pinduoduo.app_widget.utils.i.z()) {
                            n.d();
                        }
                        if (com.xunmeng.pinduoduo.app_widget.utils.l.r(DdWidgetTask.f7995a)) {
                            ThreadPool.getInstance().delayTask(ThreadBiz.CS, "DdWidgetTask#inFront", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.6.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    j.a().c(14);
                                }
                            }, com.xunmeng.pinduoduo.app_widget.utils.l.s());
                        }
                    }
                });
            }
        }
    };
    private static final Runnable m = new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.7
        @Override // java.lang.Runnable
        public void run() {
            Logger.logI(DdWidgetTask.f7995a, "\u0005\u00072j4", "0");
            j.a().c(1);
            Logger.logI(DdWidgetTask.f7995a, "\u0005\u00072jh", "0");
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d() {
        String str = f7995a;
        StringBuilder sb = new StringBuilder();
        sb.append("register market w handler: ");
        com.xunmeng.pinduoduo.market_push.c.b bVar = i;
        sb.append(bVar.a());
        Logger.logI(str, sb.toString(), "0");
        com.xunmeng.pinduoduo.market_push.a.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(Context context, IntentFilter intentFilter) {
        try {
            context.registerReceiver(new DdWidgetReceiver(), intentFilter);
        } catch (Throwable th) {
            Logger.e(f7995a, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void e(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            context.registerReceiver(new ConfigurationChangedReceiver(), intentFilter);
            Logger.logI(f7995a, "\u0005\u00072jH", "0");
        } catch (Exception e) {
            String str = f7995a;
            Logger.e(str, "register configuration change error: " + l.s(e), e);
        }
    }

    public void c(final Context context) {
        Logger.logI(f7995a, "\u0005\u00072jg", "0");
        p.m();
        final IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetTask#doInit", new Runnable(context, intentFilter) { // from class: com.xunmeng.pinduoduo.app_widget.b

            /* renamed from: a  reason: collision with root package name */
            private final Context f8005a;
            private final IntentFilter b;

            @Override // java.lang.Runnable
            public void run() {
                DdWidgetTask.h(this.f8005a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8005a = context;
                this.b = intentFilter;
            }
        });
        ThreadPool.getInstance().newMainHandler(ThreadBiz.CS).post("DdWidgetTask#MessageCenter_register", c.f8006a);
        if (com.xunmeng.pinduoduo.app_widget.utils.i.f()) {
            Logger.logI(f7995a, "\u0005\u00072jw", "0");
            ThreadPool.getInstance().newMainHandler(ThreadBiz.CS).postDelayed("DdWidgetTask#doInit", m, 3000L);
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetTask#checkWidget", d.f8007a);
        ThreadPool.getInstance().newMainHandler(ThreadBiz.CS).post("DdWidgetTask#widgetOp", e.f8008a);
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetTask#doInit", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.app_widget.f

            /* renamed from: a  reason: collision with root package name */
            private final DdWidgetTask f8009a;
            private final Context b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8009a.e(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8009a = this;
                this.b = context;
            }
        });
        ThreadPool.getInstance().getMainHandler(ThreadBiz.CS).post("DdWidgetTask#doInit", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.2
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.app_widget.stub.f.c().d();
            }
        });
        if (com.xunmeng.pinduoduo.app_widget.utils.l.E(f7995a)) {
            ThreadPool.getInstance().newMainHandler(ThreadBiz.CS).post("DdWidgetTask#wtPushHandler", g.f8010a);
        }
        ThreadPool.getInstance().delayTask(ThreadBiz.CS, "DdWidgetTask#st", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.3
            @Override // java.lang.Runnable
            public void run() {
                if (com.xunmeng.pinduoduo.app_widget.utils.l.O(DdWidgetTask.f7995a)) {
                    com.xunmeng.pinduoduo.app_widget.utils.c.b();
                }
                if (com.xunmeng.pinduoduo.app_widget.utils.l.N(DdWidgetTask.f7995a)) {
                    com.xunmeng.pinduoduo.app_widget.utils.c.c();
                }
            }
        }, com.xunmeng.pinduoduo.app_widget.utils.l.Q(f7995a));
        Logger.logI(f7995a, "\u0005\u00072jG", "0");
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        Logger.logI(f7995a, "\u0005\u00072j5", "0");
        if (com.xunmeng.pinduoduo.app_widget.utils.i.V()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "DdWidgetTask#run", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.DdWidgetTask.1
                @Override // java.lang.Runnable
                public void run() {
                    DdWidgetTask.this.c(context);
                }
            });
        } else {
            c(context);
        }
        Logger.logI(f7995a, "\u0005\u00072j6", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g() {
        if (com.xunmeng.pinduoduo.app_widget.utils.i.c()) {
            Logger.logI(f7995a, "\u0005\u00072k1", "0");
            MessageCenter.getInstance().register(j, BotMessageConstants.LOGIN_STATUS_CHANGED);
        }
        if (com.xunmeng.pinduoduo.app_widget.utils.l.t(f7995a)) {
            Logger.logI(f7995a, "\u0005\u00072kd", "0");
            MessageCenter.getInstance().register(k, BotMessageConstants.APP_GO_TO_BACK);
        }
        Logger.logI(f7995a, "\u0005\u00072ke", "0");
        MessageCenter.getInstance().register(l, BotMessageConstants.APP_GO_TO_FRONT);
    }
}
