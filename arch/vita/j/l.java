package com.xunmeng.pinduoduo.arch.vita.j;

import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.vita.an;
import com.xunmeng.pinduoduo.arch.vita.database.uri.UriInfo;
import com.xunmeng.pinduoduo.arch.vita.database.uri.UriTableAccessException;
import com.xunmeng.pinduoduo.arch.vita.fs.b.a;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.s;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l implements an {
    public static com.android.efix.a d;
    private static final boolean l = AbTest.isTrue("vita_uri_load_optimize_6980", false);
    private final com.xunmeng.pinduoduo.arch.vita.database.e n;
    private final com.xunmeng.pinduoduo.arch.vita.fs.b.a o;
    private final a.InterfaceC0470a r;
    private final Map<String, List<UriInfo>> m = new ConcurrentHashMap();
    private volatile boolean p = false;
    private volatile boolean q = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void j() {
        if (!com.android.efix.d.c(new Object[0], this, d, false, 4514).f1422a && !this.p) {
            this.n.a();
            t();
        }
    }

    private synchronized void t() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 4515).f1422a) {
            return;
        }
        if (this.p) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (l) {
                List<String> list = (List) com.xunmeng.pinduoduo.arch.vita.utils.o.c(com.xunmeng.pinduoduo.arch.vita.b.a.h().b("component.uri_preload_component", "[]"), new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.arch.vita.j.c_2$2
                }.getType());
                if (list != null && !list.isEmpty()) {
                    u(this.n.safelyUriDao().loadByCompIds(list));
                }
            } else {
                u(this.n.safelyUriDao().loadAll());
            }
            if (z.b() && TextUtils.equals("true", com.xunmeng.pinduoduo.arch.vita.b.a.h().c("vita_switch_uri_do_completeness_check", "false"))) {
                ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaUriManagerImpl#doCompletenessCheck", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.j.m

                    /* renamed from: a  reason: collision with root package name */
                    private final l f8563a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8563a.k();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8563a = this;
                    }
                });
            }
        } catch (UriTableAccessException unused) {
            u(w());
        }
        this.p = true;
        p.e(System.currentTimeMillis() - currentTimeMillis);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Aw", "0");
    }

    private synchronized void u(List<UriInfo> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, d, false, 4525).f1422a) {
            return;
        }
        if (list.isEmpty()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            UriInfo uriInfo = (UriInfo) V.next();
            if (uriInfo != null) {
                List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, uriInfo.uri);
                if (list2 == null) {
                    list2 = new ArrayList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.m, uriInfo.uri, list2);
                }
                list2.remove(uriInfo);
                list2.add(uriInfo);
            }
        }
    }

    private synchronized void v(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, d, false, 4526).f1422a) {
            return;
        }
        for (Map.Entry<String, List<UriInfo>> entry : this.m.entrySet()) {
            if (entry != null && entry.getValue() != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(entry.getValue());
                while (V.hasNext()) {
                    UriInfo uriInfo = (UriInfo) V.next();
                    if (uriInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, uriInfo.compId)) {
                        V.remove();
                    }
                }
            }
        }
    }

    private List<UriInfo> w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 4527);
        if (c.f1422a) {
            return (List) c.b;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072B6", "0");
        ArrayList arrayList = new ArrayList();
        for (LocalComponentInfo localComponentInfo : this.o.a()) {
            arrayList.addAll(y(localComponentInfo));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public synchronized void k() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 4530).f1422a) {
            return;
        }
        HashSet<LocalComponentInfo> hashSet = new HashSet();
        Collection<LocalComponentInfo> a2 = this.o.a();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet2 = new HashSet();
        if (l) {
            try {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.n.safelyUriDao().loadAll());
                while (V.hasNext()) {
                    UriInfo uriInfo = (UriInfo) V.next();
                    if (uriInfo != null) {
                        if (TextUtils.isEmpty(uriInfo.compId) || TextUtils.isEmpty(uriInfo.uri) || uriInfo.uri.startsWith("http://") || this.o.b(uriInfo.compId) == null) {
                            arrayList.add(uriInfo);
                        }
                        if (!TextUtils.isEmpty(uriInfo.compId)) {
                            hashSet2.add(uriInfo.compId);
                        }
                    }
                }
            } catch (UriTableAccessException e) {
                Logger.e("Vita.VitaUriManagerImpl", "doCompletenessCheck, load all uri error!", e);
            }
        } else {
            for (Map.Entry<String, List<UriInfo>> entry : this.m.entrySet()) {
                if (entry != null && entry.getValue() != null && !entry.getValue().isEmpty()) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(entry.getValue());
                    while (V2.hasNext()) {
                        UriInfo uriInfo2 = (UriInfo) V2.next();
                        if (uriInfo2 != null) {
                            if (TextUtils.isEmpty(uriInfo2.compId) || TextUtils.isEmpty(uriInfo2.uri) || uriInfo2.uri.startsWith("http://") || this.o.b(uriInfo2.compId) == null) {
                                arrayList.add(uriInfo2);
                            }
                            if (!TextUtils.isEmpty(uriInfo2.compId)) {
                                hashSet2.add(uriInfo2.compId);
                            }
                        }
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            z(arrayList);
            p.f(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList));
        }
        for (LocalComponentInfo localComponentInfo : a2) {
            if (localComponentInfo != null && localComponentInfo.schemas != null && !localComponentInfo.schemas.isEmpty() && !hashSet2.contains(localComponentInfo.uniqueName)) {
                hashSet.add(localComponentInfo);
            }
        }
        for (LocalComponentInfo localComponentInfo2 : hashSet) {
            if (localComponentInfo2 != null) {
                f(localComponentInfo2, true);
            }
        }
    }

    private synchronized void z(List<UriInfo> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, d, false, 4580).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072DY\u0005\u0007%s", "0", list);
        if (list.isEmpty()) {
            return;
        }
        j();
        try {
            this.n.safelyUriDao().deleteAll(list);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Eo\u0005\u0007%s", "0", list);
        } catch (UriTableAccessException unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ey\u0005\u0007%s", "0", list);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.an
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 4517).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072AN", "0");
        j();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.an
    public boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 4519);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.p && !this.q) {
            this.q = true;
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaUriManagerImpl#init", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.j.n

                /* renamed from: a  reason: collision with root package name */
                private final l f8564a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8564a.j();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8564a = this;
                }
            });
        }
        return this.p;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.an
    public UriInfo c(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, d, false, 4521);
        if (c.f1422a) {
            return (UriInfo) c.b;
        }
        j();
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, str);
        if (list != null && !list.isEmpty()) {
            return (UriInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        }
        if (l) {
            if (!z.c()) {
                try {
                    List<UriInfo> load = this.n.safelyUriDao().load(str);
                    if (!load.isEmpty()) {
                        u(load);
                        return (UriInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(load, 0);
                    }
                    return null;
                } catch (UriTableAccessException e) {
                    Logger.e("Vita.VitaUriManagerImpl", "getUriInfo, load uri: " + str + " error!", e);
                    return null;
                }
            }
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaUriManagerImpl#getUriInfo", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.arch.vita.j.o

                /* renamed from: a  reason: collision with root package name */
                private final l f8565a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8565a.i(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8565a = this;
                    this.b = str;
                }
            });
            return null;
        }
        return null;
    }

    public boolean e(LocalComponentInfo localComponentInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{localComponentInfo}, this, d, false, 4535);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (localComponentInfo.schemas == null || localComponentInfo.schemas.isEmpty() || (!z.b() && !this.p)) ? false : true;
    }

    public synchronized void f(LocalComponentInfo localComponentInfo, boolean z) {
        if (com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 4539).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072BA\u0005\u0007%s", "0", localComponentInfo);
        j();
        List<UriInfo> y = y(localComponentInfo);
        if (y.isEmpty()) {
            return;
        }
        u(y);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072BN\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, y);
        if (!z) {
            return;
        }
        try {
            this.n.safelyUriDao().insertAll(y);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072BO\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, y);
        } catch (UriTableAccessException unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ca\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, y);
        }
    }

    public synchronized void g(LocalComponentInfo localComponentInfo, boolean z) {
        if (com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 4560).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072CR\u0005\u0007%s", "0", localComponentInfo);
        j();
        String str = localComponentInfo.uniqueName;
        if (str == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072CS", "0");
            return;
        }
        v(str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Df\u0005\u0007%s", "0", localComponentInfo);
        if (!z) {
            return;
        }
        try {
            this.n.safelyUriDao().deleteByCompId(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dq\u0005\u0007%s", "0", localComponentInfo);
        } catch (UriTableAccessException unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072DM\u0005\u0007%s", "0", localComponentInfo);
        }
    }

    public synchronized void h(LocalComponentInfo localComponentInfo, boolean z) {
        if (com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 4584).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072EU\u0005\u0007%s", "0", localComponentInfo);
        j();
        g(localComponentInfo, z);
        f(localComponentInfo, z);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072F6\u0005\u0007%s", "0", localComponentInfo);
    }

    private List<UriInfo> y(LocalComponentInfo localComponentInfo) {
        File file;
        String str;
        long j;
        String str2;
        char c = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{localComponentInfo}, this, d, false, 4544);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        ArrayList arrayList = new ArrayList();
        if (localComponentInfo != null && localComponentInfo.uniqueName != null && localComponentInfo.version != null && localComponentInfo.schemas != null && !localComponentInfo.schemas.isEmpty() && localComponentInfo.dirName != null) {
            if (localComponentInfo.schemas.remove("http") && !localComponentInfo.schemas.contains("https")) {
                localComponentInfo.schemas.add("https");
            }
            String str3 = localComponentInfo.uniqueName;
            File file2 = new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str3), localComponentInfo.dirName);
            Md5Checker a2 = s.a(new File(file2, str3 + ".md5checker").getAbsolutePath());
            String str4 = "0";
            int i = 2;
            String str5 = com.pushsdk.a.d;
            if (a2 != null && a2.md5PackMap != null && !a2.md5PackMap.isEmpty()) {
                String str6 = str3 + ".manifest";
                if (!TextUtils.isEmpty(localComponentInfo.getAbsFilesDir())) {
                    file2 = new File(localComponentInfo.getAbsFilesDir());
                }
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(localComponentInfo.schemas);
                while (V.hasNext()) {
                    String str7 = (String) V.next();
                    for (Map.Entry<String, Md5Checker.Md5Pack> entry : a2.md5PackMap.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            Md5Checker.Md5Pack value = entry.getValue();
                            if (key != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(key, str6)) {
                                String str8 = str7 + "://" + key;
                                File file3 = new File(file2, key);
                                if (file3.isFile()) {
                                    str = file3.getAbsolutePath();
                                    file = file2;
                                } else {
                                    file = file2;
                                    Object[] objArr = new Object[i];
                                    objArr[c] = localComponentInfo;
                                    objArr[1] = file3;
                                    Logger.logW(str5, "\u0005\u00072CE\u0005\u0007%s\u0005\u0007%s", str4, objArr);
                                    str = str5;
                                }
                                Md5Checker md5Checker = a2;
                                if (value != null) {
                                    j = value.length;
                                } else {
                                    j = 0;
                                }
                                if (value != null) {
                                    str2 = value.md5;
                                } else {
                                    str2 = null;
                                }
                                String str9 = str5;
                                arrayList.add(new UriInfo(str8, str3, localComponentInfo.version, key, str, j, str2));
                                str4 = str4;
                                str5 = str9;
                                a2 = md5Checker;
                                file2 = file;
                                str3 = str3;
                                str6 = str6;
                                str7 = str7;
                                c = 0;
                                i = 2;
                            }
                        }
                    }
                }
                return arrayList;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Cl\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo, a2);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(String str) {
        String str2;
        try {
            List<UriInfo> load = this.n.safelyUriDao().load(str);
            u(load);
            if (!load.isEmpty()) {
                String scheme = r.a(str).getScheme();
                UriInfo uriInfo = (UriInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(load, 0);
                if (uriInfo != null) {
                    str2 = uriInfo.compId;
                } else {
                    str2 = com.pushsdk.a.d;
                }
                p.d("invokeOnMainThread", scheme, str2);
            }
        } catch (UriTableAccessException e) {
            Logger.e("Vita.VitaUriManagerImpl", "getUriInfo, load uri: " + str + " error!", e);
        }
    }

    public l(com.xunmeng.pinduoduo.arch.vita.database.e eVar, com.xunmeng.pinduoduo.arch.vita.fs.b.a aVar) {
        a.InterfaceC0470a interfaceC0470a = new a.InterfaceC0470a() { // from class: com.xunmeng.pinduoduo.arch.vita.j.l.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8562a;

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void b(LocalComponentInfo localComponentInfo, boolean z) {
                if (!com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8562a, false, 4498).f1422a && l.this.e(localComponentInfo)) {
                    l.this.g(localComponentInfo, z);
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void d(LocalComponentInfo localComponentInfo, boolean z) {
                if (!com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8562a, false, 4493).f1422a && l.this.e(localComponentInfo)) {
                    l.this.f(localComponentInfo, z);
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void e(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (!com.android.efix.d.c(new Object[]{localComponentInfo, localComponentInfo2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8562a, false, 4495).f1422a && l.this.e(localComponentInfo2)) {
                    l.this.h(localComponentInfo2, z);
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void f(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (!com.android.efix.d.c(new Object[]{localComponentInfo, localComponentInfo2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8562a, false, 4497).f1422a && l.this.e(localComponentInfo2)) {
                    l.this.h(localComponentInfo2, z);
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void g(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (!com.android.efix.d.c(new Object[]{localComponentInfo, localComponentInfo2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8562a, false, 4499).f1422a && !TextUtils.isEmpty(localComponentInfo2.getAbsFilesDir()) && !j$$ExternalSynthetic0.m0(localComponentInfo.getAbsFilesDir(), localComponentInfo2.getAbsFilesDir()) && l.this.e(localComponentInfo2)) {
                    l.this.h(localComponentInfo2, z);
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void h(LocalComponentInfo localComponentInfo, boolean z) {
                if (!com.android.efix.d.c(new Object[]{localComponentInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8562a, false, 4502).f1422a && l.this.e(localComponentInfo)) {
                    l.this.h(localComponentInfo, z);
                }
            }
        };
        this.r = interfaceC0470a;
        this.n = eVar;
        this.o = aVar;
        aVar.j(interfaceC0470a);
    }
}
