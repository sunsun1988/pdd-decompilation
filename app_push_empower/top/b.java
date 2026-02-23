package com.xunmeng.pinduoduo.app_push_empower.top;

import android.app.Notification;
import android.os.Message;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_push_empower.top.strategy.EOnTopStrategy;
import com.xunmeng.pinduoduo.app_push_empower.top.strategy.e;
import com.xunmeng.pinduoduo.app_push_empower.top.strategy.f;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7723a;
    public final PddHandler b;
    private final List<com.xunmeng.pinduoduo.app_push_empower.top.strategy.c> l;
    private final com.xunmeng.pinduoduo.app_push_base.b.b m;
    private final MessageReceiver n;
    private final Map<Integer, EOnTopStrategy> o;
    private final AtomicInteger p;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f7725a = new b();
    }

    private void q() {
        if (com.android.efix.d.c(new Object[0], this, f7723a, false, 20788).f1422a) {
            return;
        }
        this.l.add(new com.xunmeng.pinduoduo.app_push_empower.top.strategy.b());
        this.l.add(new e());
        this.l.add(new f());
        this.l.add(new com.xunmeng.pinduoduo.app_push_empower.top.strategy.a());
    }

    private void r() {
        if (com.android.efix.d.c(new Object[0], this, f7723a, false, 20800).f1422a) {
            return;
        }
        this.p.set(com.xunmeng.pinduoduo.app_push_empower.b.a.p());
        Logger.logI("Pdd.OnTop.OnTopManager", "[resetRefreshCount] count:" + this.p, "0");
    }

    private com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7723a, false, 20804);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.app_push_empower.top.strategy.c) c.b;
        }
        EOnTopStrategy eOnTopStrategy = (EOnTopStrategy) l.h(this.o, Integer.valueOf(i));
        if (eOnTopStrategy != null) {
            Iterator V = l.V(this.l);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_push_empower.top.strategy.c cVar = (com.xunmeng.pinduoduo.app_push_empower.top.strategy.c) V.next();
                if (eOnTopStrategy == cVar.j()) {
                    return cVar;
                }
            }
            return null;
        }
        return null;
    }

    private void u(d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, f7723a, false, 20832).f1422a) {
            return;
        }
        this.b.sendMessageDelayed("OnTopManager#sendCancelTopDelayMsg", this.b.obtainMessage("OnTopManager#sendCancelTopDelayMsg", 20001, dVar), dVar.b() - dVar.c());
    }

    private void v() {
        if (com.android.efix.d.c(new Object[0], this, f7723a, false, 20836).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072gs", "0");
        Iterator V = l.V(this.l);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.app_push_empower.top.strategy.c) V.next()).m();
        }
    }

    private void w(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7723a, false, 20841).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.app_push_empower.b.a.q()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072gz", "0");
            return;
        }
        com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s = s(i);
        if (!(s instanceof com.xunmeng.pinduoduo.app_push_empower.top.strategy.a) && !(s instanceof e)) {
            Logger.logI("Pdd.OnTop.OnTopManager", "[checkRefreshCount] strategy is " + s, "0");
            return;
        }
        Logger.logI("Pdd.OnTop.OnTopManager", "[checkRefreshCount] cur count:" + this.p, "0");
        if (this.p.get() < 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072gZ", "0");
            g(i, false);
        }
    }

    public void e(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7723a, false, 20816).f1422a) {
            return;
        }
        Logger.logI("Pdd.OnTop.OnTopManager", "[onNotificationShown] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s = s(i);
        if (s == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072fO", "0");
            return;
        }
        s.f(i);
        this.p.decrementAndGet();
        w(i);
    }

    public void f(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7723a, false, 20821).f1422a) {
            return;
        }
        Logger.logI("Pdd.OnTop.OnTopManager", "[cancelOnTop] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s = s(i);
        if (s == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fW", "0");
            this.o.remove(Integer.valueOf(i));
            return;
        }
        s.g(i);
        this.o.remove(Integer.valueOf(i));
    }

    public void g(int i, boolean z) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, f7723a, false, 20830).f1422a) {
            return;
        }
        Logger.logI("Pdd.OnTop.OnTopManager", "[cancelOnTop] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s = s(i);
        if (s == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fW", "0");
            this.o.remove(Integer.valueOf(i));
            return;
        }
        s.h(i, z);
    }

    public boolean h(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7723a, false, 20833);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Logger.logI("Pdd.OnTop.OnTopManager", "[canReturnTopNow] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s = s(i);
        if (s == null) {
            return false;
        }
        return s.i(i);
    }

    public void i(NotificationHelper.Builder builder, int i) {
        if (com.android.efix.d.c(new Object[]{builder, new Integer(i)}, this, f7723a, false, 20834).f1422a) {
            return;
        }
        Logger.logI("Pdd.OnTop.OnTopManager", "[onMakeNotification] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s = s(i);
        if (s == null) {
            return;
        }
        s.d(i, builder);
    }

    public void j(Notification notification, int i) {
        if (com.android.efix.d.c(new Object[]{notification, new Integer(i)}, this, f7723a, false, 20835).f1422a) {
            return;
        }
        Logger.logI("Pdd.OnTop.OnTopManager", "[onMakeNotification] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.strategy.c s = s(i);
        if (s == null) {
            return;
        }
        s.e(i, notification);
    }

    private EOnTopStrategy t(int i, int i2, boolean z, long j, long j2, com.xunmeng.pinduoduo.app_push_empower.top.strategy.c cVar, com.xunmeng.pinduoduo.app_push_empower.top.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Long(j), new Long(j2), cVar, aVar}, this, f7723a, false, 20812);
        if (c.f1422a) {
            return (EOnTopStrategy) c.b;
        }
        EOnTopStrategy j3 = cVar.j();
        Logger.logI("Pdd.OnTop.OnTopManager", "[registerStrategy] strategy:" + j3, "0");
        d dVar = new d(i, j2, j, j3, this.m, i2, z, aVar);
        if (cVar.c(dVar)) {
            l.I(this.o, Integer.valueOf(i), j3);
            u(dVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fg", "0");
            return j3;
        }
        return null;
    }

    public EOnTopStrategy d(int i, long j, int i2, boolean z, com.xunmeng.pinduoduo.app_push_empower.top.a aVar) {
        long j2 = j;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Long(j2), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, f7723a, false, 20807);
        if (c.f1422a) {
            return (EOnTopStrategy) c.b;
        }
        EOnTopStrategy eOnTopStrategy = (EOnTopStrategy) l.h(this.o, Integer.valueOf(i));
        String str = "Pdd.OnTop.OnTopManager";
        String str2 = "0";
        if (eOnTopStrategy != null) {
            Logger.logI("Pdd.OnTop.OnTopManager", "[registerOnTop] already registered:" + eOnTopStrategy, "0");
            return eOnTopStrategy;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean d = com.xunmeng.pinduoduo.app_push_base.b.c.b().d(i, i2, currentTimeMillis, this.m);
        String str3 = com.pushsdk.a.d;
        if (!d) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072eG", "0");
            return null;
        }
        Iterator V = l.V(this.l);
        while (V.hasNext()) {
            long j3 = j2 * 1000;
            String str4 = str3;
            String str5 = str2;
            String str6 = str;
            EOnTopStrategy t = t(i, i2, z, currentTimeMillis, j3, (com.xunmeng.pinduoduo.app_push_empower.top.strategy.c) V.next(), aVar);
            if (t != null) {
                Logger.logI(str6, "[registerOnTop] suc:" + t, str5);
                r();
                return t;
            }
            str3 = str4;
            str2 = str5;
            str = str6;
            j2 = j;
        }
        Logger.logE(str3, "\u0005\u00072f8", str2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Message0 message0) {
        String str = message0.name;
        Logger.logI("Pdd.OnTop.OnTopManager", "[onReceive] name:" + str, "0");
        if (l.R("android.intent.action.USER_PRESENT", str)) {
            v();
        }
    }

    private b() {
        this.p = new AtomicInteger();
        this.o = new ConcurrentHashMap();
        this.l = new ArrayList();
        q();
        r();
        this.b = ThreadPool.getInstance().newHandler(ThreadBiz.CS, com.xunmeng.pinduoduo.app_push_base.a.a.a().b("onTopManagerThread").getLooper(), new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_push_empower.top.b.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                Logger.logI("Pdd.OnTop.OnTopManager", "handleMessage:" + message.obj, "0");
                if (message.what == 20001) {
                    if (!(message.obj instanceof d)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072f7", "0");
                        return;
                    }
                    d dVar = (d) message.obj;
                    b.this.b.removeCallbacksAndMessages(dVar);
                    b.this.g(dVar.a(), true);
                }
            }
        });
        this.m = new com.xunmeng.pinduoduo.app_push_base.b.b() { // from class: com.xunmeng.pinduoduo.app_push_empower.top.b.2
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.app_push_base.b.b
            public boolean a(int i) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 20782);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                Logger.logI("Pdd.OnTop.OnTopManager", "[pushOnTopCallback] stop onTop, id:" + i, "0");
                b.this.g(i, true);
                return true;
            }
        };
        MessageReceiver messageReceiver = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.app_push_empower.top.c

            /* renamed from: a  reason: collision with root package name */
            private final b f7726a;

            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                this.f7726a.k(message0);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7726a = this;
            }
        };
        this.n = messageReceiver;
        MessageCenter.getInstance().register(messageReceiver, "android.intent.action.USER_PRESENT");
    }

    public static b c() {
        return a.f7725a;
    }
}
