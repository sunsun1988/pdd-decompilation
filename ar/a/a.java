package com.xunmeng.pinduoduo.ar.a;

import android.os.SystemClock;
import com.aimi.android.common.util.k;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static String e = null;
    private static boolean f = true;
    private static volatile boolean g;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.ar.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0449a {
        void d(boolean z);
    }

    public static boolean a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ju", "0");
        return d();
    }

    public static synchronized boolean b(String str) {
        String str2;
        String str3;
        String str4;
        synchronized (a.class) {
            boolean z = true;
            if (g) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jv", "0");
                return true;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (d()) {
                if (!h("pdd_j2v8") || !h("PDDScriptXV8")) {
                    z = false;
                }
                if (z) {
                    str2 = "0";
                } else {
                    str2 = "2";
                }
            } else {
                str2 = "1";
                z = false;
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            HashMap hashMap = new HashMap(8);
            l.I(hashMap, "BizId", str);
            l.I(hashMap, "Event", str2);
            if (f) {
                str3 = "1";
            } else {
                str3 = "0";
            }
            l.I(hashMap, "FirstTime", str3);
            if (!z && (str4 = e) != null) {
                l.I(hashMap, "So", str4);
            }
            HashMap hashMap2 = new HashMap(2);
            l.I(hashMap2, "CostTime", Float.valueOf((float) elapsedRealtime2));
            j(90630L, hashMap, null, null, hashMap2);
            if (z) {
                f = false;
            }
            g = z;
            return z;
        }
    }

    public static void c(boolean z, final InterfaceC0449a interfaceC0449a) {
        if (interfaceC0449a == null) {
            return;
        }
        if (d()) {
            interfaceC0449a.d(true);
        } else {
            d.i(Arrays.asList("PDDScriptXV8", "pdd_j2v8"), new d.a() { // from class: com.xunmeng.pinduoduo.ar.a.a.1
                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onFailed(String str, String str2) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074JM\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                    InterfaceC0449a.this.d(false);
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onReady(String str) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Js\u0005\u0007%s", "0", str);
                    if (a.d()) {
                        InterfaceC0449a.this.d(true);
                    }
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onLocalSoCheckEnd(boolean z2, List list) {
                    v.a(this, z2, list);
                }
            }, z);
        }
    }

    public static boolean d() {
        if (i("PDDScriptXV8") && i("pdd_j2v8")) {
            return true;
        }
        return false;
    }

    private static boolean h(String str) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074JI\u0005\u0007%s", "0", str);
        } catch (Throwable unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074K3\u0005\u0007%s", "0", str);
            e = str;
        }
        if (AbTest.instance().isFlowControl("ab_scriptx_enable_so_md5_check_63400", false)) {
            long currentTimeMillis = System.currentTimeMillis();
            if (k.s(NewBaseApplication.getContext(), str, true)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074JJ\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                k.n(NewBaseApplication.getContext(), str);
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074K2\u0005\u0007%s", "0", str);
            return false;
        }
        k.n(NewBaseApplication.getContext(), str);
        return true;
    }

    private static void j(long j, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3, Map<String, Float> map4) {
        ITracker.PMMReport().customReport(new c.a().q(j).l(map).n(map2).o(map3).p(map4).v());
        Logger.logI("ScriptXSoLoader", "reportPMM, groupId:%d, tagMap:" + map + ", longMap:" + map3 + ", floatMap:" + map4 + ", stringMap:" + map2, "0", Long.valueOf(j));
    }

    private static boolean i(String str) {
        boolean r = k.r(NewBaseApplication.getContext(), str);
        if (!r) {
            e = str;
        }
        return r;
    }
}
