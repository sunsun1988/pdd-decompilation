package com.xunmeng.pinduoduo.service_hook.f;

import android.app.PddActivityThread;
import android.util.Log;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.service_hook.SystemServiceHooker;
import com.xunmeng.pinduoduo.service_hook.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements c.a {
    private boolean d;
    private boolean e;
    private boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(Method method, String str, String str2) {
        HashMap hashMap = new HashMap();
        l.K(hashMap, "stackTrace", Log.getStackTraceString(new Throwable()));
        HashMap hashMap2 = new HashMap();
        l.K(hashMap2, "method", method.getName());
        l.K(hashMap2, "serviceName", str);
        l.K(hashMap2, "aidlClsName", str2);
        ITracker.PMMReport().customReport(new c.a().q(91373L).l(hashMap2).n(hashMap).v());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.service_hook.c.a
    public com.xunmeng.pinduoduo.service_hook.d a(final String str, final String str2, com.xunmeng.pinduoduo.service_hook.d dVar, Object obj, Object obj2, final Method method, Object[] objArr) {
        char c;
        char c2;
        com.xunmeng.pinduoduo.service_hook.d dVar2 = new com.xunmeng.pinduoduo.service_hook.d();
        if (method == null) {
            return dVar2;
        }
        Logger.logI(SystemServiceHooker.TAG, "TelephonyManagerInvocationHandler invoke " + method.getName() + " args " + SystemServiceHooker.arrayToString(objArr), "0");
        if (!com.xunmeng.pinduoduo.market_activity_service.a.a()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Pm", "0");
            dVar2.b(true);
            dVar2.d(null);
            return dVar2;
        }
        if (AbTest.isTrue("ab_adjust_service_hook_strategy_6900", false)) {
            String name = method.getName();
            switch (l.i(name)) {
                case -2105682274:
                    if (l.R(name, "getSimSerialNumber")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1384328005:
                    if (l.R(name, "getAllCellInfo")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1376563046:
                    if (l.R(name, "requestCellInfoUpdateWithWorkSource")) {
                        c2 = '\f';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1107875961:
                    if (l.R(name, "getDeviceId")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -75445954:
                    if (l.R(name, "getImei")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -75334359:
                    if (l.R(name, "getMeid")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 666398025:
                    if (l.R(name, "getDeviceIdWithFeature")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 702848429:
                    if (l.R(name, "getCellLocation")) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 744581599:
                    if (l.R(name, "getServiceStateForSubscriber")) {
                        c2 = 11;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 964598576:
                    if (l.R(name, "getLine1Number")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1783566794:
                    if (l.R(name, "getNeighboringCellInfo")) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1954344473:
                    if (l.R(name, "getSubscriberId")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1979652873:
                    if (l.R(name, "getLine1NumberForDisplay")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    dVar2.b(true);
                    dVar2.d(com.pushsdk.a.d);
                    ThreadPool.getInstance().ioTask(ThreadBiz.BS, "TelephonyManagerInterceptor#intercept", new Runnable(method, str, str2) { // from class: com.xunmeng.pinduoduo.service_hook.f.c

                        /* renamed from: a  reason: collision with root package name */
                        private final Method f20606a;
                        private final String b;
                        private final String c;

                        @Override // java.lang.Runnable
                        public void run() {
                            b.c(this.f20606a, this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20606a = method;
                            this.b = str;
                            this.c = str2;
                        }
                    });
                    break;
                case 7:
                    if (this.d && !b()) {
                        dVar2.b(true);
                        dVar2.d(com.pushsdk.a.d);
                        break;
                    }
                    break;
                case '\b':
                case '\t':
                case '\n':
                    if (this.e && com.xunmeng.pinduoduo.service_hook.e.a()) {
                        dVar2.b(true);
                        dVar2.d(null);
                        break;
                    }
                    break;
            }
        } else {
            String name2 = method.getName();
            switch (l.i(name2)) {
                case -1384328005:
                    if (l.R(name2, "getAllCellInfo")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1376563046:
                    if (l.R(name2, "requestCellInfoUpdateWithWorkSource")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -1107875961:
                    if (l.R(name2, "getDeviceId")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 666398025:
                    if (l.R(name2, "getDeviceIdWithFeature")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 702848429:
                    if (l.R(name2, "getCellLocation")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 744581599:
                    if (l.R(name2, "getServiceStateForSubscriber")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1783566794:
                    if (l.R(name2, "getNeighboringCellInfo")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1979652873:
                    if (l.R(name2, "getLine1NumberForDisplay")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c != 0 && c != 1) {
                if (c != 2) {
                    if ((c == 3 || c == 4 || c == 5) && this.e && com.xunmeng.pinduoduo.service_hook.e.a()) {
                        dVar2.b(true);
                        dVar2.d(null);
                    }
                }
                if (this.d) {
                    dVar2.b(true);
                    dVar2.d(com.pushsdk.a.d);
                }
            } else {
                if (this.f) {
                    dVar2.b(true);
                    dVar2.d(com.pushsdk.a.d);
                }
                if (this.d && !b()) {
                    dVar2.b(true);
                    dVar2.d(com.pushsdk.a.d);
                }
            }
        }
        return dVar2;
    }

    public b(boolean z, boolean z2, boolean z3) {
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    static boolean b() {
        if (PmmCheckPermission.checkSelfPermissionPmm(PddActivityThread.getApplication(), "android.permission.READ_PHONE_STATE", "com.xunmeng.pinduoduo.service_hook.g.b_1", "a") == 0) {
            return true;
        }
        return false;
    }
}
