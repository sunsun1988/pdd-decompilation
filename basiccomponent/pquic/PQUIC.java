package com.xunmeng.pinduoduo.basiccomponent.pquic;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.util.k;
import com.xunmeng.basiccomponent.connectivity.a.f;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.StHostByNameFromNovaResult;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.dns.IpControlLogic;
import com.xunmeng.pinduoduo.basiccomponent.pquic.base.ConfigStruct;
import com.xunmeng.pinduoduo.basiccomponent.pquic.base.PquicSoManager;
import com.xunmeng.pinduoduo.basiccomponent.pquic.base.l;
import com.xunmeng.pinduoduo.basiccomponent.pquic.event.NetworkEvent;
import com.xunmeng.pinduoduo.basiccomponent.pquic.jni.structure.SessionInfo;
import com.xunmeng.pinduoduo.basiccomponent.pquic.report.PQuicConnectProfile;
import com.xunmeng.pinduoduo.basiccomponent.pquic.task.HttpRequest;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PQUIC {
    private static volatile ModuleStatus j = ModuleStatus.MODULE_NOT_INIT;
    private static long k = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum ModuleStatus {
        MODULE_NOT_INIT,
        MODULE_INITING,
        MODULE_INIT_SUCC,
        MODULE_INIT_FAIL
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void h(long j, long j2, boolean z, com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar);

        void i(long j, com.xunmeng.pinduoduo.basiccomponent.pquic.task.a aVar, com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b extends a {
        void g(long j, com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nt\u0005\u0007%b", "0", Boolean.valueOf(z));
        com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.f(z);
    }

    public static synchronized int a(final Context context) {
        synchronized (PQUIC.class) {
            if (o()) {
                return 0;
            }
            if (j.equals(ModuleStatus.MODULE_INITING)) {
                return -102001;
            }
            if (j.equals(ModuleStatus.MODULE_INIT_FAIL)) {
                return -102005;
            }
            j = ModuleStatus.MODULE_INITING;
            if (k == 0) {
                k = SystemClock.elapsedRealtime();
            }
            final com.xunmeng.pinduoduo.basiccomponent.pquic.report.a aVar = new com.xunmeng.pinduoduo.basiccomponent.pquic.report.a();
            aVar.f8838a = k;
            ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PQUIC#Init", new Runnable(aVar, context) { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.a

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.basiccomponent.pquic.report.a f8821a;
                private final Context b;

                @Override // java.lang.Runnable
                public void run() {
                    PQUIC.i(this.f8821a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8821a = aVar;
                    this.b = context;
                }
            });
            return -102001;
        }
    }

    public static long b(HttpRequest httpRequest, a aVar) {
        long j2;
        int i;
        boolean z;
        boolean z2;
        int i2;
        HttpRequest httpRequest2 = httpRequest;
        long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar = new com.xunmeng.pinduoduo.basiccomponent.pquic.report.c();
        cVar.d = false;
        cVar.e = currentTimeMillis;
        if (aVar == null) {
            return -102004L;
        }
        if (httpRequest2 != null && !TextUtils.isEmpty(httpRequest2.host)) {
            if (!o()) {
                l(aVar, -102001L, cVar);
                return -102001L;
            }
            ConfigStruct.StCCExpConfig f = com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.f();
            if (f != null && !TextUtils.isEmpty(f.remoteIP)) {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(f.remoteIP);
                httpRequest2.preResolvedIPs = arrayList;
                httpRequest2.preResolvedIPsSource = 5;
            }
            if (!com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.g() && httpRequest2.use_redirect && com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.b()) {
                long currentTimeMillis2 = System.currentTimeMillis();
                String e = com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.e(httpRequest2.host);
                if (e != null) {
                    if (e.isEmpty()) {
                        i = 1;
                        j2 = -102003;
                    } else {
                        int T = i.T();
                        boolean m = IpControlLogic.j().m(e);
                        if (T != 2 && (T != 3 || !m)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (T == 3 && f.n(NewBaseApplication.getContext()) && !com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.d()) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        String str = httpRequest2.shardKey;
                        String str2 = httpRequest2.shardValue;
                        String str3 = httpRequest2.bizUnit;
                        List<String> list = httpRequest2.preLoadBizList;
                        if (z2) {
                            i2 = 3;
                        } else {
                            i2 = 1;
                        }
                        StHostByNameFromNovaResult k2 = com.xunmeng.basiccomponent.b.b.k(false, e, str, str2, str3, list, i2, z2, true, 1, 0, false, 0, 0, true, true, false, 0, 4);
                        if (k2 == null) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ml", "0");
                            cVar.f = System.currentTimeMillis() - currentTimeMillis2;
                            l(aVar, -102003L, cVar);
                            return -102003L;
                        }
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00072Mm\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(k2.gslbcache), Integer.valueOf(k2.httpdnscache), Integer.valueOf(k2.uidstate));
                        if (k2.redirect != null && !k2.redirect.isEmpty()) {
                            httpRequest2 = httpRequest;
                            httpRequest2.channelHost = k2.redirect;
                            Logger.logD(com.pushsdk.a.d, "\u0005\u00072Mn\u0005\u0007%s", "0", k2.redirect);
                        } else {
                            httpRequest2 = httpRequest;
                        }
                        if (k2.ips != null && !k2.ips.isEmpty()) {
                            httpRequest2.preResolvedIPs = new ArrayList<>(k2.ips);
                            httpRequest2.preResolvedIPsSource = 1;
                            if (k2.extMap != null) {
                                httpRequest2.novaExtraData = new HashMap<>(k2.extMap);
                            }
                        }
                        cVar.i = k2.gslbcache;
                        cVar.j = k2.httpdnscache;
                        cVar.k = k2.uidstate;
                        cVar.f = System.currentTimeMillis() - currentTimeMillis2;
                    }
                } else {
                    j2 = -102003;
                    i = 1;
                }
                Object[] objArr = new Object[i];
                objArr[0] = httpRequest2.host;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072LT\u0005\u0007%s", "0", objArr);
                l(aVar, j2, cVar);
                return j2;
            }
            cVar.g = System.currentTimeMillis() - currentTimeMillis;
            long currentTimeMillis3 = System.currentTimeMillis();
            long c = com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.c(httpRequest2, aVar instanceof b);
            cVar.h = System.currentTimeMillis() - currentTimeMillis3;
            if (c < 0) {
                Logger.logE("PQUIC", "err:%d", "0", Long.valueOf(c));
                l(aVar, c, cVar);
                return c;
            }
            com.xunmeng.pinduoduo.basiccomponent.pquic.task.d.a().b(c, new com.xunmeng.pinduoduo.basiccomponent.pquic.task.c(c, httpRequest, aVar, cVar));
            com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.d(c);
            return c;
        }
        l(aVar, -102004L, cVar);
        return -102004L;
    }

    private static int m(Context context, com.xunmeng.pinduoduo.basiccomponent.pquic.report.a aVar, long j2) {
        aVar.e = j2;
        boolean b2 = d.b();
        l.a();
        com.xunmeng.pinduoduo.basiccomponent.pquic.task.d.a();
        n();
        aVar.f = SystemClock.elapsedRealtime();
        aVar.g = aVar.f;
        com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.a();
        if (com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.b(b2) < 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072MT", "0");
            return -102003;
        }
        aVar.h = SystemClock.elapsedRealtime();
        aVar.i = aVar.h;
        com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.a();
        aVar.j = SystemClock.elapsedRealtime();
        aVar.k = aVar.j;
        com.xunmeng.pinduoduo.basiccomponent.pquic.a.a.a();
        aVar.l = SystemClock.elapsedRealtime();
        aVar.m = aVar.l;
        com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.m(k.g("titan"));
        aVar.n = SystemClock.elapsedRealtime();
        return 0;
    }

    private static boolean o() {
        if (!j.equals(ModuleStatus.MODULE_INIT_SUCC)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072MZ", "0");
            return false;
        }
        return true;
    }

    public static void c(int i, int i2) {
        if (!o()) {
            return;
        }
        com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.e(i, i2);
    }

    public static void d(final boolean z) {
        if (!o()) {
            return;
        }
        l.a().post("PQUIC#OnForeground", new Runnable(z) { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.b

            /* renamed from: a  reason: collision with root package name */
            private final boolean f8822a;

            @Override // java.lang.Runnable
            public void run() {
                PQUIC.h(this.f8822a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8822a = z;
            }
        });
    }

    public static void e(final PQuicConnectProfile pQuicConnectProfile) {
        if (!o()) {
            return;
        }
        l.a().post("PQUIC#PquicConnectReport", new Runnable() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.PQUIC.1
            @Override // java.lang.Runnable
            public void run() {
                d.c(PQuicConnectProfile.this);
            }
        });
    }

    public static void f(final String str, final SessionInfo sessionInfo) {
        if (!o()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PQUIC#CacheSessionInfo", new Runnable(str, sessionInfo) { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.c

            /* renamed from: a  reason: collision with root package name */
            private final String f8835a;
            private final SessionInfo b;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.basiccomponent.pquic.a.a.b(this.f8835a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8835a = str;
                this.b = sessionInfo;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(com.xunmeng.pinduoduo.basiccomponent.pquic.report.a aVar, Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        aVar.b = elapsedRealtime;
        aVar.c = elapsedRealtime;
        if (!PquicSoManager.c(context)) {
            if (!PquicSoManager.d()) {
                j = ModuleStatus.MODULE_INIT_FAIL;
                return;
            } else {
                j = ModuleStatus.MODULE_NOT_INIT;
                return;
            }
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        aVar.d = elapsedRealtime2;
        int m = m(context, aVar, elapsedRealtime2);
        if (m < 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ny\u0005\u0007%d", "0", Integer.valueOf(m));
            j = ModuleStatus.MODULE_INIT_FAIL;
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072O4", "0");
        j = ModuleStatus.MODULE_INIT_SUCC;
        aVar.o = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.basiccomponent.pquic.report.b.a(aVar);
    }

    private static void l(a aVar, long j2, com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar) {
        cVar.g = System.currentTimeMillis() - cVar.e;
        cVar.b = cVar.g + cVar.h;
        if (cVar.ah == 0) {
            cVar.ah = SystemClock.elapsedRealtime();
        }
        aVar.h(-1L, j2, false, cVar);
    }

    private static void n() {
        NetworkEvent.RegisterNetworkEvent();
    }
}
