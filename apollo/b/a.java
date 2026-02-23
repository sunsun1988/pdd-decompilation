package com.xunmeng.pinduoduo.apollo.b;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.internal.UpdateManager;
import com.xunmeng.pinduoduo.arch.config.internal.util.c;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a l;
    private final Object o = new Object();
    private final Object p = new Object();
    private final Object q = new Object();
    private boolean r = false;
    private boolean s = false;
    private AtomicBoolean t = new AtomicBoolean();
    private Map<String, InterfaceC0380a> u = new ConcurrentHashMap();
    private File n = PddActivityThread.getApplication().getFilesDir();
    private com.xunmeng.pinduoduo.mmkv.a m = MMKVCompat.m(MMKVModuleSource.BS, "migrate_status", true);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apollo.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0380a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6760a;
        public String b;

        public b(boolean z, String str) {
            this.f6760a = z;
            this.b = str;
        }
    }

    public boolean i(String str, String str2, String str3, com.xunmeng.pinduoduo.mmkv.a aVar, AtomicReference<com.xunmeng.pinduoduo.mmkv.a> atomicReference, boolean z) {
        if (!z && c.f8232a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Yg", "0");
            if (this.r && g(str)) {
                synchronized (this.o) {
                    E(str, str2, str3, aVar, atomicReference);
                }
                return true;
            } else if (this.s && D(str)) {
                synchronized (this.o) {
                    E(str, str2, str3, aVar, atomicReference);
                }
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public boolean j(String str, String str2, long j, com.xunmeng.pinduoduo.mmkv.a aVar, AtomicReference<com.xunmeng.pinduoduo.mmkv.a> atomicReference, boolean z) {
        if (z) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Yh", "0");
        if (D(str) && this.s) {
            synchronized (this.p) {
                aVar.putLong(str2, j);
                if (atomicReference == null) {
                    return true;
                }
                Logger.logI("MMKVMigrateTask", "put long moduleId: " + str + " newMMKV.get(): " + atomicReference.get(), "0");
                if (atomicReference.get() != null) {
                    atomicReference.get().putLong(str2, j);
                }
                return true;
            }
        }
        return false;
    }

    private void A() {
        if (C("exp_common_data")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071X5", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071X6", "0");
        synchronized (this.p) {
            this.s = true;
            com.xunmeng.pinduoduo.mmkv.a m = MMKVCompat.m(MMKVModuleSource.BS, "exp_common_data", true);
            com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("exp_common_data", true, "BS");
            String e = com.xunmeng.pinduoduo.arch.foundation.c.c().e().e();
            m.putLong("key_monica_version", d.e("key_monica_version"));
            m.putString("KEY_AB_UPGRADED_FOR_APP_VER_" + e, d.b("KEY_AB_UPGRADED_FOR_APP_VER_" + e));
            y("exp_common_data");
            x("exp_common_data");
            this.s = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Xr", "0");
    }

    private void B() {
        if (C("mango-config")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Xs", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071XD", "0");
        synchronized (this.o) {
            this.r = true;
            com.xunmeng.pinduoduo.mmkv.a m = MMKVCompat.m(MMKVModuleSource.BS, "mango-config", true);
            com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("mango-config", true, "BS");
            String e = com.xunmeng.pinduoduo.arch.foundation.c.c().e().e();
            m.putString("abworker_ab_header_ver", d.getString("abworker_ab_header_ver", null));
            m.putString("abworker_data_uid", d.getString("abworker_data_uid", null));
            m.putString("ab_exp_worker_data_uid", d.getString("ab_exp_worker_data_uid", null));
            m.putString("cur_uid", d.getString("cur_uid", null));
            m.putString("mango.local_config_version", d.getString("mango.local_config_version", null));
            m.putString("KEY_INITIALIZER_DONE_FOR_" + e, d.getString("abworker_ab_header_ver" + e, null));
            m.putString("ab_update_time", d.getString("ab_update_time", null));
            m.putString("ab_exp_update_time", d.getString("ab_exp_update_time", null));
            m.putString("ab_digest", d.getString("ab_digest", null));
            m.putString("exp_ab_digest", d.getString("exp_ab_digest", null));
            m.putString("updateConfigTime", d.getString("updateConfigTime", null));
            String str = "KEY_LOCAL_PROPERTY_PREFIX_" + UpdateManager.ResourceType.MONICA;
            m.putString(str + UpdateManager.LocalProperty.PDD_ID, d.getString(str + UpdateManager.LocalProperty.PDD_ID, null));
            m.putString(str + UpdateManager.LocalProperty.APP_VERSION, d.getString(str + UpdateManager.LocalProperty.APP_VERSION, null));
            m.putString(str + UpdateManager.LocalProperty.CHANNEL, d.getString(str + UpdateManager.LocalProperty.CHANNEL, null));
            m.putString(str + UpdateManager.LocalProperty.CITY, d.getString(str + UpdateManager.LocalProperty.CITY, null));
            m.putString(str + UpdateManager.LocalProperty.MONICA_VERSION, d.getString(str + UpdateManager.LocalProperty.MONICA_VERSION, null));
            m.putString(str + UpdateManager.LocalProperty.ROM_VERSION, d.getString(str + UpdateManager.LocalProperty.ROM_VERSION, null));
            m.putString(str + UpdateManager.LocalProperty.UID, d.getString(str + UpdateManager.LocalProperty.UID, null));
            y("mango-config");
            x("mango-config");
            this.r = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071XW", "0");
    }

    private boolean C(String str) {
        return this.m.g(str);
    }

    private boolean D(String str) {
        return l.R("exp_common_data", str);
    }

    private void F(boolean z, String str, String str2) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            l.I(hashMap, "module_id", str);
            l.I(hashMap2, Consts.ERROR_MSG, str2);
        }
        l.I(hashMap, "migrate_status", String.valueOf(z));
        ITracker.PMMReport().customReport(new c.a().q(20050L).l(hashMap).n(hashMap2).v());
    }

    public static a a() {
        if (l == null) {
            synchronized (a.class) {
                if (l == null) {
                    l = new a();
                }
            }
        }
        return l;
    }

    private void v(String str, InterfaceC0380a interfaceC0380a) {
        if (this.u.containsKey(str)) {
            return;
        }
        l.I(this.u, str, interfaceC0380a);
    }

    private void x(String str) {
        this.m.putBoolean(str, true);
    }

    private void y(String str) {
        InterfaceC0380a interfaceC0380a = (InterfaceC0380a) l.h(this.u, str);
        if (interfaceC0380a != null) {
            interfaceC0380a.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    private boolean z(File file, File file2) {
        FileInputStream fileInputStream;
        boolean z;
        FileOutputStream fileOutputStream = 0;
        try {
            try {
                byte[] bArr = new byte[1024];
                fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    while (true) {
                        try {
                            fileOutputStream = -1;
                            if (fileInputStream.read(bArr) == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr);
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            Logger.e("MMKVMigrateTask", "migrateData exception", e);
                            z = false;
                            g.d(fileOutputStream);
                            fileOutputStream = fileOutputStream;
                            g.d(fileInputStream);
                            return z;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            g.d(fileOutputStream);
                            g.d(fileInputStream);
                            throw th;
                        }
                    }
                    z = true;
                    g.d(fileOutputStream2);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            g.d(fileInputStream);
            return z;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void b(final AtomicReference<com.xunmeng.pinduoduo.mmkv.a> atomicReference, final String str, final boolean z) {
        if (!com.xunmeng.pinduoduo.arch.config.internal.util.c.f8232a) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Wo", "0");
            return;
        }
        if (C(str)) {
            Logger.logI("MMKVMigrateTask", "checkAndMigrateMMKV has migrated moduleId: " + str, "0");
            atomicReference.set(MMKVCompat.m(MMKVModuleSource.BS, str, z));
        } else {
            v(str, new InterfaceC0380a(this, str, atomicReference, z) { // from class: com.xunmeng.pinduoduo.apollo.b.b
                private final a b;
                private final String c;
                private final AtomicReference d;
                private final boolean e;

                @Override // com.xunmeng.pinduoduo.apollo.b.a.InterfaceC0380a
                public void a() {
                    this.b.k(this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = str;
                    this.d = atomicReference;
                    this.e = z;
                }
            });
        }
        if (!this.t.compareAndSet(false, true)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Wp", "0");
            return;
        }
        c();
        if (!this.t.compareAndSet(true, false)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Wq", "0");
        }
    }

    public void c() {
        HandlerBuilder.shareHandler(ThreadBiz.BS).postDelayed("Apollo#migrateData", new Runnable() { // from class: com.xunmeng.pinduoduo.apollo.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (!m.j().x("ab_migrate_old_module_data", false)) {
                    return;
                }
                int e = a.this.e();
                if (e > 0) {
                    HandlerBuilder.shareHandler(ThreadBiz.BS).postDelayed("Apollo#migrateDataDelay", new Runnable() { // from class: com.xunmeng.pinduoduo.apollo.b.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.d();
                        }
                    }, e * 1000);
                } else {
                    a.this.d();
                }
            }
        }, 30000L);
    }

    public void d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wr", "0");
        b w = w("mango_ab", "BS_mango_ab", 1);
        if (!w.f6760a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ws", "0");
            F(false, "mango_ab", w.b);
            return;
        }
        b w2 = w("mango-config-kv", "BS_mango-config-kv", 2);
        if (!w2.f6760a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wt", "0");
            F(false, "mango-config-kv", w2.b);
        } else if (!w("mango_ab_exp", "BS_mango_ab_exp", 3).f6760a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wu", "0");
            F(false, "mango_ab_exp", w2.b);
        } else {
            A();
            B();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Wv", "0");
        }
    }

    public boolean f(File file, File file2) {
        if (file == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071WR", "0");
            return false;
        }
        return StorageApi.b(file, file2, "com.xunmeng.pinduoduo.apollo.c.a_1");
    }

    public boolean g(String str) {
        return l.R("mango-config", str);
    }

    public void h(String str, AtomicReference<com.xunmeng.pinduoduo.mmkv.a> atomicReference, boolean z) {
        if (z) {
            return;
        }
        Logger.logI("MMKVMigrateTask", "checkAndCreateNewMMKV not use new module, moduleId: " + str, "0");
        if (!com.xunmeng.pinduoduo.arch.config.internal.util.c.f8232a && C(str) && atomicReference.get() == null) {
            Logger.logI("MMKVMigrateTask", "checkAndCreateNewMMKV create new mmkv: " + str, "0");
            synchronized (this.q) {
                if (atomicReference.get() == null) {
                    atomicReference.set(MMKVCompat.m(MMKVModuleSource.BS, str, true));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str, AtomicReference atomicReference, boolean z) {
        Logger.logI("MMKVMigrateTask", "checkAndMigrateMMKV call back moduleId: " + str, "0");
        atomicReference.set(MMKVCompat.m(MMKVModuleSource.BS, str, z));
        if (g(str)) {
            F(true, null, null);
        }
    }

    private a() {
    }

    private void E(String str, String str2, String str3, com.xunmeng.pinduoduo.mmkv.a aVar, AtomicReference<com.xunmeng.pinduoduo.mmkv.a> atomicReference) {
        aVar.putString(str2, str3);
        if (atomicReference == null) {
            return;
        }
        Logger.logI("MMKVMigrateTask", "put string moduleId: " + str + " newMMKV.get(): " + atomicReference.get(), "0");
        if (atomicReference.get() != null) {
            atomicReference.get().putString(str2, str3);
        }
    }

    private b w(String str, String str2, int i) {
        if (C(str)) {
            Logger.logW("MMKVMigrateTask", "migrateData migrate complete " + str + " newFileName: " + str2, "0");
            return new b(true, "hasMigrated");
        }
        m j = m.j();
        synchronized (j.X(i)) {
            if (j.W(i)) {
                Logger.logW("MMKVMigrateTask", "migrateData is updating oldFileName" + str + " newFileName: " + str2, "0");
                return new b(false, "is updating");
            }
            m.Z(true, i);
            Logger.logI("MMKVMigrateTask", "migrateData start migrate oldFileName" + str + " newFileName: " + str2, "0");
            File file = this.n;
            StringBuilder sb = new StringBuilder();
            sb.append("mmkv/");
            sb.append(str);
            File file2 = new File(file, sb.toString());
            File file3 = this.n;
            File file4 = new File(file3, "mmkv/" + str + ".crc");
            File file5 = this.n;
            File file6 = new File(file5, "mmkv/" + str2 + ".tmp");
            File file7 = this.n;
            File file8 = new File(file7, "mmkv/" + str2 + ".crc.tmp");
            File file9 = this.n;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("mmkv/");
            sb2.append(str2);
            File file10 = new File(file9, sb2.toString());
            File file11 = this.n;
            File file12 = new File(file11, "mmkv/" + str2 + ".crc");
            if (!z(file2, file6)) {
                m.Z(false, i);
                Logger.logW("MMKVMigrateTask", "migrateData fileCopy copy failed oldFileName" + str + " newFileName: " + str2, "0");
                return new b(false, "data file copy failed");
            } else if (!z(file4, file8)) {
                m.Z(false, i);
                Logger.logW("MMKVMigrateTask", "migrateData fileCopy copy failed oldFileName" + str + " newFileName: " + str2, "0");
                return new b(false, "crc file copy failed");
            } else {
                synchronized (j.X(i)) {
                    if (j.W(i)) {
                        m.Z(false, i);
                        Logger.logW("MMKVMigrateTask", "migrateData is updating oldFileName" + str + " newFileName: " + str2, "0");
                        return new b(false, "copy finish check is migrating");
                    } else if (!f(file8, file12)) {
                        m.Z(false, i);
                        Logger.logI("MMKVMigrateTask", "migrateData rename crc failed" + str + " newFileName: " + str2, "0");
                        return new b(false, "rename crc failed");
                    } else if (!f(file6, file10)) {
                        m.Z(false, i);
                        Logger.logI("MMKVMigrateTask", "migrateData rename flie failed" + str + " newFileName: " + str2, "0");
                        return new b(false, "rename data file failed");
                    } else {
                        y(str);
                        x(str);
                        m.Z(false, i);
                        Logger.logI("MMKVMigrateTask", "migrateData end migrate oldFileName" + str + " newFileName: " + str2, "0");
                        return new b(true, "migrate success");
                    }
                }
            }
        }
    }

    public int e() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(m.j().t("config.migrate_mmkv_delay_time", "30")) - 30;
    }
}
