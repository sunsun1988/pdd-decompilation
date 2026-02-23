package com.xunmeng.pinduoduo.app_push_base.b;

import android.app.NotificationManager;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_push_base.utils.ThreadCheckUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7710a;
    private static volatile c i;
    private static boolean j;
    private Map<Integer, WeakReference<b>> k;
    private MessageReceiver l;
    private com.xunmeng.pinduoduo.mmkv.a m;

    public static c b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7710a, true, 20766);
        if (c.f1422a) {
            return (c) c.b;
        }
        if (i == null) {
            synchronized (c.class) {
                if (i == null) {
                    i = new c();
                }
            }
        }
        return i;
    }

    private boolean n(int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f7710a, false, 20783);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        NotificationManager notificationManager = (NotificationManager) l.P(NewBaseApplication.getContext(), "notification");
        if (Build.VERSION.SDK_INT >= 23 && notificationManager != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fR", "0");
            for (StatusBarNotification statusBarNotification : notificationManager.getActiveNotifications()) {
                if (statusBarNotification.getId() == i2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072fS\u0005\u0007%d", "0", Integer.valueOf(i2));
                    return true;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fU\u0005\u0007%d", "0", Integer.valueOf(i2));
            p(0, Integer.MAX_VALUE, 0L);
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072gu\u0005\u0007%d", "0", Integer.valueOf(i2));
        return true;
    }

    private void o(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f7710a, false, 20798).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072iz\u0005\u0007%d", "0", Integer.valueOf(i2));
        Message0 message0 = new Message0("push_on_top_strategy_stop_call_back");
        message0.put("push_on_top_strategy_stop_notification_id", Integer.valueOf(i2));
        MessageCenter.getInstance().send(message0, true);
    }

    private void p(int i2, int i3, long j2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Long(j2)}, this, f7710a, false, 20799).f1422a) {
            return;
        }
        this.m.putInt("custom_refresh_notification_id", i2);
        this.m.putInt("custom_refresh_highest_priority", i3);
        this.m.putLong("custom_show_ts", j2);
    }

    public synchronized boolean d(int i2, int i3, long j2, b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Long(j2), bVar}, this, f7710a, false, 20790);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        } else if (!c(i3, i2, j2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072gx\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i2), Integer.valueOf(i3), Long.valueOf(j2));
            return false;
        } else {
            int i4 = this.m.getInt("custom_refresh_notification_id", 0);
            if (i4 != 0 && i4 != i2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072h0\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i4), Integer.valueOf(i2));
                o(i4);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072h5\u0005\u0007%d", "0", Integer.valueOf(i2));
            }
            if (i4 != i2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072hx\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i4), Integer.valueOf(i2));
                p(i2, i3, j2);
                this.k.put(Integer.valueOf(i2), new WeakReference<>(bVar));
            }
            return true;
        }
    }

    public synchronized boolean e(int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f7710a, false, 20792);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return f(i2, -100);
    }

    public synchronized boolean f(int i2, int i3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, f7710a, false, 20795);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int i4 = this.m.getInt("custom_refresh_notification_id", 0);
        if (i4 != i2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072i1\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i3));
            return false;
        }
        if (i2 != 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072i6\u0005\u0007%d", "0", Integer.valueOf(i2));
            o(i2);
        }
        p(0, Integer.MAX_VALUE, 0L);
        return true;
    }

    public boolean c(int i2, int i3, long j2) {
        int i4;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Long(j2)}, this, f7710a, false, 20772);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            int i5 = this.m.getInt("custom_refresh_highest_priority", Integer.MAX_VALUE);
            int i6 = this.m.getInt("custom_refresh_notification_id", 0);
            boolean n = n(i6);
            if (i6 != 0 && n) {
                if (i6 == i3) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072ez\u0005\u0007%d", "0", Integer.valueOf(i3));
                    return true;
                }
                long j3 = this.m.getLong("custom_show_ts", 0L);
                Logger.logI("Pdd.PushBase.PushOnTopStrategy", "priority:%d, curPri:%d, notificationId:%d, curId:%d, showTs:%d, curShowTs:%d", "0", Integer.valueOf(i2), Integer.valueOf(i5), Integer.valueOf(i3), Integer.valueOf(i6), Long.valueOf(j2), Long.valueOf(j3));
                if (i2 < i5) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072eB\u0005\u0007%d", "0", Integer.valueOf(i3));
                    return true;
                } else if (i2 == i5) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072eC\u0005\u0007%d", "0", Integer.valueOf(i3));
                    if (j2 > j3) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072eD\u0005\u0007%d", "0", Integer.valueOf(i3));
                        return true;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072fa\u0005\u0007%d", "0", Integer.valueOf(i3));
                    return false;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072fb\u0005\u0007%d", "0", Integer.valueOf(i3));
                    return false;
                }
            }
            i4 = 2;
            try {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i6);
                objArr[1] = Boolean.valueOf(n);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ey\u0005\u0007%d\u0005\u0007%b", "0", objArr);
                return true;
            } catch (Throwable th) {
                th = th;
                Object[] objArr2 = new Object[i4];
                objArr2[0] = Integer.valueOf(i3);
                objArr2[1] = th;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072fd\u0005\u0007%d", "0", objArr2);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            i4 = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(final Message0 message0) {
        String str = message0.name;
        Logger.logI("Pdd.PushBase.PushOnTopStrategy", "onReceive message name" + str, "0");
        if (l.R("push_on_top_strategy_stop_call_back", str)) {
            ThreadCheckUtils.shareHandlerPost(new Runnable(this, message0) { // from class: com.xunmeng.pinduoduo.app_push_base.b.e

                /* renamed from: a  reason: collision with root package name */
                private final c f7712a;
                private final Message0 b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7712a.h(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7712a = this;
                    this.b = message0;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Message0 message0) {
        int optInt = message0.payload.optInt("push_on_top_strategy_stop_notification_id", 0);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072jb\u0005\u0007%d", "0", Integer.valueOf(optInt));
        try {
            WeakReference weakReference = (WeakReference) l.h(this.k, Integer.valueOf(optInt));
            if (weakReference != null) {
                b bVar = (b) weakReference.get();
                if (bVar != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072jB\u0005\u0007%b\u0005\u0007%d\u0005\u0007%s", "0", Boolean.valueOf(bVar.a(optInt)), Integer.valueOf(optInt), com.aimi.android.common.build.b.c);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072k8\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(optInt), com.aimi.android.common.build.b.c);
                }
                this.k.remove(Integer.valueOf(optInt));
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kG\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(optInt), com.aimi.android.common.build.b.c);
        } catch (Throwable unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072kH\u0005\u0007%d", "0", Integer.valueOf(optInt));
        }
    }

    private c() {
        boolean z;
        if (!com.xunmeng.pinduoduo.app_push_base.b.a() && !AbTest.instance().isFlowControl("ab_push_on_top_strategy_5310", true)) {
            z = false;
        } else {
            z = true;
        }
        j = z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072e1\u0005\u0007%b", "0", Boolean.valueOf(z));
        this.m = new MMKVCompat.a(MMKVModuleSource.CS, "mmkv_resident_notification").a(MMKVCompat.ProcessMode.multiProcess).f();
        this.k = new ConcurrentHashMap();
        this.l = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.app_push_base.b.d

            /* renamed from: a  reason: collision with root package name */
            private final c f7711a;

            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                this.f7711a.g(message0);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7711a = this;
            }
        };
        MessageCenter.getInstance().register(this.l, "push_on_top_strategy_stop_call_back");
    }
}
