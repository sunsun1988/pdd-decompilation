package com.xunmeng.pinduoduo.app_storage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    private static final long k = com.xunmeng.pinduoduo.app_storage.c.a.k();
    private final Context s;
    private boolean t;

    /* renamed from: a  reason: collision with root package name */
    public final String f7881a = "Pdd.StorageSizeMonitor";
    private long l = 0;
    private final List<String> m = new ArrayList();
    private final int n = 1024;
    private final PriorityQueue<com.xunmeng.pinduoduo.app_storage.entity.a> o = new PriorityQueue<>(21, new Comparator<com.xunmeng.pinduoduo.app_storage.entity.a>() { // from class: com.xunmeng.pinduoduo.app_storage.h.1
        @Override // java.util.Comparator
        /* renamed from: b */
        public int compare(com.xunmeng.pinduoduo.app_storage.entity.a aVar, com.xunmeng.pinduoduo.app_storage.entity.a aVar2) {
            return (aVar.b() > aVar2.b() ? 1 : (aVar.b() == aVar2.b() ? 0 : -1));
        }
    });
    private final PriorityQueue<com.xunmeng.pinduoduo.app_storage.entity.a> p = new PriorityQueue<>(21, new Comparator<com.xunmeng.pinduoduo.app_storage.entity.a>() { // from class: com.xunmeng.pinduoduo.app_storage.h.2
        @Override // java.util.Comparator
        /* renamed from: b */
        public int compare(com.xunmeng.pinduoduo.app_storage.entity.a aVar, com.xunmeng.pinduoduo.app_storage.entity.a aVar2) {
            return (aVar.b() > aVar2.b() ? 1 : (aVar.b() == aVar2.b() ? 0 : -1));
        }
    });
    private final List<File> q = new ArrayList(4);
    private final List<String> r = new ArrayList();
    long b = 0;
    long c = 0;
    long d = 0;
    long e = 0;
    long f = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void i(long[] jArr) {
        this.b = l.c(jArr, 0);
        this.c = l.c(jArr, 1);
        long c = l.c(jArr, 2);
        this.d = c;
        if (this.b > 0) {
            long j = this.c;
            if (j > 0 && c > 0 && c <= j) {
                long[] t = StorageApi.t();
                this.e = l.c(t, 1);
                long c2 = l.c(t, 0);
                this.f = c2;
                long j2 = this.e;
                if (j2 != 0 && c2 != 0 && j2 <= c2) {
                    if (this.b > c2) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072jE", "0");
                    } else if (DeviceUtil.isPddAppClone()) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072k3", "0");
                        u();
                    } else {
                        v();
                    }
                }
            }
        }
    }

    private void B() {
        this.r.addAll(com.xunmeng.pinduoduo.app_storage.c.a.a());
    }

    private void C(Map<String, Long> map) {
        File parentFile;
        File E = l.E(this.s);
        if (E != null && (parentFile = E.getParentFile()) != null) {
            long E2 = E(parentFile, 3, "internal_pdd");
            if (!this.t && E2 > this.f) {
                this.t = true;
                return;
            }
            l.I(map, "internal_pdd", Long.valueOf(E2 / 1024));
            l.I(map, "internal_pdd_subFiles", Long.valueOf(D(parentFile) / 1024));
            l.I(map, "internal_pdd/files_subFiles", Long.valueOf(D(E) / 1024));
            l.I(map, "internal_pdd/cache_subFiles", Long.valueOf(D(this.s.getCacheDir()) / 1024));
        }
    }

    private long D(File file) {
        long j = 0;
        if (file != null && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file2 : listFiles) {
                if (file2 != null && !file2.isDirectory()) {
                    j += file2.length();
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072iw\u0005\u0007%s\u0005\u0007%s", "0", file.getAbsolutePath(), Long.valueOf(j));
        }
        return j;
    }

    private long E(File file, int i, String str) {
        long j = 0;
        if (file == null || i < 0) {
            return 0L;
        }
        HashMap hashMap = new HashMap();
        try {
            j = F(file, hashMap, 0, i, TextUtils.equals(str, "internal_pdd"));
            H(file, hashMap, 0, i, 0, str);
            return j;
        } catch (Exception e) {
            Logger.e("Pdd.StorageSizeMonitor", e);
            return j;
        } catch (StackOverflowError e2) {
            Logger.e("Pdd.StorageSizeMonitor", e2);
            return j;
        }
    }

    private long F(File file, Map<String, Long> map, int i, int i2, boolean z) throws SecurityException, StackOverflowError {
        String absolutePath = file.getAbsolutePath();
        long length = file.length();
        if (G(map, file, absolutePath, length, z)) {
            return 0L;
        }
        if (file.isFile()) {
            if (i <= i2) {
                l.I(map, absolutePath, Long.valueOf(length));
            }
            long j = length / 1024;
            if (z && j > this.l) {
                this.m.add(absolutePath);
            }
            return length;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            long j2 = length;
            for (File file2 : listFiles) {
                if (file2 != null) {
                    j2 += F(file2, map, i + 1, i2, z);
                }
            }
            length = j2;
        }
        if (i <= i2) {
            l.I(map, absolutePath, Long.valueOf(length));
        }
        return length;
    }

    private boolean G(Map<String, Long> map, File file, String str, long j, boolean z) {
        if (!this.t && map.containsKey(str)) {
            this.t = true;
            Logger.logI("Pdd.StorageSizeMonitor", "filterGetSize.removeRepeatedPath:" + str, "0");
            return true;
        } else if (!this.t && z && j > this.c) {
            this.t = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072iA\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Long.valueOf(j / 1024), Long.valueOf(this.c / 1024));
            return true;
        } else if (Build.VERSION.SDK_INT < 26) {
            return false;
        } else {
            return Files.isSymbolicLink(Paths.get(file.getAbsolutePath(), new String[0]));
        }
    }

    private void H(File file, Map<String, Long> map, int i, int i2, int i3, String str) throws RuntimeException {
        int i4 = i3;
        if (i > i2) {
            return;
        }
        String absolutePath = file.getAbsolutePath();
        if (map.containsKey(absolutePath)) {
            Long l = (Long) l.h(map, absolutePath);
            if (l == null) {
                return;
            }
            long longValue = l.longValue();
            String str2 = str + absolutePath.substring(i4);
            if (file.isDirectory()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072j8\u0005\u0007%s\u0005\u0007%s", "0", str2, Long.valueOf(longValue / 1024));
            }
            if (I(file, i)) {
                this.o.offer(new com.xunmeng.pinduoduo.app_storage.entity.a(str2, longValue));
            } else if (J(file, str, i)) {
                this.p.offer(new com.xunmeng.pinduoduo.app_storage.entity.a(str2, longValue));
            }
            if (i4 == 0) {
                i4 = absolutePath.length();
            }
            int i5 = i4;
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    H(file2, map, i + 1, i2, i5, str);
                }
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072iB\u0005\u0007%s", "0", absolutePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ void j(Map map, Map map2) {
        new com.xunmeng.pinduoduo.app_storage.a.d().a(map, map2);
        if (com.xunmeng.pinduoduo.app_storage.c.a.e()) {
            if (com.xunmeng.pinduoduo.app_storage.c.b.b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072je", "0");
                return;
            }
            long f = com.xunmeng.pinduoduo.app_storage.c.a.f();
            if (this.d >= f) {
                com.xunmeng.pinduoduo.app_storage.c.b.a(true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072jy\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(this.d), Long.valueOf(f));
            }
        }
    }

    private void u() {
        HashMap hashMap = new HashMap();
        long j = this.c / 1024;
        long j2 = this.b / 1024;
        l.K(hashMap, "total_size", Long.valueOf(j2 + j));
        l.K(hashMap, "app_size", Long.valueOf(j2));
        l.K(hashMap, "data_size", Long.valueOf(j));
        l.K(hashMap, "cache_size", Long.valueOf(this.d / 1024));
        l.K(hashMap, "sd_available_space_size", Long.valueOf(this.e / 1024));
        l.K(hashMap, "sd_total_space_size", Long.valueOf(this.f / 1024));
        com.xunmeng.pinduoduo.app_storage.a.c.d(hashMap);
    }

    private void w() {
        boolean z;
        File E = l.E(this.s);
        boolean z2 = true;
        if (E != null && !l.G(E)) {
            z = com.xunmeng.pinduoduo.app_storage.monitor.a.a(E, "com.xunmeng.pinduoduo.app_storage.d_2#d");
        } else {
            z = true;
        }
        if (z) {
            this.q.add(E);
        }
        File cacheDir = this.s.getCacheDir();
        if (cacheDir != null && !l.G(cacheDir)) {
            z2 = com.xunmeng.pinduoduo.app_storage.monitor.a.a(cacheDir, "com.xunmeng.pinduoduo.app_storage.d_2#d");
        }
        if (z2) {
            this.q.add(cacheDir);
        }
    }

    private void x() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long j = this.c / 1024;
        long j2 = this.b / 1024;
        long j3 = this.e / 1024;
        long j4 = this.f / 1024;
        if (j4 <= k && j <= j4) {
            C(linkedHashMap);
            y(new PriorityQueue<>((PriorityQueue<? extends com.xunmeng.pinduoduo.app_storage.entity.a>) this.o), linkedHashMap);
            com.xunmeng.pinduoduo.app_storage.a.a.a(new PriorityQueue((PriorityQueue) this.o), new PriorityQueue((PriorityQueue) this.p));
            Map<String, List<String>> b = com.xunmeng.pinduoduo.app_storage.c.a.b();
            z(linkedHashMap, b);
            if (this.t) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072hw", "0");
                return;
            }
            K(new HashMap(b), new HashMap(linkedHashMap));
            long j5 = j2 + j;
            l.I(linkedHashMap, "total_size", Long.valueOf(j5));
            l.I(linkedHashMap, "app_size", Long.valueOf(j2));
            l.I(linkedHashMap, "data_size", Long.valueOf(j));
            l.I(linkedHashMap, "cache_size", Long.valueOf(this.d / 1024));
            l.I(linkedHashMap, "sd_available_space_size", Long.valueOf(j3));
            l.I(linkedHashMap, "sd_total_space_size", Long.valueOf(j4));
            l.I(linkedHashMap, "sdk_version", Long.valueOf(Build.VERSION.SDK_INT));
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2() - com.aimi.android.common.util.d.i();
            long j6 = 0;
            if (realLocalTimeV2 > 0) {
                j6 = (int) (realLocalTimeV2 / 86400000);
            }
            l.I(linkedHashMap, "days_since_first_open", Long.valueOf(j6));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072hC\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j4), Long.valueOf(j3));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072i0\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j5), Long.valueOf(j2), Long.valueOf(j), Long.valueOf(this.d / 1024));
            L(new HashMap(b), new HashMap(linkedHashMap), j3);
        }
    }

    private void z(Map<String, Long> map, Map<String, List<String>> map2) {
        HashMap hashMap = new HashMap();
        Long l = (Long) l.h(map, "internal_pdd");
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            String key = entry.getKey();
            long c = p.c(entry.getValue());
            if (!this.t && p.c(entry.getValue()) < 0) {
                this.t = true;
                return;
            } else if (!this.t && l != null && key.startsWith("internal_pdd") && c > p.c(l)) {
                this.t = true;
                return;
            } else {
                A(key, c, hashMap, map2);
            }
        }
        for (String str : hashMap.keySet()) {
            l.I(map, str, (Long) l.h(hashMap, str));
        }
    }

    public void g() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        com.xunmeng.pinduoduo.app_storage_base.c.a(this.s, new com.xunmeng.pinduoduo.app_storage_base.a(this) { // from class: com.xunmeng.pinduoduo.app_storage.i

            /* renamed from: a  reason: collision with root package name */
            private final h f7884a;

            @Override // com.xunmeng.pinduoduo.app_storage_base.a
            public void b(long[] jArr) {
                this.f7884a.i(jArr);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7884a = this;
            }
        });
    }

    public h(Context context) {
        this.s = context;
    }

    private void A(String str, long j, Map<String, Long> map, Map<String, List<String>> map2) {
        for (String str2 : map2.keySet()) {
            List list = (List) l.h(map2, str2);
            if (list != null) {
                long j2 = 0;
                if (map.containsKey(str2)) {
                    Long l = (Long) l.h(map, str2);
                    if (l == null) {
                        l.I(map, str2, 0L);
                    } else {
                        j2 = p.c(l);
                    }
                }
                if (list.contains(str)) {
                    long j3 = j2 + j;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072i7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, Long.valueOf(j3), str, Long.valueOf(j));
                    l.I(map, str2, Long.valueOf(j3));
                    return;
                }
            }
        }
    }

    private boolean I(File file, int i) {
        if (file.isDirectory() && (i == 1 || this.q.contains(file.getParentFile()))) {
            return true;
        }
        return false;
    }

    private boolean J(File file, String str, int i) {
        if (!file.isDirectory() && l.R("internal_pdd", str) && (i == 1 || this.q.contains(file.getParentFile()))) {
            return true;
        }
        return false;
    }

    private void K(final Map<String, List<String>> map, final Map<String, Long> map2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "StorageSizeMonitor#listenerExceptionStorage", new Runnable(this, map, map2) { // from class: com.xunmeng.pinduoduo.app_storage.j

            /* renamed from: a  reason: collision with root package name */
            private final h f7895a;
            private final Map b;
            private final Map c;

            @Override // java.lang.Runnable
            public void run() {
                this.f7895a.j(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7895a = this;
                this.b = map;
                this.c = map2;
            }
        });
    }

    private void L(final Map<String, List<String>> map, final Map<String, Long> map2, final long j) {
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "StorageSizeMonitor#uploadStorage", new Runnable(this, map2, map, j) { // from class: com.xunmeng.pinduoduo.app_storage.k

            /* renamed from: a  reason: collision with root package name */
            private final h f7896a;
            private final Map b;
            private final Map c;
            private final long d;

            @Override // java.lang.Runnable
            public void run() {
                this.f7896a.h(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7896a = this;
                this.b = map2;
                this.c = map;
                this.d = j;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public /* synthetic */ void h(Map map, Map map2, long j) {
        com.xunmeng.pinduoduo.app_storage.a.c.b(map, map2);
        com.xunmeng.pinduoduo.app_storage.a.d.c(map2, this.m, this.l);
        long l = com.xunmeng.pinduoduo.app_storage.c.a.l();
        if (j <= l) {
            com.xunmeng.pinduoduo.app_storage.a.d.d(map, map2, l, j);
        }
    }

    private void v() {
        this.l = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("device_info.single_file_max_size_threshold", "204800"));
        w();
        B();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072h6", "0");
        x();
    }

    private void y(PriorityQueue<com.xunmeng.pinduoduo.app_storage.entity.a> priorityQueue, Map<String, Long> map) {
        while (!priorityQueue.isEmpty()) {
            com.xunmeng.pinduoduo.app_storage.entity.a poll = priorityQueue.poll();
            if (poll != null) {
                String a2 = poll.a();
                if (this.r.contains(a2)) {
                    l.I(map, a2, Long.valueOf(poll.b() / 1024));
                }
            }
        }
    }
}
