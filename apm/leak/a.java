package com.xunmeng.pinduoduo.apm.leak;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.basiccomponent.memorydump.JavaHeapDumper;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6651a;

    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f6651a, true, 20249).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "manualDumpHprof enter.");
        if (!j()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "manualDumpHprof not can dump hprof.");
            return;
        }
        k("FixedCrashIdForManualDump_" + System.currentTimeMillis(), true, false);
        d();
    }

    public static void c(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f6651a, true, 20254).f1422a) {
            return;
        }
        if (!h.t().C()) {
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Leak.Helper", "LeakDetector not running, stop dump!");
            return;
        }
        k(str + "_" + System.currentTimeMillis(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d() {
        int i;
        Map map;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f6651a, true, 20260);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Helper", "checkCachedInfoOnNextLaunchAfterOOM enter.");
        File[] listFiles = new File(d.a(), "oom").listFiles();
        if (listFiles != null && listFiles.length != 0) {
            for (File file : listFiles) {
                if (file != null) {
                    String name = file.getName();
                    File file2 = new File(file, name + ".hprof");
                    if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file2)) {
                        com.xunmeng.pinduoduo.apm.common.utils.d.i(file);
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "checkCachedInfoOnNextLaunchAfterOOM hprof file not exists: " + name);
                    } else {
                        HashMap hashMap = new HashMap();
                        File file3 = new File(file, name + ".extra");
                        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file3) && (map = (Map) com.xunmeng.pinduoduo.apm.common.utils.g.i(com.xunmeng.pinduoduo.apm.common.utils.d.d(com.xunmeng.pinduoduo.aop_defensor.l.H(file3)), TypeToken.get(Map.class))) != null && !map.isEmpty()) {
                            hashMap.putAll(map);
                        }
                        long a2 = com.xunmeng.pinduoduo.apm.common.c.b.a((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "dump_time"));
                        long currentTimeMillis = System.currentTimeMillis();
                        com.xunmeng.pinduoduo.apm.leak.a.f d = b.b().d();
                        if (d != null) {
                            try {
                                d.i(currentTimeMillis, a2);
                            } catch (Exception e) {
                                com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Helper", "observer findOomHprof callback error!", e);
                            }
                        }
                        long j = currentTimeMillis - a2;
                        if (j > 0 && j < 20000) {
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "currentTime - dumpTime < 20000, return.");
                            if (d != null) {
                                try {
                                    d.j(currentTimeMillis, a2);
                                } catch (Exception e2) {
                                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Helper", "observer oomHappenTooClose callback error!", e2);
                                }
                            }
                        } else {
                            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, "hasLeak");
                            if (str != null) {
                                i = com.xunmeng.pinduoduo.aop_defensor.l.R(str, "1");
                            } else {
                                i = 0;
                            }
                            f fVar = new f(file2, hashMap);
                            fVar.b(2);
                            String name2 = file2.getName();
                            e(fVar, System.currentTimeMillis() + "_" + com.xunmeng.pinduoduo.aop_defensor.i.b(name2, 0, name2.indexOf(".hprof")) + "_" + i);
                            com.xunmeng.pinduoduo.apm.common.utils.d.i(file);
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "checkCachedInfoOnNextLaunchAfterOOM exit.");
                            return true;
                        }
                    }
                }
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "checkCachedInfoOnNextLaunchAfterOOM exit.");
            return false;
        }
        com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Helper", "checkCachedInfoOnNextLaunchAfterOOM files is empty.");
        return false;
    }

    public static void f() {
        File a2;
        File[] listFiles;
        if (com.android.efix.d.c(new Object[0], null, f6651a, true, 20269).f1422a || (a2 = d.a()) == null || (listFiles = a2.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            if (file != null) {
                String name = file.getName();
                if (name.endsWith(".hprof")) {
                    long a3 = com.xunmeng.pinduoduo.apm.common.c.b.a(com.xunmeng.pinduoduo.aop_defensor.l.k(com.xunmeng.pinduoduo.aop_defensor.i.b(name, 0, name.indexOf(".hprof")), "_")[0]);
                    if (a3 != 0 && System.currentTimeMillis() - a3 > 604800000) {
                        file.delete();
                    }
                }
            }
        }
        File[] listFiles2 = new File(d.a(), "oom").listFiles();
        if (listFiles2 == null) {
            return;
        }
        for (File file2 : listFiles2) {
            if (file2 != null) {
                String name2 = file2.getName();
                if (!TextUtils.isEmpty(name2)) {
                    String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(name2, "_");
                    if (k.length == 2) {
                        if (System.currentTimeMillis() - com.xunmeng.pinduoduo.apm.common.c.b.a(k[1]) > 604800000) {
                            com.xunmeng.pinduoduo.apm.common.utils.d.i(file2);
                        }
                    }
                }
            }
        }
    }

    public static void g() {
        File a2;
        File[] listFiles;
        if (com.android.efix.d.c(new Object[0], null, f6651a, true, 20296).f1422a || (a2 = d.a()) == null || (listFiles = a2.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.apm.leak.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6652a;

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{file, str}, this, f6652a, false, 20236);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (str == null) {
                    return false;
                }
                return str.startsWith("dump_result_");
            }
        })) == null) {
            return;
        }
        for (File file : listFiles) {
            i(file);
        }
    }

    public static String h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f6651a, true, 20297);
        if (c.f1422a) {
            return (String) c.b;
        }
        File a2 = d.a();
        if (a2 == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "getNeedUploadFilePath fileDir is null. return.");
            return null;
        }
        File[] listFiles = a2.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.apm.leak.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6653a;

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{file, str}, this, f6653a, false, 20237);
                if (c2.f1422a) {
                    return ((Boolean) c2.b).booleanValue();
                }
                if (str == null) {
                    return false;
                }
                return str.startsWith("dump_result_");
            }
        });
        if (listFiles == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "getNeedUploadFilePath files is null. return.");
            return null;
        }
        Arrays.sort(listFiles, new Comparator<File>() { // from class: com.xunmeng.pinduoduo.apm.leak.a.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6654a;

            @Override // java.util.Comparator
            /* renamed from: b */
            public int compare(File file, File file2) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{file, file2}, this, f6654a, false, 20235);
                if (c2.f1422a) {
                    return ((Integer) c2.b).intValue();
                }
                if (file == null || file2 == null) {
                    return 0;
                }
                return file2.getName().compareTo(file.getName());
            }
        });
        for (File file : listFiles) {
            if (i(file)) {
                return com.xunmeng.pinduoduo.aop_defensor.l.H(file);
            }
        }
        return null;
    }

    private static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f6651a, true, 20251);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apm.common.utils.c.l(com.xunmeng.pinduoduo.apm.common.c.h().n()) < 20) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "canDumpHprof not good device return.");
            return false;
        } else if (Build.VERSION.SDK_INT < 26) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "canDumpHprof sdk version < 26, return.");
            return false;
        } else {
            String k = com.xunmeng.pinduoduo.apm.common.c.h().o().k();
            if (!TextUtils.isEmpty(k) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0", k)) {
                if (com.xunmeng.pinduoduo.apm.common.c.h().z() < 600) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "canDumpHprof live time < 30 min.");
                    return false;
                }
                long j = com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("leak_monitor_time", 0L);
                if (j > 0 && System.currentTimeMillis() - j < 259200000) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "canDumpHprof < monitor min interval.");
                    return false;
                } else if (com.xunmeng.pinduoduo.apm.common.utils.c.d() >= 4294967296L) {
                    return true;
                } else {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "canDumpHprof not has enough storage space return.");
                    return false;
                }
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "canDumpHprof userId == 0 return.");
            return false;
        }
    }

    private static void k(String str, boolean z, boolean z2) {
        JavaHeapDumper.DumperType dumperType;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f6651a, true, 20257).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "saveExtraInfoAndDumpHprofAfterOOM enter, crashId: " + str);
        File file = new File(new File(d.a(), "oom"), str);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.apm.leak.LeakHelper#a");
        }
        File file2 = new File(file, str + ".hprof");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (z) {
                dumperType = JavaHeapDumper.DumperType.DUMPER_TYPE_FORK_WAIT;
            } else {
                dumperType = JavaHeapDumper.DumperType.DUMPER_TYPE_FORK_NOT_WAIT;
            }
            JavaHeapDumper.e(dumperType, file2.getPath());
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "hprof file path: " + file2.getPath());
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Leak.Helper", "saveExtraInfoAndDumpHprofAfterOOM dump hprof error.", th);
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "saveExtraInfoAndDumpHprofAfterOOM dump hprof finish, cost: " + (System.currentTimeMillis() - currentTimeMillis));
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            h t = h.t();
            hashMap.putAll(t.H(t.I()));
        } else {
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "internal_no", com.xunmeng.pinduoduo.apm.common.protocol.a.a().e());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "process_name", com.xunmeng.pinduoduo.apm.common.c.h().p());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "dump_time", String.valueOf(currentTimeMillis));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "extraInfo", com.xunmeng.pinduoduo.apm.common.utils.g.f(hashMap2));
        }
        if (z) {
            currentTimeMillis = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dump_time", String.valueOf(currentTimeMillis));
        String f = com.xunmeng.pinduoduo.apm.common.utils.g.f(hashMap);
        if (TextUtils.isEmpty(f)) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.utils.d.a(f.getBytes(), new File(file, str + ".extra"));
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "saveExtraInfoAndDumpHprofAfterOOM save extraInfo finish.");
        if (z2) {
            Runtime.getRuntime().exit(0);
        }
    }

    private static void m() {
        File a2;
        File[] listFiles;
        if (com.android.efix.d.c(new Object[0], null, f6651a, true, 20281).f1422a || (a2 = d.a()) == null || (listFiles = a2.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            if (file != null && file.getName().startsWith("dump_temp_")) {
                file.delete();
            }
        }
    }

    private static String n(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f6651a, true, 20294);
        if (c.f1422a) {
            return (String) c.b;
        }
        return str + ".zip";
    }

    public static String e(f fVar, String str) {
        ZipOutputStream zipOutputStream;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fVar, str}, null, f6651a, true, 20265);
        if (c.f1422a) {
            return (String) c.b;
        }
        File c2 = fVar.c();
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(c2)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "doShrinkHprof hprof file not exist, return.");
            return null;
        }
        long length = c2.length();
        File e = g.e(c2, fVar);
        if (e == null || !com.xunmeng.pinduoduo.aop_defensor.l.G(e)) {
            return null;
        }
        File a2 = d.a();
        File file = new File(a2, n("dump_temp_" + str));
        File file2 = new File(a2, n("dump_result_" + str));
        long currentTimeMillis = System.currentTimeMillis();
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
        } catch (Throwable th) {
            th = th;
            zipOutputStream = null;
        }
        try {
            ZipEntry zipEntry = new ZipEntry("result.info");
            ZipEntry zipEntry2 = new ZipEntry(e.getName());
            zipOutputStream.putNextEntry(zipEntry);
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(zipOutputStream, Charset.forName("UTF-8")));
            printWriter.println("# Resource Canary Result Infomation. THIS FILE IS IMPORTANT FOR THE ANALYZER !!");
            printWriter.println("sdkVersion=" + Build.VERSION.SDK_INT);
            printWriter.println("manufacturer=" + Build.MANUFACTURER);
            printWriter.println("hprofEntry=" + zipEntry2.getName());
            printWriter.println("hprofFileSize=" + (length - 21));
            Map<String, String> d = fVar.d();
            for (String str2 : d.keySet()) {
                printWriter.println(str2 + "=" + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(d, str2)));
            }
            printWriter.flush();
            zipOutputStream.closeEntry();
            zipOutputStream.putNextEntry(zipEntry2);
            l.b(e, zipOutputStream);
            zipOutputStream.closeEntry();
            e.delete();
            l.a(zipOutputStream);
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file2)) {
                file2.delete();
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                file.renameTo(file2);
            }
            m();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", com.xunmeng.pinduoduo.aop_defensor.h.h("process hprof file use total time:%d", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)) + " result: " + file2.getName());
            com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putLong("leak_monitor_time", System.currentTimeMillis()).apply();
            if (l(file2, fVar)) {
                return com.pushsdk.a.d;
            }
            return com.xunmeng.pinduoduo.aop_defensor.l.H(file2);
        } catch (Throwable th2) {
            th = th2;
            try {
                if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                    file.delete();
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.G(file2)) {
                    file2.delete();
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "doShrinkHprofAndReport error: " + Log.getStackTraceString(th));
                e.delete();
                l.a(zipOutputStream);
                return null;
            } catch (Throwable th3) {
                e.delete();
                l.a(zipOutputStream);
                throw th3;
            }
        }
    }

    public static boolean i(File file) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{file}, null, f6651a, true, 20298);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (file == null) {
            return false;
        }
        if (!file.canRead()) {
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Leak.Helper", "cached file cannot read. delete.");
            file.delete();
            return false;
        }
        String name = file.getName();
        int b = g.b(name);
        long length = file.length();
        long d = g.d(b);
        com.xunmeng.pinduoduo.apm.leak.a.f d2 = b.b().d();
        if (length >= d) {
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Leak.Helper", "cached file size too large. delete.");
            file.delete();
            if (d2 != null) {
                try {
                    d2.e(b, length, d);
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Helper", "observer deleteTooLargeHprofZipFile callback error.", e);
                }
            }
            return false;
        }
        long j = 0;
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(name, "_");
        try {
            if (k.length >= 3) {
                str = k[2];
            } else {
                str = com.pushsdk.a.d;
            }
            if (str.endsWith(".zip")) {
                str = str.substring(0, str.indexOf(".zip"));
            }
            j = com.xunmeng.pinduoduo.apm.common.c.b.a(str);
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Leak.Helper", "get cached file error", e2);
        }
        long j2 = j;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - j2 <= 604800000) {
            return true;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "cached file happen time > 7 day. delete.");
        file.delete();
        if (d2 != null) {
            try {
                d2.f(b, currentTimeMillis, j2);
            } catch (Exception e3) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Helper", "observer deleteTooLargeHprofZipFile callback error.", e3);
            }
        }
        return false;
    }

    private static boolean l(File file, f fVar) {
        com.xunmeng.pinduoduo.apm.leak.a.e e;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{file, fVar}, null, f6651a, true, 20267);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (file != null) {
            try {
                if (file.exists() && (e = b.b().e()) != null && e.s()) {
                    long length = file.length();
                    long c2 = g.c(fVar);
                    if (length > c2) {
                        com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                        int a2 = fVar.a();
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Helper", "zip size too large, delete! size:" + length + " type:" + a2);
                        com.xunmeng.pinduoduo.apm.leak.a.f d = b.b().d();
                        if (d != null) {
                            d.e(a2, length, c2);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Helper", "deleteZipIfTooLarge error!", e2);
            }
        }
        return false;
    }
}
