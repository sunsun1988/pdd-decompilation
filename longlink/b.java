package com.xunmeng.pinduoduo.longlink;

import android.app.PddActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.http.nova.INovaDebugConfigProvider;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.ITitanAppDelegate;
import com.xunmeng.basiccomponent.titan.aidl.TitanNetworkConfig;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.ETitanAppEventType;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.StShardInfo;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TitanPushBizInfo;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TitanPushProfile;
import com.xunmeng.basiccomponent.titan.thread.ThreadRegistry;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.n;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.longlink.moinitor.IPushProfileMonitor;
import com.xunmeng.pinduoduo.net_adapter.hera.report.RequestTimeCostMonitor;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static com.xunmeng.pinduoduo.app_status.d C;

    /* renamed from: a  reason: collision with root package name */
    public static int f17228a;
    private static MessageReceiver t;
    private static MessageReceiver u;
    private static ITitanAppDelegate v = new e();
    private static com.xunmeng.basiccomponent.titan.f w = new k();
    private static com.xunmeng.basiccomponent.titan.d x = new d();
    private static com.xunmeng.basiccomponent.titan.e y = new g();
    private static com.xunmeng.basiccomponent.titan.g z = new l();
    private static com.xunmeng.basiccomponent.titan.c A = i.d();
    static int b = -1;
    private static AtomicBoolean B = new AtomicBoolean(false);
    public static final BroadcastReceiver c = new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.longlink.TitanHelper$11
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            boolean z2;
            boolean z3;
            if (intent == null) {
                action = com.pushsdk.a.d;
            } else {
                action = intent.getAction();
            }
            Logger.logI("TitanHelper", "powerReceiver received:" + action, "0");
            if (TextUtils.equals(action, "android.os.action.DEVICE_IDLE_MODE_CHANGED") || TextUtils.equals(action, "android.os.action.POWER_SAVE_MODE_CHANGED")) {
                try {
                    PowerManager powerManager = (PowerManager) NewBaseApplication.getContext().getSystemService("power");
                    if (powerManager != null) {
                        if (Build.VERSION.SDK_INT >= 23) {
                            z2 = powerManager.isDeviceIdleMode();
                        } else {
                            z2 = false;
                        }
                        if (Build.VERSION.SDK_INT >= 21) {
                            z3 = powerManager.isPowerSaveMode();
                        } else {
                            z3 = false;
                        }
                        Logger.logI("TitanHelper", "updatePowerStatus:dozeMode:" + z2 + " powerSaveMode:" + z3, "0");
                        com.xunmeng.basiccomponent.titan.i.W(z2, z3);
                    }
                } catch (Throwable th) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073QY\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
                }
            }
        }
    };

    public static void j() {
        String[] strArr = {BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK, BotMessageConstants.LOGIN_STATUS_CHANGED, "LOGIN_TOKEN_CHANGED_4150", "msg_install_token_changed_5820"};
        if (t != null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073S9", "0");
        }
        t = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.longlink.b.10
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                char c2;
                String str = message0.name;
                switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
                    case -2008640565:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -844089281:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 617674740:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_install_token_changed_5820")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 713910783:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "LOGIN_TOKEN_CHANGED_4150")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 997811965:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                if (c2 != 0) {
                    if (c2 != 1) {
                        if (c2 != 2) {
                            if (c2 != 3) {
                                if (c2 == 4 && com.xunmeng.pinduoduo.e.e.a("enable_recv_install_token_change_58200", true, true)) {
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Rz", "0");
                                    com.xunmeng.basiccomponent.titan.i.l();
                                    return;
                                }
                                return;
                            }
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ry", "0");
                            com.xunmeng.basiccomponent.titan.i.l();
                            com.xunmeng.basiccomponent.b.b.g(b.o(2));
                            return;
                        }
                        int optInt = message0.payload.optInt("type");
                        PLog.logI("TitanHelper", "recv LOGIN_STATUS_CHANGED, loginType:" + optInt, "0");
                        com.xunmeng.basiccomponent.titan.i.l();
                        com.xunmeng.basiccomponent.b.b.g(b.o(1));
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Rh", "0");
                    b.b = 0;
                    com.xunmeng.basiccomponent.titan.i.V(false);
                    com.xunmeng.basiccomponent.b.b.e(0);
                    com.xunmeng.basiccomponent.probe.b.b().f(false);
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Rg", "0");
                b.b = 1;
                com.xunmeng.basiccomponent.titan.i.V(true);
                com.xunmeng.basiccomponent.b.b.e(1);
                com.xunmeng.basiccomponent.probe.b.b().f(true);
            }
        };
        MessageCenter.getInstance().register(t, Arrays.asList(strArr));
    }

    public static void r(boolean z2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Uh\u0005\u0007%s", "0", Boolean.valueOf(z2));
        com.xunmeng.basiccomponent.titan.api.a.a.a().c(z2);
    }

    public static void d() {
        com.xunmeng.basiccomponent.titan.i.M(v);
    }

    public static void g(final Context context) {
        boolean z2;
        if (B.compareAndSet(false, true)) {
            final com.xunmeng.basiccomponent.titan.j jVar = com.xunmeng.basiccomponent.titan.k.f2546a;
            jVar.h = SystemClock.elapsedRealtime();
            f17228a = 0;
            jVar.C = SystemClock.elapsedRealtime();
            TitanNetworkConfig b2 = f.b();
            jVar.D = SystemClock.elapsedRealtime();
            com.xunmeng.basiccomponent.titan.i.Q(y);
            com.xunmeng.basiccomponent.titan.i.N(x);
            com.xunmeng.basiccomponent.titan.i.O(z);
            com.xunmeng.basiccomponent.titan.i.P(A);
            c.c();
            com.xunmeng.basiccomponent.titan.i.g(context, b2, h.c(), v, w);
            int i = b;
            if (i != -1) {
                if (i == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                com.xunmeng.basiccomponent.titan.i.V(z2);
            }
            n();
            if (e()) {
                PLog.logV(com.pushsdk.a.d, "\u0005\u00073RE\u0005\u0007%s", "0", PddActivityThread.currentProcessName());
                com.xunmeng.basiccomponent.titan.i.m(new com.xunmeng.basiccomponent.titan.b() { // from class: com.xunmeng.pinduoduo.longlink.b.1
                    @Override // com.xunmeng.basiccomponent.titan.b
                    public void onConnectionChanged(int i2) {
                        Message0 message0 = new Message0("ANT_ONLINE_STATE_CHANGED");
                        message0.put("online", Boolean.valueOf(com.xunmeng.basiccomponent.titan.i.aa()));
                        MessageCenter.getInstance().send(message0);
                        PLog.logI("TitanHelper", "titan process, titan connect status: " + i2, "0");
                        if (52 == i2 || 51 == i2) {
                            if (!com.xunmeng.basiccomponent.titan.service.a.f2580a) {
                                b.m(context);
                            }
                            a.q(SystemClock.elapsedRealtime());
                        }
                    }

                    @Override // com.xunmeng.basiccomponent.titan.b
                    public void onLocalSocketChanged(String str, int i2) {
                    }
                });
                f.d();
                l();
                i();
            }
            a.l().m();
            com.aimi.android.common.http.nova.a.c();
            com.xunmeng.basiccomponent.titan.i.R(com.aimi.android.common.build.b.c, new com.xunmeng.basiccomponent.titan.h() { // from class: com.xunmeng.pinduoduo.longlink.b.5
                @Override // com.xunmeng.basiccomponent.titan.h
                public void b(TitanPushProfile titanPushProfile) {
                    if (Router.hasRoute("push_profile_monitor")) {
                        ((IPushProfileMonitor) Router.build("push_profile_monitor").getGlobalService(IPushProfileMonitor.class)).recordPushInfo(titanPushProfile);
                    } else {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Rn", "0");
                    }
                }

                @Override // com.xunmeng.basiccomponent.titan.h
                public void c(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3, String str, long j) {
                    RequestTimeCostMonitor.j().k(str, j, map, map2, map3);
                    com.xunmeng.pinduoduo.ap.a.j(str, map3);
                }

                @Override // com.xunmeng.basiccomponent.titan.h
                public void a(com.xunmeng.basiccomponent.titan.e.c cVar) {
                }
            });
            if (f()) {
                com.xunmeng.basiccomponent.titan.i.h(new com.xunmeng.basiccomponent.titan.push.c() { // from class: com.xunmeng.pinduoduo.longlink.b.6
                    @Override // com.xunmeng.basiccomponent.titan.push.c
                    public void h(String str, boolean z3) {
                        if (com.xunmeng.basiccomponent.titan.i.ak()) {
                            if (Router.hasRoute("push_profile_monitor")) {
                                ((IPushProfileMonitor) Router.build("push_profile_monitor").getGlobalService(IPushProfileMonitor.class)).pushMessageRecved(str);
                            } else {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Rn", "0");
                            }
                        }
                    }
                });
                com.xunmeng.basiccomponent.titan.i.l();
                com.xunmeng.basiccomponent.titan.i.m(new com.xunmeng.basiccomponent.titan.b() { // from class: com.xunmeng.pinduoduo.longlink.b.7
                    @Override // com.xunmeng.basiccomponent.titan.b
                    public void onConnectionChanged(int i2) {
                        Message0 message0 = new Message0("ANT_ONLINE_STATE_CHANGED");
                        message0.put("online", Boolean.valueOf(com.xunmeng.basiccomponent.titan.i.aa()));
                        MessageCenter.getInstance().send(message0);
                        PLog.logI("TitanHelper", "main process, titan connect status: " + i2, "0");
                        if (i2 != 52 && i2 != 51) {
                            if (i2 == 4 && com.xunmeng.basiccomponent.titan.j.this.A == 0) {
                                com.xunmeng.basiccomponent.titan.j.this.A = SystemClock.elapsedRealtime();
                            }
                        } else if (com.xunmeng.basiccomponent.titan.j.this.B == 0) {
                            com.xunmeng.basiccomponent.titan.j.this.B = SystemClock.elapsedRealtime();
                            b.h(false);
                        }
                    }

                    @Override // com.xunmeng.basiccomponent.titan.b
                    public void onLocalSocketChanged(String str, int i2) {
                        PLog.logI("TitanHelper", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "localIp:%s,localPort:%d", str, Integer.valueOf(i2)), "0");
                        com.aimi.android.common.e.b.a().j(str);
                        com.aimi.android.common.e.b.a().l(String.valueOf(i2));
                    }
                });
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073RG\u0005\u0007%s", "0", true);
                com.xunmeng.pinduoduo.nova_adaptor.a.a(context);
            }
            h.a();
            if (com.xunmeng.pinduoduo.bridge.a.e()) {
                if (Router.hasRoute("nova_debug_config_provider")) {
                    ((INovaDebugConfigProvider) Router.build("nova_debug_config_provider").getGlobalService(INovaDebugConfigProvider.class)).setHostDebugIps();
                } else {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00073S6", "0");
                }
            }
            j.e();
            jVar.x = SystemClock.elapsedRealtime();
            h(false);
        }
    }

    public static void h(final boolean z2) {
        final com.xunmeng.basiccomponent.titan.j jVar = com.xunmeng.basiccomponent.titan.k.f2546a;
        if (!jVar.y && com.aimi.android.common.build.b.i()) {
            if ((jVar.x > 0 && jVar.B > 0) || z2) {
                jVar.y = true;
                com.xunmeng.pinduoduo.net_interface.hera.c.a().post("RequestTimeCostMonitor#requestEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.b.8
                    /* JADX WARN: Removed duplicated region for block: B:101:0x0284 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:104:0x029c  */
                    /* JADX WARN: Removed duplicated region for block: B:108:0x02ab A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:111:0x02c3  */
                    /* JADX WARN: Removed duplicated region for block: B:115:0x02d2 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:118:0x02ea  */
                    /* JADX WARN: Removed duplicated region for block: B:122:0x02f9 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:125:0x0311  */
                    /* JADX WARN: Removed duplicated region for block: B:129:0x0320 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:132:0x0338  */
                    /* JADX WARN: Removed duplicated region for block: B:136:0x0347 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:139:0x0363  */
                    /* JADX WARN: Removed duplicated region for block: B:143:0x0450 A[Catch: all -> 0x047b, TRY_LEAVE, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0125 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x013d  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x014c A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x0164  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x0173 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x018b  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x019a A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x01b2  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x01c1 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x01d9  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x01e8 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0200  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x020f A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x0227  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x0236 A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x024e  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x025d A[Catch: all -> 0x047b, TryCatch #2 {all -> 0x047b, blocks: (B:31:0x0104, B:33:0x010a, B:36:0x011b, B:38:0x0125, B:40:0x0133, B:43:0x0142, B:45:0x014c, B:47:0x015a, B:50:0x0169, B:52:0x0173, B:54:0x0181, B:57:0x0190, B:59:0x019a, B:61:0x01a8, B:64:0x01b7, B:66:0x01c1, B:68:0x01cf, B:71:0x01de, B:73:0x01e8, B:75:0x01f6, B:78:0x0205, B:80:0x020f, B:82:0x021d, B:85:0x022c, B:87:0x0236, B:89:0x0244, B:92:0x0253, B:94:0x025d, B:96:0x026b, B:99:0x027a, B:101:0x0284, B:103:0x0292, B:106:0x02a1, B:108:0x02ab, B:110:0x02b9, B:113:0x02c8, B:115:0x02d2, B:117:0x02e0, B:120:0x02ef, B:122:0x02f9, B:124:0x0307, B:127:0x0316, B:129:0x0320, B:131:0x032e, B:134:0x033d, B:136:0x0347, B:138:0x0355, B:141:0x0369, B:143:0x0450), top: B:159:0x0104 }] */
                    /* JADX WARN: Removed duplicated region for block: B:97:0x0275  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            Method dump skipped, instructions count: 1184
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.longlink.b.AnonymousClass8.run():void");
                    }
                });
            }
        }
    }

    public static void i() {
        C = new com.xunmeng.pinduoduo.app_status.d() { // from class: com.xunmeng.pinduoduo.longlink.b.9
            @Override // com.xunmeng.pinduoduo.app_status.d
            public void a() {
                com.xunmeng.basiccomponent.titan.jni.a.k(true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ri", "0");
            }

            @Override // com.xunmeng.pinduoduo.app_status.d
            public void b() {
                com.xunmeng.basiccomponent.titan.jni.a.k(false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rx", "0");
            }

            @Override // com.xunmeng.pinduoduo.app_status.d
            public void c() {
                com.xunmeng.pinduoduo.app_status.e.a(this);
            }
        };
        com.xunmeng.pinduoduo.app_status.a.b().d(C);
        boolean c2 = com.xunmeng.pinduoduo.app_status.a.b().c();
        com.xunmeng.basiccomponent.titan.jni.a.k(c2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073S8\u0005\u0007%s", "0", Boolean.valueOf(c2));
    }

    public static void k() {
        u = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.longlink.b.2
            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(final Message0 message0) {
                ThreadRegistry.dispatchToBackgroundThread(new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.b.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject jSONObject = message0.payload;
                        if (jSONObject != null) {
                            int optInt = jSONObject.optInt("biz_type");
                            TitanPushBizInfo titanPushBizInfo = (TitanPushBizInfo) com.xunmeng.pinduoduo.basekit.http.gmonitor.a.f8772a.fromJson(jSONObject.optString("msg"), (Class<Object>) TitanPushBizInfo.class);
                            Logger.logI("TitanHelper", "backupPushMessageReceiver received biz_type=" + optInt + " msg length=" + titanPushBizInfo.getPayloadLength(), "0");
                            if (titanPushBizInfo.getMsgId() != null && titanPushBizInfo.getPayload() != null && titanPushBizInfo.getPayload().length > 0) {
                                HashMap hashMap = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "biz_type", optInt + com.pushsdk.a.d);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", "received");
                                ITracker.PMMReport().customReport(new c.a().q(90145L).l(hashMap).v());
                                com.xunmeng.basiccomponent.titan.push.g.f(optInt, titanPushBizInfo);
                                return;
                            }
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073R8", "0");
                    }
                });
            }
        };
        MessageCenter.getInstance().register(u, "backup_push_message");
    }

    public static void l() {
        HandlerBuilder.shareHandler(ThreadBiz.Network).postDelayed("TitanHelper#registPowerModeBroadcastReceiver", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.b.3
            @Override // java.lang.Runnable
            public void run() {
                boolean z2;
                boolean z3;
                try {
                    PowerManager powerManager = (PowerManager) NewBaseApplication.getContext().getSystemService("power");
                    if (powerManager != null) {
                        if (Build.VERSION.SDK_INT >= 23) {
                            z2 = powerManager.isDeviceIdleMode();
                        } else {
                            z2 = false;
                        }
                        if (Build.VERSION.SDK_INT >= 21) {
                            z3 = powerManager.isPowerSaveMode();
                        } else {
                            z3 = false;
                        }
                        Logger.logI("TitanHelper", "init updatePowerStatus:dozeMode:" + z2 + " powerSaveMode:" + z3, "0");
                        com.xunmeng.basiccomponent.titan.i.W(z2, z3);
                    }
                } catch (Throwable th) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rq\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
                }
                IntentFilter intentFilter = new IntentFilter();
                if (Build.VERSION.SDK_INT >= 23) {
                    intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                }
                if (intentFilter.countActions() > 0) {
                    Logger.logI("TitanHelper", "registPowerModeBroadcastReceiver with action:" + intentFilter.countActions(), "0");
                    n.a(NewBaseApplication.getContext(), b.c, intentFilter);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073RU", "0");
            }
        }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
    }

    public static void m(Context context) {
        try {
            String g = com.aimi.android.common.auth.b.g();
            boolean a2 = AppUtils.a(context);
            String str = "app_on_top:" + a2;
            if (com.xunmeng.basiccomponent.titan.i.ae() != null) {
                com.xunmeng.basiccomponent.titan.i.ae().m(ETitanAppEventType.kAppEventInvoke, -1, str);
                D(a2);
            } else {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073T9", "0");
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ta\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", g, Boolean.valueOf(a2), PddActivityThread.currentProcessName());
        } catch (Exception e) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Tc\u0005\u0007%s", "0", Log.getStackTraceString(e));
        }
    }

    static /* synthetic */ int s() {
        int i = f17228a;
        f17228a = i + 1;
        return i;
    }

    private static void D(boolean z2) {
        int i;
        if (AbTest.instance().isFlowControl("ab_monitor_app_status_kv_4680", true)) {
            if (z2) {
                i = 3;
            } else {
                i = 4;
            }
            if (e()) {
                i += 10;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "metricId", String.valueOf(i));
            ITracker.PMMReport().customReport(new c.a().q(90550L).l(hashMap).v());
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Sx", "0");
        }
        if (AbTest.instance().isFlowControl("ab_monitor_app_status_cmtv_4680", true)) {
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "app_on_top", com.pushsdk.a.d + z2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "invoke_task_type", "app_on_top");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "is_new_proto", "true");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "process_name", PddActivityThread.currentProcessName());
            ITracker.cmtKV().K(10100L, hashMap2);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073SC", "0");
    }

    public static boolean e() {
        String currentProcessName = PddActivityThread.currentProcessName();
        String currentPackageName = PddActivityThread.currentPackageName();
        if (!TextUtils.isEmpty(currentPackageName) && !TextUtils.isEmpty(currentProcessName)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(currentProcessName, currentPackageName + ":titan");
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073R9\u0005\u0007%s\u0005\u0007%s", "0", currentPackageName, currentProcessName);
        return false;
    }

    public static boolean f() {
        String currentProcessName = PddActivityThread.currentProcessName();
        String currentPackageName = PddActivityThread.currentPackageName();
        if (!TextUtils.isEmpty(currentPackageName) && !TextUtils.isEmpty(currentProcessName)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(currentPackageName, currentProcessName);
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073Rb\u0005\u0007%s\u0005\u0007%s", "0", currentPackageName, currentProcessName);
        return true;
    }

    public static void n() {
        if (com.aimi.android.common.build.b.j() && com.xunmeng.pinduoduo.e.e.c("ab_ignore_request_device_info", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073TL", "0");
        } else {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("TitanHelper#requestDeviceInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.b.4
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.basiccomponent.titan.e.b b2 = com.xunmeng.pinduoduo.longlink.a.a.b();
                    b.s();
                    if (b.f17228a > 4) {
                        return;
                    }
                    if (TextUtils.isEmpty(b2.f2533a)) {
                        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).postDelayed("TitanHelper#requestDeviceInfo_delay", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.b.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                b.n();
                            }
                        }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
                        return;
                    }
                    if (com.aimi.android.common.build.b.i() || com.aimi.android.common.build.b.k() || com.xunmeng.pinduoduo.e.e.c("ab_enable_other_proc_appinfo_change", false)) {
                        com.xunmeng.basiccomponent.titan.i.l();
                    }
                    com.xunmeng.basiccomponent.titan.i.af(b2.f2533a);
                    if (b.f17228a > 1) {
                        com.xunmeng.basiccomponent.b.b.g(b.o(0));
                    }
                }
            });
        }
    }

    public static StShardInfo o(int i) {
        String str;
        String g = com.aimi.android.common.auth.b.g();
        if (!TextUtils.isEmpty(g)) {
            str = GroupMemberFTSPO.UID;
        } else {
            g = com.xunmeng.pinduoduo.basekit.a.b.b().e();
            if (g == null) {
                g = com.pushsdk.a.d;
            }
            str = "pdd_id";
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073TN\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, g, Integer.valueOf(i));
        return new StShardInfo(str, g, com.pushsdk.a.d, new ArrayList());
    }

    public static com.xunmeng.basiccomponent.titan.e.a p() {
        return new com.xunmeng.basiccomponent.titan.e.a(com.aimi.android.common.auth.b.g(), com.aimi.android.common.auth.b.f(), com.aimi.android.common.auth.b.n(), com.pushsdk.a.d);
    }

    public static void q() {
        com.xunmeng.basiccomponent.titan.i.X();
    }
}
