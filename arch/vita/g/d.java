package com.xunmeng.pinduoduo.arch.vita.g;

import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.fs.b.a;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.NewDirCompUtils;
import com.xunmeng.pinduoduo.arch.vita.utils.o;
import com.xunmeng.pinduoduo.arch.vita.utils.q;
import com.xunmeng.pinduoduo.arch.vita.utils.s;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements i {

    /* renamed from: a  reason: collision with root package name */
    public f f8497a;
    private final com.xunmeng.pinduoduo.arch.vita.p.a j = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita-upgrading-comp-pool", true, null);
    private final a.InterfaceC0470a k;

    private void l(String str) {
        File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z() + File.separator + str);
        if (!l.G(file)) {
            return;
        }
        File a2 = com.xunmeng.pinduoduo.arch.vita.b.a.g().a();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xY\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(StorageApi.b(file, new File(a2, file.getName() + "_" + System.currentTimeMillis()), "com.xunmeng.pinduoduo.arch.vita.e.d_0")));
        com.xunmeng.pinduoduo.arch.vita.b.a.g().b();
    }

    public List<LocalComponentInfo> f() {
        String[] b = this.j.b();
        if (b != null && b.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : b) {
                LocalComponentInfo e = e(str);
                if (e != null) {
                    arrayList.add(e);
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072uI\u0005\u0007%s", "0", Integer.valueOf(l.u(arrayList)));
            return arrayList;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.i
    public void i() {
        int i;
        char c;
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vY", "0");
        long currentTimeMillis = System.currentTimeMillis();
        Collection<LocalComponentInfo> a2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().a();
        if (a2.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072vZ", "0");
            return;
        }
        HashSet<LocalComponentInfo> hashSet = new HashSet();
        int i2 = 0;
        for (LocalComponentInfo localComponentInfo : a2) {
            if (!localComponentInfo.useNewDir) {
                i2++;
                if (NewDirCompUtils.a(localComponentInfo.uniqueName)) {
                    hashSet.add(localComponentInfo);
                }
            }
        }
        this.f8497a.a(a2.size(), i2, hashSet.size());
        if (hashSet.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072wi", "0");
            return;
        }
        int i3 = 1;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072wA\u0005\u0007%s", "0", Integer.valueOf(hashSet.size()));
        for (LocalComponentInfo localComponentInfo2 : hashSet) {
            Object[] objArr = new Object[i3];
            objArr[0] = localComponentInfo2.uniqueName;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072wB\u0005\u0007%s", "0", objArr);
            com.xunmeng.pinduoduo.arch.vita.fs.d.a x = k.a().x(localComponentInfo2.getCompId());
            if (x == null) {
                Object[] objArr2 = new Object[i3];
                objArr2[0] = localComponentInfo2.uniqueName;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072wN\u0005\u0007%s", "0", objArr2);
                this.f8497a.b(localComponentInfo2.uniqueName, "fail", localComponentInfo2.version, "lock");
            } else if (x.x_()) {
                Object[] objArr3 = new Object[i3];
                objArr3[0] = localComponentInfo2.uniqueName;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072x6\u0005\u0007%s", "0", objArr3);
            } else if (localComponentInfo2.useNewDir) {
                Object[] objArr4 = new Object[i3];
                objArr4[0] = localComponentInfo2.uniqueName;
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072x7\u0005\u0007%s", "0", objArr4);
                x.k();
            } else {
                List<String> d = x.d();
                d.add(x.c() + ".manifest");
                d.add(x.c() + ".md5checker");
                final String str = localComponentInfo2.dirName;
                String str2 = localComponentInfo2.uniqueName + File.separator + localComponentInfo2.version;
                l(str2);
                Iterator V = l.V(d);
                while (true) {
                    if (V.hasNext()) {
                        String str3 = (String) V.next();
                        String str4 = com.xunmeng.pinduoduo.arch.vita.b.a.y() + File.separator + localComponentInfo2.dirName + File.separator + str3;
                        StringBuilder sb = new StringBuilder();
                        Iterator it = V;
                        sb.append(com.xunmeng.pinduoduo.arch.vita.b.a.z());
                        sb.append(File.separator);
                        sb.append(str2);
                        sb.append(File.separator);
                        sb.append(str3);
                        if (!com.xunmeng.pinduoduo.arch.vita.utils.i.c(new File(str4), new File(sb.toString()))) {
                            c = 0;
                            i = 1;
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00072xl\u0005\u0007%s\u0005\u0007%s", "0", x.c(), str3);
                            z = false;
                            break;
                        }
                        V = it;
                    } else {
                        i = 1;
                        c = 0;
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Object[] objArr5 = new Object[i];
                    objArr5[c] = localComponentInfo2.uniqueName;
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072xm\u0005\u0007%s", "0", objArr5);
                    this.f8497a.b(localComponentInfo2.uniqueName, "fail", localComponentInfo2.version, "copy");
                    x.k();
                } else {
                    localComponentInfo2.dirName = str2;
                    localComponentInfo2.useNewDir = true;
                    b(localComponentInfo2.uniqueName, localComponentInfo2);
                    if (!h(localComponentInfo2, false).f8501a) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072xn\u0005\u0007%s", "0", localComponentInfo2.uniqueName);
                        this.f8497a.b(localComponentInfo2.uniqueName, "fail", localComponentInfo2.version, "check");
                        x.k();
                    } else {
                        c(localComponentInfo2.uniqueName);
                        x.k();
                        this.f8497a.b(localComponentInfo2.uniqueName, "succ", localComponentInfo2.version, com.pushsdk.a.d);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xo\u0005\u0007%s", "0", localComponentInfo2.uniqueName);
                        HandlerBuilder.shareHandler(ThreadBiz.BS).post("VitaManager#delayVitaGc", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.g.d.2
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072uN\u0005\u0007%s", "0", str);
                                com.xunmeng.pinduoduo.arch.vita.b.a.g().p(str);
                            }
                        });
                    }
                }
                i3 = 1;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072xL\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(hashSet.size()), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
    }

    public d() {
        a.InterfaceC0470a interfaceC0470a = new a.InterfaceC0470a() { // from class: com.xunmeng.pinduoduo.arch.vita.g.d.1
            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void b(LocalComponentInfo localComponentInfo, boolean z) {
                if (!z) {
                    return;
                }
                d.this.c(localComponentInfo.getCompId());
                if (!localComponentInfo.useNewDir) {
                    return;
                }
                File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z() + File.separator + localComponentInfo.dirName);
                com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, "com.xunmeng.pinduoduo.arch.vita.patch.DefaultUpgradingCompPool");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072uW\u0005\u0007%s", "0", file.getAbsolutePath());
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void d(LocalComponentInfo localComponentInfo, boolean z) {
                if (!z) {
                    return;
                }
                d.this.c(localComponentInfo.getCompId());
                if (!localComponentInfo.useNewDir) {
                    return;
                }
                d.this.f8497a.c(localComponentInfo.uniqueName, "nullToNew", "0", localComponentInfo.version);
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void e(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (!z) {
                    return;
                }
                d.this.c(localComponentInfo2.getCompId());
                if (!localComponentInfo.useNewDir && !localComponentInfo2.useNewDir) {
                    return;
                }
                if (localComponentInfo.useNewDir && !localComponentInfo2.useNewDir) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072um\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.uniqueName, localComponentInfo.dirName);
                    d.this.f8497a.c(localComponentInfo2.uniqueName, "newToOld", localComponentInfo.version, localComponentInfo2.version);
                    com.xunmeng.pinduoduo.sensitive_api.storage.l.e(new File(com.xunmeng.pinduoduo.arch.vita.b.a.z() + File.separator + localComponentInfo.dirName), "com.xunmeng.pinduoduo.arch.vita.patch.DefaultUpgradingCompPool");
                } else if (!localComponentInfo.useNewDir && localComponentInfo2.useNewDir) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072uL\u0005\u0007%s\u0005\u0007%s", "0", localComponentInfo.uniqueName, localComponentInfo.dirName);
                    d.this.f8497a.c(localComponentInfo2.uniqueName, "oldToNew", localComponentInfo.version, localComponentInfo2.version);
                    com.xunmeng.pinduoduo.arch.vita.b.a.g().p(localComponentInfo.dirName);
                } else {
                    d.this.f8497a.c(localComponentInfo2.uniqueName, "newToNew", localComponentInfo.version, localComponentInfo2.version);
                    File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z() + File.separator + localComponentInfo.dirName);
                    com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, "com.xunmeng.pinduoduo.arch.vita.patch.DefaultUpgradingCompPool");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072uM\u0005\u0007%s", "0", file.getAbsolutePath());
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void f(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                if (!z) {
                    return;
                }
                d.this.c(localComponentInfo2.getCompId());
                if (!localComponentInfo.useNewDir) {
                    return;
                }
                File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z() + File.separator + localComponentInfo.dirName);
                com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, "com.xunmeng.pinduoduo.arch.vita.patch.DefaultUpgradingCompPool");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072uV\u0005\u0007%s", "0", file.getAbsolutePath());
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void g(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
                com.xunmeng.pinduoduo.arch.vita.fs.b.c.e(this, localComponentInfo, localComponentInfo2, z);
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
            public void h(LocalComponentInfo localComponentInfo, boolean z) {
                com.xunmeng.pinduoduo.arch.vita.fs.b.c.f(this, localComponentInfo, z);
            }
        };
        this.k = interfaceC0470a;
        com.xunmeng.pinduoduo.arch.vita.b.a.d().g().j(interfaceC0470a);
        this.f8497a = new g();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.i
    public void b(String str, LocalComponentInfo localComponentInfo) {
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str)) {
            return;
        }
        this.j.putString(str, o.b(localComponentInfo));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072uq\u0005\u0007%s", "0", localComponentInfo);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.i
    public void c(String str) {
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str)) {
            return;
        }
        this.j.remove(str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ur\u0005\u0007%s", "0", str);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.i
    public boolean d(String str, String str2) {
        LocalComponentInfo e;
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str) || com.xunmeng.pinduoduo.vita.patch.b.d.b(str2) || (e = e(str)) == null) {
            return false;
        }
        LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(str);
        if (b == null) {
            return true;
        }
        return v.d(e.version, b.version);
    }

    public LocalComponentInfo e(String str) {
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str)) {
            return null;
        }
        return (LocalComponentInfo) o.d(this.j.a(str), LocalComponentInfo.class);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.i
    public void g() {
        List<LocalComponentInfo> f = f();
        if (f != null && l.u(f) != 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072uJ\u0005\u0007%s", "0", Integer.valueOf(l.u(f)));
            Iterator V = l.V(f);
            while (V.hasNext()) {
                LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072uY\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(h(localComponentInfo, true).f8501a), localComponentInfo.getCompId(), localComponentInfo.version);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g.i
    public h h(LocalComponentInfo localComponentInfo, boolean z) {
        String compId = localComponentInfo.getCompId();
        File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z() + File.separator + localComponentInfo.dirName);
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.arch.vita.e.d_0#a");
        }
        File file2 = new File(com.xunmeng.pinduoduo.arch.vita.b.a.z(), localComponentInfo.dirName);
        Md5Checker a2 = s.a(new File(file2, compId + ".md5checker").getAbsolutePath());
        boolean z2 = true;
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072vh\u0005\u0007%s", "0", localComponentInfo.uniqueName);
            return new h(false, "md5 checker is null");
        }
        Pair<Boolean, String> validateMd5 = a2.validateMd5(file);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072vi\u0005\u0007%s\u0005\u0007%s", "0", compId, validateMd5.first);
        if (!p.g((Boolean) validateMd5.first)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072vD", "0");
            com.xunmeng.pinduoduo.arch.vita.b.a.e().d("upgradeFromUpgradingPoolMd5CheckFail", compId, q.a("errMsg", (String) validateMd5.second).c());
            return new h(false, "md5 check failed");
        }
        if (z) {
            z2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().p().a(compId).o(localComponentInfo);
        } else {
            LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(compId);
            if (b != null && !v.d(localComponentInfo.version, b.version)) {
                if (l.R(b.version, localComponentInfo.version)) {
                    z2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().g(localComponentInfo);
                }
            } else {
                z2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().c(localComponentInfo);
            }
        }
        return new h(z2, "upgradeLocalCompInfo failed");
    }
}
