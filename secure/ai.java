package com.xunmeng.pinduoduo.secure;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure.ab;
import com.xunmeng.pinduoduo.secure.d.d;
import com.xunmeng.pinduoduo.secure.d.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ai {

    /* renamed from: a  reason: collision with root package name */
    public static int f20529a;
    private static boolean d;

    public static void c() {
        if (d) {
            return;
        }
        d = true;
        ab.b(new ab.a() { // from class: com.xunmeng.pinduoduo.secure.ai.1
            private Map<String, Object> i = new HashMap();
            private byte[] j = {80, 105, 120, 101, 108, 32, 51, 32, 88, 76};
            private byte[] k = {100, 101, 118, 45, 107, 101, 121, 115};
            private byte[] l = {121, 121, 98};
            private byte[] m = {83, 97, 110, 100, 66, 111, 120};
            private byte[] n = {83, 116, 97, 110, 100, 97, 114, 100, 32, 80, 67};

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public boolean e(String str, String str2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074MB\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, str, str2);
                ITracker.PMMReport().customReport(new c.a().q(20001L).n(hashMap).v());
                return true;
            }

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public synchronized int f(final String str) {
                if (!com.aimi.android.common.build.b.i()) {
                    return 2;
                }
                if (com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str)) {
                    com.aimi.android.common.util.k.n(NewBaseApplication.getContext(), str);
                    return 0;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.secure.ai.1.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str2) {
                        try {
                            com.aimi.android.common.util.k.n(NewBaseApplication.getContext(), str);
                        } catch (Throwable th) {
                            Logger.logE("SecureInitHelper", "checkAndLoadSo %s" + th, "0", str);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str2, String str3) {
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list) {
                        com.xunmeng.pinduoduo.dynamic_so.v.a(this, z, list);
                    }
                });
                return 1;
            }

            private Map<String, Object> o() {
                if (this.i.isEmpty()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.i, "isHuawei", Boolean.valueOf(RomOsUtil.o()));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.i, "isMiUI12", Boolean.valueOf(RomOsUtil.s()));
                }
                return this.i;
            }

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public boolean a() {
                if (s.b().d("app_list_control") == 1) {
                    s.b().remove("app_list_control").apply();
                    return true;
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public Object b(String str) {
                return com.xunmeng.pinduoduo.aop_defensor.l.h(o(), str);
            }

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public boolean c(String str, boolean z) {
                return com.xunmeng.pinduoduo.apollo.a.l().s(str, z);
            }

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public boolean d() {
                return AppUtils.a(NewBaseApplication.getContext());
            }

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public String g() {
                return com.xunmeng.pinduoduo.basekit.a.b.b().e();
            }

            @Override // com.xunmeng.pinduoduo.secure.ab.a
            public boolean h() {
                return com.xunmeng.pinduoduo.bridge.a.k();
            }
        });
        ab.d(new d.a() { // from class: com.xunmeng.pinduoduo.secure.ai.2
            @Override // com.xunmeng.pinduoduo.secure.d.d.a
            public String a(String str, String str2) {
                return s.b().getString(str, str2);
            }

            @Override // com.xunmeng.pinduoduo.secure.d.d.a
            public void b(String str, String str2) {
                s.b().putString(str, str2).apply();
            }

            @Override // com.xunmeng.pinduoduo.secure.d.d.a
            public void c(String str) {
                s.b().remove(str).apply();
            }
        });
        ab.c(new e.a() { // from class: com.xunmeng.pinduoduo.secure.ai.3
            @Override // com.xunmeng.pinduoduo.secure.d.e.a
            public void a(String str, String str2, Object... objArr) {
                Logger.logV(str, str2, "0", objArr);
            }

            @Override // com.xunmeng.pinduoduo.secure.d.e.a
            public void b(String str, String str2, Object... objArr) {
                Logger.logD(str, str2, "0", objArr);
            }

            @Override // com.xunmeng.pinduoduo.secure.d.e.a
            public void c(String str, String str2) {
                Logger.logI(str, str2, "0");
            }

            @Override // com.xunmeng.pinduoduo.secure.d.e.a
            public void d(String str, String str2, Object... objArr) {
                Logger.logI(str, str2, "0", objArr);
            }

            @Override // com.xunmeng.pinduoduo.secure.d.e.a
            public void e(String str, String str2) {
                Logger.logW(str, str2, "0");
            }

            @Override // com.xunmeng.pinduoduo.secure.d.e.a
            public void f(String str, String str2, Object... objArr) {
                Logger.logW(str, str2, "0", objArr);
            }

            @Override // com.xunmeng.pinduoduo.secure.d.e.a
            public void g(String str, String str2, Object... objArr) {
                Logger.logE(str, str2, "0", objArr);
            }
        });
    }

    public static void b() {
        ab.e(JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apollo.a.l().y("RiskControl.info_collect_blacklist", "[]"), String.class));
    }
}
