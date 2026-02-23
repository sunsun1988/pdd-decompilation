package com.xunmeng.pinduoduo.arch.vita;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.af;
import com.xunmeng.pinduoduo.arch.vita.fs.b.a;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class af {
    private static volatile af i;
    private com.xunmeng.pinduoduo.arch.vita.p.a m;
    private com.xunmeng.pinduoduo.arch.vita.p.a n;
    private final Map<String, Map<String, Set<String>>> j = new ConcurrentHashMap();
    private final Map<String, Boolean> k = new ConcurrentHashMap();
    private final Map<String, Object> l = new ConcurrentHashMap();
    private final Object o = new Object();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.af$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements a.InterfaceC0470a {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void b(final LocalComponentInfo localComponentInfo, final boolean z) {
            HandlerBuilder.shareHandler(ThreadBiz.BS).post("CompIndexHelper#dispatchCompAdd", new Runnable(this, z, localComponentInfo) { // from class: com.xunmeng.pinduoduo.arch.vita.ah

                /* renamed from: a  reason: collision with root package name */
                private final af.AnonymousClass1 f8426a;
                private final boolean b;
                private final LocalComponentInfo c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8426a.c(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8426a = this;
                    this.b = z;
                    this.c = localComponentInfo;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(boolean z, LocalComponentInfo localComponentInfo) {
            if (z) {
                af.this.g(localComponentInfo.dirName, localComponentInfo.uniqueName);
            }
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void e(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.b(this, localComponentInfo, localComponentInfo2, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void f(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.c(this, localComponentInfo, localComponentInfo2, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void g(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.e(this, localComponentInfo, localComponentInfo2, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void d(LocalComponentInfo localComponentInfo, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.a(this, localComponentInfo, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void h(LocalComponentInfo localComponentInfo, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.f(this, localComponentInfo, z);
        }
    }

    private synchronized Map<String, Set<String>> s(String str) {
        Map<String, Set<String>> map;
        map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(this.j, str);
        if (map == null) {
            map = new ConcurrentHashMap<>();
        }
        return map;
    }

    private synchronized Object w(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072xs\u0005\u0007%s", "0", str);
            return this.o;
        }
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, str);
        if (h == null) {
            h = new Object();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.l, str, h);
        }
        return h;
    }

    private void z(String str, String str2, Set<String> set) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072z8\u0005\u0007%d", "0", Integer.valueOf(set.size()));
        Map<String, Set<String>> s = s(str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(s, str2, set);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.j, str, s);
    }

    public static af a() {
        if (i == null) {
            synchronized (af.class) {
                if (i == null) {
                    i = new af();
                }
            }
        }
        return i;
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a p() {
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.m;
        if (aVar != null) {
            return aVar;
        }
        synchronized (af.class) {
            if (this.m == null) {
                this.m = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("comp_index_common", true, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072sy\u0005\u0007%s\u0005\u0007%s", "0", "comp_index_common", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.t.b()));
            }
        }
        return this.m;
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a q() {
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        synchronized (af.class) {
            if (this.n == null) {
                this.n = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("comp_index", true, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072sy\u0005\u0007%s\u0005\u0007%s", "0", "comp_index", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.t.b()));
            }
        }
        return this.n;
    }

    private void t(List<String> list, String str) {
        if (list == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072vV", "0");
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "fileDuplicate");
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "filePath", str);
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str2);
                if (d != null) {
                    sb.append(com.xunmeng.pinduoduo.arch.vita.utils.f.a(str2));
                    sb.append(":");
                    sb.append(d.version);
                    sb.append(",");
                }
            }
            if (sb.length() != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "compInfo", sb.substring(0, sb.length() - 1));
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072wl\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
            com.xunmeng.pinduoduo.arch.vita.utils.m.c("comp_index", hashMap, hashMap2, null, null);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00b1 -> B:25:0x00ba). Please submit an issue!!! */
    private void u(String str, List<String> list, String str2) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 1) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "relativeAccessRate");
            if (list.isEmpty()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072wS\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isFire", Boolean.FALSE.toString());
            } else {
                String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str3);
                String j = com.xunmeng.pinduoduo.arch.vita.b.a.g().j(str3);
                if (d != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "version", d.version);
                    if (!TextUtils.isEmpty(d.getAbsFilesDir())) {
                        j = d.getAbsFilesDir();
                    }
                }
                try {
                    hashMap.put("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str3));
                    String n = com.xunmeng.pinduoduo.arch.vita.utils.z.n(str2);
                    if (new File(j + File.separator + n).exists()) {
                        hashMap.put("isFire", Boolean.TRUE.toString());
                    } else {
                        hashMap.put("isFire", Boolean.FALSE.toString());
                    }
                } catch (Exception unused) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isFire", Boolean.FALSE.toString());
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "relativePath", str2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "queryCompId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072x2\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
            com.xunmeng.pinduoduo.arch.vita.utils.m.c("relativeAccessRate", hashMap, hashMap2, null, null);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072ww\u0005\u0007%s", "0", list);
    }

    private void v(long j, String str) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "indexSizeAndLoadTime");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dirName", str);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "indexLoadTime", Long.valueOf(j));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xr\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.utils.m.c("comp_index", hashMap, null, null, hashMap2);
    }

    public boolean g(String str, String str2) {
        Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(this.j, str);
        if (map == null) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zd\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        map.remove(str2);
        com.xunmeng.pinduoduo.arch.vita.p.a p = p();
        p.putBoolean("delete_" + str + str2, true).commit();
        if (com.xunmeng.pinduoduo.arch.vita.utils.a.l()) {
            q().remove(str2).commit();
        } else {
            B(str).remove(str2).commit();
        }
        com.xunmeng.pinduoduo.arch.vita.p.a p2 = p();
        p2.putBoolean("delete_" + str + "_" + str2, false).commit();
        return true;
    }

    private af() {
        com.xunmeng.pinduoduo.arch.vita.b.a.d().g().j(new AnonymousClass1());
    }

    private void A(String str, String str2) {
        Map<String, Set<String>> s = s(str);
        s.remove(str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.j, str, s);
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a B(String str) {
        h b = com.xunmeng.pinduoduo.arch.vita.b.a.b();
        return b.b("vita_index_" + str, true, null);
    }

    private boolean r(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072uu\u0005\u0007%s", "0", str);
            return false;
        }
        synchronized (w(str)) {
            Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(this.k, str);
            if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072uE\u0005\u0007%s", "0", str);
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072v2\u0005\u0007%s", "0", str);
            long currentTimeMillis = System.currentTimeMillis();
            Map<String, Set<String>> s = s(str);
            List<LocalComponentInfo> v = com.xunmeng.pinduoduo.arch.vita.b.a.m().v();
            if (v == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072ve", "0");
                return false;
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(v);
            while (V.hasNext()) {
                LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
                if (localComponentInfo != null && TextUtils.equals(str, localComponentInfo.dirName)) {
                    if (com.xunmeng.pinduoduo.arch.vita.utils.a.l()) {
                        y(str, localComponentInfo.uniqueName);
                    } else {
                        x(str, localComponentInfo.uniqueName, s);
                    }
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.k, str, true);
            v(System.currentTimeMillis() - currentTimeMillis, str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072vH\u0005\u0007%s", "0", str);
            return true;
        }
    }

    private boolean x(String str, String str2, Map<String, Set<String>> map) {
        com.xunmeng.pinduoduo.arch.vita.p.a p = p();
        if (p.f("update_" + str + "_" + str2)) {
            LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str2);
            if (d == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072xG\u0005\u0007%s", "0", str2);
                return false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072y2\u0005\u0007%s\u0005\u0007%s", "0", str2, d.version);
            e(str, str2, d.version, null);
        } else {
            com.xunmeng.pinduoduo.arch.vita.p.a p2 = p();
            if (p2.f("delete_" + str + "_" + str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072y3\u0005\u0007%s", "0", str2);
                g(str, str2);
                com.xunmeng.pinduoduo.arch.vita.p.a p3 = p();
                p3.getBoolean("delete_" + str + "_" + str2, false);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072y4\u0005\u0007%s", "0", str2);
                Set<String> stringSet = B(str).getStringSet(str2, null);
                if (stringSet != null && stringSet.size() > 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, str2, stringSet);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.j, str, map);
                } else {
                    LocalComponentInfo d2 = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str2);
                    if (d2 == null) {
                        return false;
                    }
                    e(str, str2, d2.version, null);
                }
            }
        }
        return true;
    }

    private boolean y(String str, String str2) {
        com.xunmeng.pinduoduo.arch.vita.p.a p = p();
        if (p.f("update_" + str + "_" + str2)) {
            LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str2);
            if (d == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072xG\u0005\u0007%s", "0", str2);
                return false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072y2\u0005\u0007%s\u0005\u0007%s", "0", str2, d.version);
            f(str, str2, d.version);
        } else {
            com.xunmeng.pinduoduo.arch.vita.p.a p2 = p();
            if (p2.f("delete_" + str + "_" + str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072y3\u0005\u0007%s", "0", str2);
                g(str, str2);
                com.xunmeng.pinduoduo.arch.vita.p.a p3 = p();
                p3.getBoolean("delete_" + str + "_" + str2, false);
            } else {
                Set<String> stringSet = q().getStringSet(str2, null);
                if (stringSet != null && stringSet.size() > 0) {
                    z(str, str2, stringSet);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072y4\u0005\u0007%s", "0", str2);
                    LocalComponentInfo d2 = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str2);
                    if (d2 == null) {
                        return false;
                    }
                    f(str, str2, d2.version);
                }
            }
        }
        return true;
    }

    public void b(final String str, final String str2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "CompIndexHelper#reportResourceInfoByCompRepresent", new Runnable(this, str, str2) { // from class: com.xunmeng.pinduoduo.arch.vita.ag

            /* renamed from: a  reason: collision with root package name */
            private final af f8425a;
            private final String b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                this.f8425a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8425a = this;
                this.b = str;
                this.c = str2;
            }
        });
    }

    public List<String> c(String str, String str2) {
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return new ArrayList(Arrays.asList(str));
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str);
            if (d == null) {
                return null;
            }
            if (TextUtils.isEmpty(d.dirName)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072tp\u0005\u0007%s", "0", str);
                return null;
            }
            return d(d.dirName, str2);
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072t7\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return null;
    }

    public List<String> d(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ArrayList arrayList = new ArrayList();
            if (r(str)) {
                String n = com.xunmeng.pinduoduo.arch.vita.utils.z.n(str2);
                Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(this.j, str);
                if (map == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072tA", "0");
                    return arrayList;
                }
                for (Map.Entry entry : map.entrySet()) {
                    if (entry != null) {
                        String str3 = (String) entry.getKey();
                        Set set = (Set) entry.getValue();
                        if (!TextUtils.isEmpty(str3) && set != null && set.contains(n)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tV\u0005\u0007%s", "0", n);
                            arrayList.add(str3);
                        }
                    }
                }
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072u6\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            }
            return arrayList;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072tz\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return null;
    }

    public boolean e(String str, String str2, String str3, String str4) {
        synchronized (w(str)) {
            try {
                try {
                    Set<String> s = com.xunmeng.pinduoduo.arch.vita.b.a.g().s(str, str2, str3);
                    HashSet hashSet = new HashSet();
                    for (String str5 : s) {
                        if (!str5.endsWith("/")) {
                            hashSet.add(str5);
                        }
                    }
                    z(str, str2, hashSet);
                    if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str, str4)) {
                        A(str4, str2);
                        g(str4, str2);
                    }
                    com.xunmeng.pinduoduo.arch.vita.p.a p = p();
                    p.putBoolean("update_" + str + "_" + str2, true).commit();
                    B(str).putStringSet(str2, hashSet).commit();
                    com.xunmeng.pinduoduo.arch.vita.p.a p2 = p();
                    p2.putBoolean("update_" + str + "_" + str2, false).commit();
                } catch (Exception e) {
                    Logger.e("Vita.CompIndexHelper", "upgradeCreateIndex exception", e);
                    A(str, str2);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public boolean f(String str, String str2, String str3) {
        synchronized (w(str)) {
            try {
                try {
                    Set<String> s = com.xunmeng.pinduoduo.arch.vita.b.a.g().s(str, str2, str3);
                    HashSet hashSet = new HashSet();
                    for (String str4 : s) {
                        if (!str4.endsWith("/")) {
                            hashSet.add(str4);
                        }
                    }
                    z(str, str2, hashSet);
                    com.xunmeng.pinduoduo.arch.vita.p.a p = p();
                    p.putBoolean("update_" + str + "_" + str2, true).commit();
                    q().putStringSet(str2, hashSet).commit();
                    com.xunmeng.pinduoduo.arch.vita.p.a p2 = p();
                    p2.putBoolean("update_" + str + "_" + str2, false).commit();
                } catch (Exception e) {
                    Logger.e("Vita.CompIndexHelper", "upgradeCreateIndex exception", e);
                    A(str, str2);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, String str2) {
        List<String> c = c(str, str2);
        t(c, str2);
        u(str, c, str2);
    }
}
