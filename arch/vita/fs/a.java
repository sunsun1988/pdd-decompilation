package com.xunmeng.pinduoduo.arch.vita.fs;

import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.fs.c.e;
import com.xunmeng.pinduoduo.arch.vita.fs.d.f;
import com.xunmeng.pinduoduo.arch.vita.fs.d.j;
import com.xunmeng.pinduoduo.arch.vita.fs.d.k;
import com.xunmeng.pinduoduo.arch.vita.g.h;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.n.m;
import com.xunmeng.pinduoduo.arch.vita.n.t;
import com.xunmeng.pinduoduo.arch.vita.utils.i;
import com.xunmeng.pinduoduo.arch.vita.utils.q;
import com.xunmeng.pinduoduo.arch.vita.utils.s;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.arch.vita.utils.w;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import com.xunmeng.pinduoduo.sensitive_api.storage.l;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.ac;
import com.xunmeng.pinduoduo.vita.patch.inner.Md5Checker;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f8467a;
    private final d r;
    private final com.xunmeng.pinduoduo.arch.vita.fs.b.a s;
    private final al t;
    private final String u;
    private final e v;
    private final m w;
    private final t y;
    private final boolean z;
    private final Map<String, Md5Checker> x = new HashMap();
    public final PddHandler b = HandlerBuilder.getWorkHandler(ThreadBiz.BS);

    private void A() {
        File A = com.xunmeng.pinduoduo.arch.vita.b.a.A();
        File file = new File(A, this.u + ".vlock");
        File A2 = com.xunmeng.pinduoduo.arch.vita.b.a.A();
        File file2 = new File(A2, this.u + "-patch.vlock");
        l.d(file, "BS");
        l.d(file2, "BS");
    }

    private Md5Checker B(String str) {
        Md5Checker md5Checker = (Md5Checker) com.xunmeng.pinduoduo.aop_defensor.l.h(this.x, str);
        if (md5Checker != null) {
            return md5Checker;
        }
        LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(this.f8467a);
        if (d == null) {
            return null;
        }
        File file = new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(d.uniqueName), d.dirName);
        Md5Checker a2 = s.a(new File(file, this.f8467a + ".md5checker").getAbsolutePath());
        if (a2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.x, str, a2);
        }
        return a2;
    }

    public j c(final f fVar, int i, boolean z, boolean z2) {
        com.xunmeng.pinduoduo.arch.vita.fs.d.m mVar;
        Pair<Boolean, String> validateFileLength;
        fVar.a(this.f8467a);
        C(this.f8467a);
        boolean m = m(this.f8467a);
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        this.v.b("getReadableComponent");
        long currentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
        LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(this.f8467a);
        if (d == null) {
            this.v.d("getReadableComponent");
            return null;
        } else if (z && !this.y.a(d.uniqueName, d.version)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072uA\u0005\u0007%s\u0005\u0007%s", "0", d.uniqueName, d.version);
            this.v.d("getReadableComponent");
            if (com.xunmeng.pinduoduo.arch.vita.b.a.b().t()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072v8\u0005\u0007%s", "0", this.f8467a);
                com.xunmeng.pinduoduo.arch.vita.b.a.m().y(this.f8467a);
                return null;
            }
            return null;
        } else {
            fVar.b(this.f8467a, d.version, m, currentThreadTimeMillis2 - currentThreadTimeMillis);
            Md5Checker B = B(d.version);
            if (w.g()) {
                mVar = new com.xunmeng.pinduoduo.arch.vita.fs.d.m(this, d, B);
            } else {
                mVar = new com.xunmeng.pinduoduo.arch.vita.fs.d.m(this, d);
            }
            if (B == null) {
                com.xunmeng.pinduoduo.arch.vita.fs.d.c.b(this.f8467a, "md5Checker is null");
                fVar.d(this.f8467a, mVar);
                this.v.d("getReadableComponent");
                if (z2) {
                    this.w.d(this.f8467a, 32);
                    d();
                    return null;
                }
                return null;
            }
            mVar.t(B);
            if (i == 1) {
                validateFileLength = B.validateMd5(mVar.s());
            } else {
                validateFileLength = B.validateFileLength(mVar.s());
            }
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072va\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, validateFileLength.first, Integer.valueOf(i));
            if (!p.g((Boolean) validateFileLength.first)) {
                com.xunmeng.pinduoduo.arch.vita.fs.d.c.b(this.f8467a, (String) validateFileLength.second);
                fVar.d(this.f8467a, mVar);
                if (!this.z) {
                    this.v.d("getReadableComponent");
                    if (z2) {
                        this.w.d(this.f8467a, 31);
                        d();
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072vN\u0005\u0007%s", "0", this.f8467a);
                    return null;
                }
            } else {
                fVar.c(this.f8467a, mVar);
            }
            final Throwable th = new Throwable();
            this.b.postAtTime("Component#unReleaseTimeout", new Runnable(this, th) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.b

                /* renamed from: a  reason: collision with root package name */
                private final a f8473a;
                private final Throwable b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8473a.q(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8473a = this;
                    this.b = th;
                }
            }, th, SystemClock.uptimeMillis() + Consts.UPLOAD_TIME_OUT);
            mVar.u(new k.a() { // from class: com.xunmeng.pinduoduo.arch.vita.fs.a.1
                @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.k.a
                public void d(j jVar) {
                    a.this.b.removeCallbacksAndMessages(th);
                    fVar.e(a.this.f8467a, jVar);
                }

                @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.k.a
                public void e(j jVar) {
                    com.xunmeng.pinduoduo.arch.vita.fs.d.c.d(jVar.c());
                    jVar.k();
                }
            });
            return mVar;
        }
    }

    public boolean d() {
        Logger.i("Vita.ComponentManager", "uninstall comp: " + this.f8467a, new Throwable());
        if (com.xunmeng.pinduoduo.arch.vita.b.a.m().j().contains(this.f8467a)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072vO\u0005\u0007%s", "0", this.f8467a);
            return false;
        } else if (this.s.b(this.f8467a) == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072vQ\u0005\u0007%s", "0", this.f8467a);
            return true;
        } else if (!j("uninstallComp", 2000L)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072vR\u0005\u0007%s", "0", this.f8467a);
            this.w.d(this.f8467a, 36);
            return false;
        } else {
            LocalComponentInfo d = this.s.d(this.f8467a);
            com.xunmeng.pinduoduo.arch.vita.b.a.d().z().c(this.f8467a);
            k("uninstallComp");
            if (d == null) {
                return false;
            }
            this.t.i(d.uniqueName, d.dirName, d.version, "deleteCompByBiz");
            A();
            return true;
        }
    }

    public Pair<Boolean, String> f(String str, LocalComponentInfo localComponentInfo) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.v.e("moveCompBack", 2000L)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072yJ\u0005\u0007%s", "0", this.f8467a);
            this.w.f(this.f8467a, 43, "try lock fail when move comp back");
            return new Pair<>(false, "try lock fail when move comp back");
        }
        String absFilesDir = localComponentInfo.getAbsFilesDir();
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(absFilesDir)) {
            this.v.g("moveCompBack");
            this.w.f(this.f8467a, 43, "absFilesDir is null");
            return new Pair<>(false, "absFilesDir is null");
        }
        try {
            File file = new File(absFilesDir);
            if (!file.exists()) {
                this.v.g("moveCompBack");
                this.w.f(this.f8467a, 43, "absFilesDir is not exists");
                return new Pair<>(false, "absFilesDir is not exists");
            }
            File file2 = new File(com.xunmeng.pinduoduo.arch.vita.b.a.x(str), localComponentInfo.dirName);
            Md5Checker a2 = s.a(new File(file2, str + ".md5checker").getAbsolutePath());
            if (a2 == null) {
                this.v.g("moveCompBack");
                this.w.f(this.f8467a, 43, "md5Checker is null");
                return new Pair<>(false, "md5Checker is null");
            }
            Pair<Boolean, String> validateMd5 = a2.validateMd5(file, true);
            if (!((Boolean) validateMd5.first).booleanValue()) {
                this.v.g("moveCompBack");
                this.w.f(this.f8467a, 43, "md5 check fail");
                return validateMd5;
            }
            Pair<Boolean, String> o = com.xunmeng.pinduoduo.arch.vita.b.a.g().o(str, localComponentInfo, absFilesDir);
            this.v.g("moveCompBack");
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072z9\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            return o;
        } catch (Exception e) {
            this.v.g("moveCompBack");
            this.w.f(this.f8467a, 43, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            return new Pair<>(false, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    public void g(String str) {
        C(this.f8467a);
        this.v.b(str);
    }

    public void h(String str) {
        this.v.d(str);
    }

    public boolean j(String str, long j) {
        return this.v.e(str, j);
    }

    public void k(String str) {
        this.v.g(str);
    }

    public void l(String str) {
        this.r.c().d(str);
        this.v.g(str);
    }

    public h n(LocalComponentInfo localComponentInfo, String str) {
        if (!i("upgradePatchComp", 5000L)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072zL", "0");
            return new h(false, "try lock write failed");
        }
        String str2 = com.xunmeng.pinduoduo.arch.vita.b.a.y() + File.separator + localComponentInfo.dirName;
        File file = new File(str2);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.arch.vita.fs.ComponentManager#a");
        }
        boolean a2 = i.a(str, str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zN\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, Boolean.valueOf(a2));
        if (!a2) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ap", "0");
            l("upgradePatchComp");
            com.xunmeng.pinduoduo.arch.vita.b.a.e().f("patchRenameFail", localComponentInfo.uniqueName);
            return new h(false, "rename file failed");
        }
        Md5Checker a3 = s.a(new File(new File(com.xunmeng.pinduoduo.arch.vita.b.a.y(), localComponentInfo.dirName), this.f8467a + ".md5checker").getAbsolutePath());
        if (a3 == null) {
            l("upgradePatchComp");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ar", "0");
            return new h(false, "md5 checker is null");
        }
        Pair<Boolean, String> validateMd5 = a3.validateMd5(file);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072As\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, validateMd5.first);
        if (!p.g((Boolean) validateMd5.first)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072AY", "0");
            l("upgradePatchComp");
            com.xunmeng.pinduoduo.arch.vita.b.a.e().d("patchMd5CheckFail", localComponentInfo.uniqueName, q.a("errMsg", (String) validateMd5.second).c());
            return new h(false, "md5 check failed");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072AZ\u0005\u0007%s", "0", this.f8467a);
        boolean c = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().c(localComponentInfo);
        l("upgradePatchComp");
        return new h(c, "addOrUpgradeLocalComp failed");
    }

    public boolean o(LocalComponentInfo localComponentInfo) {
        boolean z = true;
        if (!i("upgradeLocalCompInfo", 5000L)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072B1\u0005\u0007%s", "0", localComponentInfo.uniqueName);
            return false;
        }
        LocalComponentInfo b = this.s.b(this.f8467a);
        if (b != null && !v.d(localComponentInfo.version, b.version)) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(b.version, localComponentInfo.version)) {
                z = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().g(localComponentInfo);
            }
        } else {
            z = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().c(localComponentInfo);
        }
        l("upgradeLocalCompInfo");
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        this.t.n(this.f8467a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(Throwable th) {
        com.xunmeng.pinduoduo.arch.vita.fs.d.c.c(this.f8467a, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d dVar, com.xunmeng.pinduoduo.arch.vita.fs.b.a aVar, al alVar, String str, boolean z, m mVar) {
        this.r = dVar;
        this.s = aVar;
        this.t = alVar;
        this.f8467a = str;
        String a2 = com.xunmeng.pinduoduo.vita.patch.b.b.a(str);
        this.u = a2;
        File A = com.xunmeng.pinduoduo.arch.vita.b.a.A();
        this.v = e.a(new File(A, a2 + ".vlock"));
        this.y = com.xunmeng.pinduoduo.arch.vita.b.a.d().k();
        this.z = z;
        this.w = mVar;
    }

    private void C(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.xunmeng.pinduoduo.arch.vita.fs.d.c.a(str);
        }
    }

    public int e(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (ac.d(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072wq\u0005\u0007%s", "0", this.f8467a);
            return 0;
        } else if (z.c()) {
            Logger.e("Vita.ComponentManager", com.xunmeng.pinduoduo.aop_defensor.h.h("moveComponentInMainThread, compId: %s", this.f8467a), new Throwable());
            return 0;
        } else if (!this.v.e("moveComp", 2000L)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072ws\u0005\u0007%s", "0", this.f8467a);
            this.w.f(this.f8467a, 38, "try lock fail");
            return 0;
        } else {
            File file = new File(str);
            if ((!com.xunmeng.pinduoduo.aop_defensor.l.G(file) && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.arch.vita.fs.ComponentManager#a")) || !file.isDirectory()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072wX\u0005\u0007%s\u0005\u0007%s", "0", str, this.f8467a);
                this.w.f(this.f8467a, 38, com.xunmeng.pinduoduo.aop_defensor.h.h("path not found, path: %s", str));
                this.v.g("moveComp");
                return 0;
            }
            LocalComponentInfo b = this.s.b(this.f8467a);
            if (b != null && com.xunmeng.pinduoduo.vita.patch.b.d.a(b.version, str2)) {
                if (!com.xunmeng.pinduoduo.vita.patch.b.d.b(b.getAbsFilesDir()) && com.xunmeng.pinduoduo.vita.patch.b.d.a(file.getAbsolutePath(), new File(b.getAbsFilesDir()).getAbsolutePath())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072xz\u0005\u0007%s", "0", this.f8467a);
                    this.v.g("moveComp");
                    return 1;
                }
                com.xunmeng.pinduoduo.arch.vita.fs.d.l lVar = new com.xunmeng.pinduoduo.arch.vita.fs.d.l(b);
                if (com.xunmeng.pinduoduo.vita.patch.b.d.a(file.getAbsolutePath(), lVar.r().getAbsolutePath())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072xB\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, b.getAbsFilesDir());
                    this.v.g("moveComp");
                    return com.xunmeng.pinduoduo.vita.patch.b.d.b(b.getAbsFilesDir()) ? 1 : 0;
                }
                Md5Checker B = B(str2);
                if (B == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072xC\u0005\u0007%s", "0", this.f8467a);
                    this.w.f(this.f8467a, 38, "Md5Check is null");
                    this.v.g("moveComp");
                    return 0;
                } else if (p.g((Boolean) B.validateMd5(file, false).first)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072xD\u0005\u0007%s", "0", this.f8467a);
                    this.v.g("moveComp");
                    return 1;
                } else {
                    if (i.b(lVar.d(), lVar.s().getAbsolutePath(), str)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072y7\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, str);
                        if (p.g((Boolean) B.validateMd5(file, false).first)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072y9\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, str);
                            z2 = this.s.f(this.f8467a, str2, str);
                            z3 = true;
                        } else {
                            Logger.logW(com.pushsdk.a.d, "\u0005\u00072ya\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, str);
                            this.w.f(this.f8467a, 38, "md5 check fail");
                            z2 = false;
                        }
                        boolean z4 = z3;
                        z3 = z2;
                        z = z4;
                    } else {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072yH\u0005\u0007%s\u0005\u0007%s", "0", this.f8467a, str);
                        this.w.f(this.f8467a, 38, "copy fail");
                        z = false;
                    }
                    this.v.g("moveComp");
                    if (z3) {
                        com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().execute(new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.fs.c

                            /* renamed from: a  reason: collision with root package name */
                            private final a f8486a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f8486a.p();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f8486a = this;
                            }
                        });
                    }
                    if (z) {
                        return 1;
                    }
                    return -1;
                }
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072x0\u0005\u0007%s", "0", this.f8467a);
            this.v.g("moveComp");
            return 0;
        }
    }

    public boolean i(String str, long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.r.c().c(str, j)) {
            if (this.v.e(str, j - (SystemClock.uptimeMillis() - uptimeMillis))) {
                return true;
            }
            this.r.c().d(str);
            return false;
        }
        return false;
    }

    public boolean m(String str) {
        com.xunmeng.pinduoduo.arch.vita.model.b a2 = com.xunmeng.pinduoduo.arch.vita.b.a.o().a(str);
        if (a2 == null) {
            return false;
        }
        LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str);
        if (d != null && !v.a(d.version, a2.l())) {
            return false;
        }
        boolean I = com.xunmeng.pinduoduo.arch.vita.b.a.m().I(str, "manual_sync");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zc\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(I));
        return I;
    }
}
