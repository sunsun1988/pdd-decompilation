package com.xunmeng.pinduoduo.arch.vita.inner;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.Gson;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.fs.manifest.ManifestReader;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.p.b;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ac implements al {
    private static ac G;
    private static com.xunmeng.pinduoduo.arch.vita.p.a J;
    public static com.android.efix.a z;
    private final com.xunmeng.pinduoduo.arch.vita.h H;
    private Gson I;
    private File K;
    private final Object L = new Object();
    private final Set<String> M = new CopyOnWriteArraySet();
    private final Set<String> N = new CopyOnWriteArraySet();
    private final List<com.xunmeng.pinduoduo.arch.vita.a> O = new CopyOnWriteArrayList();
    private Pair<Long, Long> P = new Pair<>(0L, 0L);

    public static void A(com.xunmeng.pinduoduo.arch.vita.h hVar) {
        if (com.android.efix.d.c(new Object[]{hVar}, null, z, true, 4487).f1422a) {
            return;
        }
        synchronized (ac.class) {
            if (G != null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Al", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Au", "0");
            long elapsedRealtime = SystemClock.elapsedRealtime();
            G = new ac(hVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072AQ\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        }
    }

    private void Q() {
        if (com.android.efix.d.c(new Object[0], this, z, false, 4489).f1422a) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.I = new Gson();
        J = m();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072B3\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
    }

    private long R(File file, b.a aVar) {
        long R;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{file, aVar}, this, z, false, 4494);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (file2 != null) {
                    if (!file2.isDirectory()) {
                        R = file2.length();
                    } else {
                        aVar.b += file2.length();
                        R = R(file2, aVar);
                    }
                    j += R;
                }
            }
            return j;
        }
        aVar.c += file.length();
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void F() {
        if (com.android.efix.d.c(new Object[0], this, z, false, 4503).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.w().c().e("innerAutoClean", 1000L)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072CG", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072CO", "0");
        for (String str : T()) {
            if (aa(str)) {
                ab(str);
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072CP", "0");
        J.putLong("lastAutoCleanTimestamp", System.currentTimeMillis()).commit();
        com.xunmeng.pinduoduo.arch.vita.b.a.w().c().g("innerAutoClean");
    }

    private Set<String> T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, z, false, 4504);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet();
        for (LocalComponentInfo localComponentInfo : U()) {
            hashSet.add(localComponentInfo.dirName);
        }
        return hashSet;
    }

    private Collection<LocalComponentInfo> U() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, z, false, 4506);
        if (c.f1422a) {
            return (Collection) c.b;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.d().g().a();
    }

    private Set<String> V(String str, String str2, String str3) throws Exception {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, this, z, false, 4511);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet(s(str, str2, str3));
        hashSet.add(B(str2));
        for (LocalComponentInfo localComponentInfo : U()) {
            if (!TextUtils.equals(localComponentInfo.uniqueName, str2)) {
                if (localComponentInfo.dirName.equals(str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Di\u0005\u0007%s", "0", str);
                    com.xunmeng.pinduoduo.arch.vita.utils.p.a(hashSet, s(str, localComponentInfo.uniqueName, localComponentInfo.version));
                }
                String str4 = localComponentInfo.dirName;
                if (str4.startsWith(str + File.separator)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Di\u0005\u0007%s", "0", localComponentInfo.dirName);
                    Set<String> s = s(localComponentInfo.dirName, localComponentInfo.uniqueName, localComponentInfo.version);
                    HashSet hashSet2 = new HashSet();
                    String substring = localComponentInfo.dirName.substring(str.length() + 1);
                    for (String str5 : s) {
                        if (str5 != null) {
                            hashSet2.add(substring + File.separator + str5);
                        }
                    }
                    com.xunmeng.pinduoduo.arch.vita.utils.p.a(hashSet, hashSet2);
                }
            }
        }
        return hashSet;
    }

    private void X(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, z, false, 4518).f1422a) {
            return;
        }
        if (aa(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Ew\u0005\u0007%s", "0", str);
            return;
        }
        try {
            StorageApi.a(Z(str), "com.xunmeng.pinduoduo.arch.vita.inner.j_2");
        } catch (IOException e) {
            Logger.e("Vita.VitaFileManager", "fail to create dirty file, compDirName is " + str, e);
        }
    }

    private void Y(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, z, false, 4520).f1422a && aa(str)) {
            StorageApi.a.a(Z(str), "com.xunmeng.pinduoduo.arch.vita.inner.j_2");
        }
    }

    private File Z(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4522);
        if (c.f1422a) {
            return (File) c.b;
        }
        return new File(com.xunmeng.pinduoduo.arch.vita.b.a.y() + File.separator + str, ".dirty");
    }

    private boolean aa(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4523);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.G(Z(str));
    }

    private void ab(String str) {
        HashSet hashSet;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{str}, this, z, false, 4524).f1422a) {
            return;
        }
        synchronized (this.L) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072EZ\u0005\u0007%s", "0", str);
            try {
                hashSet = new HashSet();
                boolean a2 = com.xunmeng.pinduoduo.arch.vita.b.a.h().a("ab_should_judge_sub_dir_53500", true);
                z2 = false;
                for (LocalComponentInfo localComponentInfo : U()) {
                    if (!localComponentInfo.useNewDir) {
                        if (localComponentInfo.dirName.equals(str)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Di\u0005\u0007%s", "0", str);
                            hashSet.addAll(s(str, localComponentInfo.uniqueName, localComponentInfo.version));
                            z2 = true;
                        }
                        if (a2) {
                            String str2 = localComponentInfo.dirName;
                            if (str2.startsWith(str + File.separator)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Di\u0005\u0007%s", "0", localComponentInfo.dirName);
                                Set<String> s = s(localComponentInfo.dirName, localComponentInfo.uniqueName, localComponentInfo.version);
                                HashSet hashSet2 = new HashSet();
                                for (String str3 : s) {
                                    if (str3 != null) {
                                        hashSet2.add(localComponentInfo.dirName.substring(str.length() + 1) + File.separator + str3);
                                    }
                                }
                                hashSet.addAll(hashSet2);
                                z2 = true;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Eq\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                Map<String, String> c = com.xunmeng.pinduoduo.arch.vita.utils.h.a().b("component_type", str).c();
                if (e instanceof ManifestReader.ManifestParseException) {
                    ManifestReader.ManifestParseException manifestParseException = (ManifestReader.ManifestParseException) e;
                    h(manifestParseException.compUniqueName);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(c, "comp_key", manifestParseException.compUniqueName);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(c, "comp_version", manifestParseException.compVersion);
                }
                com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(9, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
            if (hashSet.isEmpty() && z2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Fz\u0005\u0007%s", "0", str);
                com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(8, "Manifest parsing error, keepFiles is empty");
                return;
            }
            File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.y(), str);
            X(str);
            com.xunmeng.pinduoduo.arch.vita.utils.z.e(file, hashSet);
            Y(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FB", "0");
        }
    }

    private synchronized void ac(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, z, false, 4586).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ip\u0005\u0007%s", "0", str);
        if (this.M.contains(str)) {
            this.M.remove(str);
            if (this.M.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.O);
                while (V.hasNext()) {
                    ((com.xunmeng.pinduoduo.arch.vita.a) V.next()).c(this.P);
                }
                this.O.clear();
                this.N.clear();
                this.P = new Pair<>(0L, 0L);
                b.a aVar = new b.a();
                l(aVar);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Iu\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(aVar.b), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(e())));
            }
        } else {
            this.N.add(str);
        }
    }

    public String B(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4531);
        if (c.f1422a) {
            return (String) c.b;
        }
        return str + ".manifest";
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public File a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, z, false, 4551);
        if (c.f1422a) {
            return (File) c.b;
        }
        File file = this.K;
        if (file != null) {
            return file;
        }
        File file2 = new File(com.xunmeng.pinduoduo.arch.vita.b.a.y(), ".trash");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file2)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2, "com.xunmeng.pinduoduo.arch.vita.inner.j_2#getTrashDir");
        } else if (!file2.isDirectory()) {
            StorageApi.a.a(file2, "com.xunmeng.pinduoduo.arch.vita.inner.j_2");
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2, "com.xunmeng.pinduoduo.arch.vita.inner.j_2#getTrashDir");
        }
        this.K = file2;
        return file2;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void b() {
        if (com.android.efix.d.c(new Object[0], this, z, false, 4552).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hf", "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaFileManager#cleanTrashAsync", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.af

            /* renamed from: a  reason: collision with root package name */
            private final ac f8517a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8517a.D();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8517a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    @Deprecated
    public synchronized String c(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4568);
        if (c.f1422a) {
            return (String) c.b;
        }
        LocalComponentInfo d = d(str);
        if (d != null) {
            return d.version;
        }
        return "0.0.0";
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    @Deprecated
    public synchronized LocalComponentInfo d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4564);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        } else if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072HN", "0");
            return null;
        } else {
            return com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    @Deprecated
    public List<LocalComponentInfo> e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, z, false, 4562);
        if (c.f1422a) {
            return (List) c.b;
        }
        return new ArrayList(U());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public List<UpdateComp> f() {
        List<UpdateComp> fromLocalComp;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, z, false, 4567);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.a.r()) {
            fromLocalComp = UpdateComp.fromLocalCompForSoDiff(U());
        } else {
            fromLocalComp = UpdateComp.fromLocalComp(U());
        }
        List<UpdateComp> b = o.b(fromLocalComp);
        ArrayList arrayList = new ArrayList();
        if (fromLocalComp != null) {
            arrayList.addAll(fromLocalComp);
        }
        if (b != null) {
            arrayList.addAll(b);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void g() {
        if (com.android.efix.d.c(new Object[0], this, z, false, 4500).f1422a) {
            return;
        }
        long j = J.getLong("lastAutoCleanTimestamp", 0L);
        if (j > 0 && System.currentTimeMillis() - j < 86400000) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().execute(new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.ad

            /* renamed from: a  reason: collision with root package name */
            private final ac f8515a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8515a.F();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8515a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public LocalComponentInfo h(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4577);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        if (com.xunmeng.pinduoduo.util.ac.d(str)) {
            return null;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.d().g().d(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void i(final String str, final String str2, final String str3, final String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, str4}, this, z, false, 4509).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().execute(new Runnable(this, str, str2, str3, str4) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.ae

            /* renamed from: a  reason: collision with root package name */
            private final ac f8516a;
            private final String b;
            private final String c;
            private final String d;
            private final String e;

            @Override // java.lang.Runnable
            public void run() {
                this.f8516a.E(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8516a = this;
                this.b = str;
                this.c = str2;
                this.d = str3;
                this.e = str4;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public String j(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4538);
        if (c.f1422a) {
            return (String) c.b;
        }
        LocalComponentInfo d = d(str);
        if (d != null) {
            return t(str, d.dirName);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public long k(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, z, false, 4534);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                File file = new File(str2, str + ".md5checker");
                if (!file.exists()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072GG", "0");
                    return -1L;
                }
                Md5Checker md5Checker = (Md5Checker) com.xunmeng.pinduoduo.vita.patch.b.c.b(this.I, com.xunmeng.pinduoduo.vita.patch.b.a.a(file), Md5Checker.class);
                if (md5Checker == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072GI", "0");
                    return -1L;
                }
                long length = file.length();
                Map<String, Md5Checker.Md5Pack> map = md5Checker.md5PackMap;
                if (map != null) {
                    for (Map.Entry<String, Md5Checker.Md5Pack> entry : map.entrySet()) {
                        if (new File(str2, entry.getKey()).exists()) {
                            length += entry.getValue().length;
                        }
                    }
                }
                return length;
            } catch (Throwable th) {
                Logger.e("Vita.VitaFileManager", "get component size error", th);
            }
        }
        return -1L;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public HashMap<String, Float> l(b.a aVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, z, false, 4492);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        HashMap<String, Float> hashMap = new HashMap<>();
        File[] listFiles = com.xunmeng.pinduoduo.arch.vita.b.a.y().listFiles();
        if (listFiles == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(Arrays.asList(listFiles));
        }
        File[] listFiles2 = com.xunmeng.pinduoduo.arch.vita.b.a.z().listFiles();
        if (listFiles2 == null) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = new ArrayList(Arrays.asList(listFiles2));
        }
        arrayList.addAll(arrayList2);
        aVar.b += com.xunmeng.pinduoduo.arch.vita.b.a.y().length();
        aVar.b += com.xunmeng.pinduoduo.arch.vita.b.a.z().length();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) <= 0) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072BK", "0");
            aVar.c += com.xunmeng.pinduoduo.arch.vita.b.a.y().length();
            aVar.c += com.xunmeng.pinduoduo.arch.vita.b.a.z().length();
            return hashMap;
        }
        long j = 0;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V.hasNext()) {
            File file = (File) V.next();
            if (file != null) {
                if (!file.isDirectory()) {
                    j += file.length();
                } else if (com.xunmeng.pinduoduo.arch.vita.utils.f.b(file.getName())) {
                    com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, "BS");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Cc\u0005\u0007%s", "0", file.getName());
                } else {
                    aVar.b += file.length();
                    long R = R(file, aVar);
                    j += R;
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, file.getName(), Float.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.z.o(((float) R) / 1024.0f)));
                }
            }
        }
        aVar.f8583a = j;
        aVar.b += j;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072Cj\u0005\u0007%s", "0", hashMap);
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public synchronized com.xunmeng.pinduoduo.arch.vita.p.a m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, z, false, 4491);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.vita.p.a) c.b;
        }
        if (J == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            J = this.H.b("Vita", true, null);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072BC\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        }
        return J;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void n(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, z, false, 4603).f1422a) {
            return;
        }
        LocalComponentInfo d = d(str);
        if (d == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072K0", "0");
            return;
        }
        synchronized (this.L) {
            try {
                File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str), d.dirName);
                Set<String> V = V(d.dirName, str, d.version);
                X(d.dirName);
                for (String str2 : V) {
                    if (!str2.endsWith(".manifest") && !str2.endsWith(".md5checker")) {
                        File file2 = new File(file, str2);
                        if (file2.isFile()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072DP\u0005\u0007%s", "0", str2);
                            com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file2, "VitaFileManager#removeCompFiles");
                        }
                    }
                }
                Logger.logD(com.pushsdk.a.d, "\u0005\u00072K5\u0005\u0007%s", "0", str);
                Y(d.dirName);
            } catch (Exception e) {
                Logger.e("Vita.VitaFileManager", com.xunmeng.pinduoduo.aop_defensor.h.h("read readKeepFiles failed, %s", com.xunmeng.pinduoduo.aop_defensor.l.s(e)), e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void p(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, z, false, 4507).f1422a) {
            return;
        }
        ab(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Set<String> q(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, z, false, 4516);
        if (c.f1422a) {
            return (Set) c.b;
        }
        com.xunmeng.pinduoduo.arch.vita.fs.manifest.a a2 = com.xunmeng.pinduoduo.arch.vita.b.a.t().a(str);
        if (a2 == null) {
            return null;
        }
        return new HashSet(a2.a());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public File r(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, z, false, 4528);
        if (c.f1422a) {
            return (File) c.b;
        }
        return new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str2), str + File.separator + str2 + ".manifest");
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Set<String> s(String str, String str2, String str3) throws IOException, ManifestReader.ManifestParseException {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, this, z, false, 4532);
        if (c.f1422a) {
            return (Set) c.b;
        }
        File r = r(str, str2);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(r)) {
            h(str2);
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072G8\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            com.xunmeng.pinduoduo.arch.vita.b.a.d().n().f(str2, 8, "Manifest file not found");
            return new HashSet(0);
        }
        return ManifestReader.a(r, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public String t(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, z, false, 4541);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str2)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072GJ", "0");
            return null;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.x(str).getAbsolutePath() + File.separator + str2;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    @Deprecated
    public void u(List<LocalComponentInfo> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, z, false, 4573).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().g().h(list);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public synchronized void v(Set<String> set, com.xunmeng.pinduoduo.arch.vita.a aVar, Pair<Long, Long> pair) {
        if (com.android.efix.d.c(new Object[]{set, aVar, pair}, this, z, false, 4581).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HS\u0005\u0007%s\u0005\u0007%s", "0", set, this.N);
        for (String str : this.N) {
            if (set.contains(str)) {
                set.remove(str);
            }
        }
        this.N.clear();
        if (set.isEmpty()) {
            aVar.c(pair);
        } else {
            this.M.addAll(set);
            this.O.add(aVar);
            if (pair != null) {
                this.P = new Pair<>(Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.c((Long) this.P.first) + com.xunmeng.pinduoduo.aop_defensor.p.c((Long) pair.first)), Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.c((Long) this.P.second) + com.xunmeng.pinduoduo.aop_defensor.p.c((Long) pair.second)));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void w() {
        if (com.android.efix.d.c(new Object[0], this, z, false, 4590).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().execute(new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.ag

            /* renamed from: a  reason: collision with root package name */
            private final ac f8518a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8518a.C();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8518a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Pair<Boolean, String> x(String str, LocalComponentInfo localComponentInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, localComponentInfo}, this, z, false, 4593);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.arch.vita.d b = com.xunmeng.pinduoduo.arch.vita.b.a.j().b(str);
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072IX\u0005\u0007%s", "0", str);
            return new Pair<>(false, "fileSeparatePatch is null");
        }
        String b2 = b.b(str, localComponentInfo.version);
        if (TextUtils.isEmpty(b2)) {
            if (AbTest.isTrue("vita_fix_used_file_separate_patch_7010", false)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073a3\u0005\u0007%s", "0", str);
                return new Pair<>(false, "actualDir is invalid");
            } else if (localComponentInfo.isUsedFileSeparatePatch) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072IY\u0005\u0007%s", "0", str);
                return new Pair<>(false, "actualDir is invalid");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072J3\u0005\u0007%s", "0", str);
                return new Pair<>(true, "first use file sepa");
            }
        }
        Pair<Boolean, String> o = o(str, localComponentInfo, b2);
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072Js\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return o;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void y(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, z, false, 4608).f1422a) {
            return;
        }
        File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z(), str2);
        com.xunmeng.pinduoduo.arch.vita.fs.manifest.a a2 = com.xunmeng.pinduoduo.arch.vita.b.a.t().a(str);
        if (a2 != null && !a2.a().isEmpty()) {
            com.xunmeng.pinduoduo.arch.vita.utils.z.e(file, new HashSet(a2.a()));
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Kv", "0");
        }
    }

    private void W(String str, String str2, String str3, String str4) {
        File file;
        if (com.android.efix.d.c(new Object[]{str, str2, str3, str4}, this, z, false, 4513).f1422a) {
            return;
        }
        synchronized (this.L) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Do\u0005\u0007%s", "0", str);
            try {
                if (com.xunmeng.pinduoduo.arch.vita.utils.a.i()) {
                    HashSet hashSet = new HashSet();
                    hashSet.add(str);
                    ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Y(hashSet);
                    ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).X(str, str3, null);
                }
                File file2 = new File(com.xunmeng.pinduoduo.arch.vita.b.a.y(), str2);
                long k = k(str, file2.getAbsolutePath());
                Set<String> V = V(str2, str, str3);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072DO\u0005\u0007%d", "0", Integer.valueOf(V.size()));
                X(str2);
                for (String str5 : V) {
                    File file3 = new File(file2, str5);
                    if (file3.isFile()) {
                        file = file2;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072DP\u0005\u0007%s", "0", str5);
                        StorageApi.a.a(file3, "com.xunmeng.pinduoduo.arch.vita.inner.j_2");
                    } else {
                        file = file2;
                    }
                    file2 = file;
                }
                Y(str2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072DV\u0005\u0007%s", "0", str);
                if (com.xunmeng.pinduoduo.arch.vita.utils.a.i()) {
                    ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).W(str);
                }
                com.xunmeng.pinduoduo.arch.vita.utils.e.d(str, k, str3, str4);
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Eq\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                Map<String, String> c = com.xunmeng.pinduoduo.arch.vita.utils.h.a().b("component_type", str2).c();
                if (e instanceof ManifestReader.ManifestParseException) {
                    ManifestReader.ManifestParseException manifestParseException = (ManifestReader.ManifestParseException) e;
                    h(manifestParseException.compUniqueName);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(c, "comp_key", manifestParseException.compUniqueName);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(c, "comp_version", manifestParseException.compVersion);
                }
                com.xunmeng.pinduoduo.arch.vita.b.a.d().n().f(str, 9, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Pair<Boolean, String> o(String str, LocalComponentInfo localComponentInfo, String str2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, localComponentInfo, str2}, this, z, false, 4595);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        try {
            Set<String> s = s(localComponentInfo.dirName, str, localComponentInfo.version);
            if (s != null && !s.isEmpty()) {
                String str3 = com.xunmeng.pinduoduo.arch.vita.b.a.y() + File.separator + localComponentInfo.dirName;
                for (String str4 : s) {
                    if (!str4.endsWith(".md5checker") && !str4.endsWith(".manifest") && !str4.endsWith("/") && !str4.contains("../")) {
                        FileInputStream fileInputStream2 = null;
                        try {
                            fileInputStream = new FileInputStream(str2 + File.separator + str4);
                            try {
                                fileOutputStream = new FileOutputStream(str3 + File.separator + str4);
                            } catch (IOException e) {
                                e = e;
                                fileOutputStream = null;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = null;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = null;
                        }
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int read = fileInputStream.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            com.xunmeng.pinduoduo.vita.patch.b.c.a(fileInputStream);
                            com.xunmeng.pinduoduo.vita.patch.b.c.a(fileOutputStream);
                        } catch (IOException e3) {
                            e = e3;
                            fileInputStream2 = fileInputStream;
                            try {
                                Logger.e("Vita.VitaFileManager", com.xunmeng.pinduoduo.aop_defensor.h.h("copy file failed, %s", e.getMessage()), e);
                                Pair<Boolean, String> pair = new Pair<>(false, "copy file failed");
                                com.xunmeng.pinduoduo.vita.patch.b.c.a(fileInputStream2);
                                com.xunmeng.pinduoduo.vita.patch.b.c.a(fileOutputStream);
                                return pair;
                            } catch (Throwable th3) {
                                th = th3;
                                com.xunmeng.pinduoduo.vita.patch.b.c.a(fileInputStream2);
                                com.xunmeng.pinduoduo.vita.patch.b.c.a(fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream2 = fileInputStream;
                            com.xunmeng.pinduoduo.vita.patch.b.c.a(fileInputStream2);
                            com.xunmeng.pinduoduo.vita.patch.b.c.a(fileOutputStream);
                            throw th;
                        }
                    }
                }
                return new Pair<>(true, "success");
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Jx\u0005\u0007%s", "0", str);
            return new Pair<>(false, "files is null or empty");
        } catch (Exception e4) {
            Logger.e("Vita.VitaFileManager", com.xunmeng.pinduoduo.aop_defensor.h.h("read readKeepFiles failed, %s", com.xunmeng.pinduoduo.aop_defensor.l.s(e4)), e4);
            return new Pair<>(false, "read readKeepFiles failed");
        }
    }

    private ac(com.xunmeng.pinduoduo.arch.vita.h hVar) {
        com.xunmeng.pinduoduo.arch.vita.b.a.f(this);
        this.H = hVar;
        Q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C() {
        int i;
        boolean z2;
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.w().c().e("cleanRootDirsAsync", 1000L)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072CG", "0");
            return;
        }
        List<LocalComponentInfo> e = e();
        if (e != null && !e.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(e);
            while (V.hasNext()) {
                LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
                if (localComponentInfo.dirName != null && !localComponentInfo.useNewDir) {
                    hashSet.add(localComponentInfo.dirName);
                }
            }
            File[] listFiles = com.xunmeng.pinduoduo.arch.vita.b.a.y().listFiles();
            if (listFiles != null && listFiles.length != 0) {
                int length = listFiles.length;
                int i2 = 0;
                long j = 0;
                while (i2 < length) {
                    File file = listFiles[i2];
                    if (file != null && !file.isFile() && !TextUtils.equals(file.getAbsolutePath(), a().getAbsolutePath()) && !TextUtils.equals(file.getAbsolutePath(), com.xunmeng.pinduoduo.arch.vita.b.a.A().getAbsolutePath()) && System.currentTimeMillis() - file.lastModified() >= 86400) {
                        String name = file.getName();
                        Iterator it = hashSet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((String) it.next()).startsWith(name)) {
                                    z2 = false;
                                    break;
                                }
                            } else {
                                z2 = true;
                                break;
                            }
                        }
                        if (z2) {
                            b.a aVar = new b.a();
                            i = i2;
                            long R = aVar.b + R(file, aVar);
                            j += R;
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ld\u0005\u0007%s\u0005\u0007%d", "0", name, Long.valueOf(R));
                            com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, "com.xunmeng.pinduoduo.arch.vita.inner.VitaFileManager");
                            com.xunmeng.pinduoduo.arch.vita.utils.e.e(name, R, "deleteCompByDirChange");
                            i2 = i + 1;
                        }
                    }
                    i = i2;
                    i2 = i + 1;
                }
                long j2 = J.getLong("dir_change_cleaned_size", 0L) + j;
                com.xunmeng.pinduoduo.arch.vita.utils.e.e("dir_change_total", j2, "deleteCompByDirChange");
                J.putLong("dir_change_cleaned_size", j2).commit();
                com.xunmeng.pinduoduo.arch.vita.b.a.w().c().g("cleanRootDirsAsync");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072KD", "0");
            com.xunmeng.pinduoduo.arch.vita.b.a.w().c().g("cleanRootDirsAsync");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kw", "0");
        com.xunmeng.pinduoduo.arch.vita.b.a.w().c().g("cleanRootDirsAsync");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D() {
        File[] listFiles = a().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, "com.xunmeng.pinduoduo.arch.vita.inner.VitaFileManager");
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Lj\u0005\u0007%s", "0", Integer.valueOf(listFiles.length));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(String str, String str2, String str3, String str4) {
        W(str, str2, str3, str4);
        ac(str);
    }
}
