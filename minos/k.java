package com.xunmeng.pinduoduo.minos;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.minos.v2.b;
import com.xunmeng.pinduoduo.minos_tasks.v2.task.impl.MinosJni;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18147a;
    private static volatile k o;
    public final com.xunmeng.pinduoduo.mmkv.a b;
    public String c;
    public String d;
    private final com.xunmeng.pinduoduo.minos.v2.b.a p;

    public static k e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18147a, true, 22448);
        if (c.f1422a) {
            return (k) c.b;
        }
        if (o == null) {
            synchronized (k.class) {
                if (o == null) {
                    o = new k();
                }
            }
        }
        return o;
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f18147a, false, 22449).f1422a) {
            return;
        }
        if (AbTest.isTrue("ab_minos_detect_crash_6920", false) && e.a().b()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000740P", "0");
        } else {
            com.xunmeng.pinduoduo.dynamic_so.d.h(Collections.singletonList("minosTask"), new d.a() { // from class: com.xunmeng.pinduoduo.minos.k.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18148a;

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onFailed(String str, String str2) {
                    if (com.android.efix.d.c(new Object[]{str, str2}, this, f18148a, false, 22460).f1422a) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "update_result", "fetchSoFail");
                    b.c a2 = com.xunmeng.pinduoduo.minos.v2.b.a();
                    if (a2 != null) {
                        a2.d().b(91461L, hashMap, new HashMap(), new HashMap(), new HashMap());
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000741s", "0");
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onLocalSoCheckEnd(boolean z, List list) {
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list}, this, f18148a, false, 22461).f1422a) {
                        return;
                    }
                    v.a(this, z, list);
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onReady(String str) {
                    if (com.android.efix.d.c(new Object[]{str}, this, f18148a, false, 22447).f1422a) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000740E", "0");
                    try {
                        com.aimi.android.common.util.k.n(NewBaseApplication.getContext(), "minosTask");
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        HashMap hashMap4 = new HashMap();
                        MinosJni.b(hashMap, hashMap2, hashMap3, hashMap4);
                        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "soc_name");
                        String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "ori_soc_name");
                        k.this.b.putString("soc_info_version", k.this.c);
                        k.this.b.putString("soc_name", str2);
                        k.this.b.putString("ori_soc_name", str3);
                        k.this.b.putString("gpu_name", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "gpu_name"));
                        k.this.b.putString("cpu_info_arch", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "cpu_info_arch"));
                        k.this.b.putString("cpu_info_dot", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "cpu_info_dot"));
                        Float f = (Float) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap3, "cpu_coremark_scores");
                        if (f != null) {
                            k.this.b.putFloat("cpu_coremark_scores", f.floatValue());
                        }
                        hashMap.put("soc_info_version", k.this.c);
                        hashMap.put("update_reason", k.this.d);
                        hashMap.put("update_result", "success");
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000740Q\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap.toString(), hashMap2.toString(), hashMap3.toString(), hashMap4.toString());
                        b.c a2 = com.xunmeng.pinduoduo.minos.v2.b.a();
                        if (a2 != null) {
                            a2.d().b(91461L, hashMap, hashMap2, hashMap3, hashMap4);
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000741d", "0");
                    } catch (Throwable th) {
                        HashMap hashMap5 = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap5, "update_result", "loadSoFail");
                        b.c a3 = com.xunmeng.pinduoduo.minos.v2.b.a();
                        if (a3 != null) {
                            a3.d().b(91461L, hashMap5, new HashMap(), new HashMap(), new HashMap());
                        }
                        Logger.i("Minos.SoCInfo", "updateSoCInfo failed: error when load MinosTask so", th);
                    }
                }
            });
        }
    }

    public String g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18147a, false, 22450);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.b.getString("soc_info_version", com.pushsdk.a.d);
    }

    public String h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18147a, false, 22451);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.b.getString("soc_name", com.pushsdk.a.d);
    }

    public String i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18147a, false, 22454);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.b.getString("ori_soc_name", com.pushsdk.a.d);
    }

    public String j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18147a, false, 22456);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.b.getString("gpu_name", com.pushsdk.a.d);
    }

    public String k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18147a, false, 22457);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.b.getString("cpu_info_arch", com.pushsdk.a.d);
    }

    public String l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18147a, false, 22464);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.b.getString("cpu_info_dot", com.pushsdk.a.d);
    }

    public Float m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18147a, false, 22465);
        if (c.f1422a) {
            return (Float) c.b;
        }
        return Float.valueOf(this.b.getFloat("cpu_coremark_scores", -1.0f));
    }

    private k() {
        com.xunmeng.pinduoduo.minos.v2.b.a aVar = new com.xunmeng.pinduoduo.minos.v2.b.a();
        this.p = aVar;
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.BS, "MinosSoCInfo").a(MMKVCompat.ProcessMode.multiProcess).e().f();
        this.b = f;
        String string = f.getString("soc_info_version", com.pushsdk.a.d);
        String stringValue = AbTest.getStringValue("ab_minos_update_soc_info", string);
        this.c = stringValue;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000740F\u0005\u0007%s\u0005\u0007%s", "0", string, stringValue);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(string, this.c) || (!f.contains("cpu_info_arch") && !f.contains("cpu_coremark_scores"))) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(string, this.c)) {
                this.d = "version";
            } else {
                this.d = "mmkv";
            }
            aVar.a(new com.xunmeng.pinduoduo.minos.v2.a(this) { // from class: com.xunmeng.pinduoduo.minos.l
                private final k b;

                @Override // com.xunmeng.pinduoduo.minos.v2.a
                public void a(int i, Object obj) {
                    this.b.n(i, (Void) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        Logger.logI("Minos.SoCInfo", "MMKV SoCInfo: Version: %s, OriSoCName: %s, SoCName: %s, GPUName: %s, CPUArch: %s, CPUDot: %s, Coremark: %f", "0", string, f.getString("ori_soc_name", com.pushsdk.a.d), f.getString("soc_name", com.pushsdk.a.d), f.getString("gpu_name", com.pushsdk.a.d), f.getString("cpu_info_arch", com.pushsdk.a.d), f.getString("cpu_info_dot", com.pushsdk.a.d), Float.valueOf(f.getFloat("cpu_coremark_scores", -1.0f)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(int i, Void r4) {
        ThreadPool.getInstance().computeTask(ThreadBiz.BS, "Minos#SoCInfo", new Runnable(this) { // from class: com.xunmeng.pinduoduo.minos.m

            /* renamed from: a  reason: collision with root package name */
            private final k f18149a;

            @Override // java.lang.Runnable
            public void run() {
                this.f18149a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18149a = this;
            }
        });
    }
}
