package com.xunmeng.pinduoduo.arch.vita.g;

import android.app.PddActivityThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.arch.vita.g.a;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.n.t;
import com.xunmeng.pinduoduo.arch.vita.utils.NewDirCompUtils;
import com.xunmeng.pinduoduo.arch.vita.utils.q;
import com.xunmeng.pinduoduo.arch.vita.utils.v;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements a {
    private final File d;
    private final String e;
    private final String f;
    private final com.xunmeng.pinduoduo.arch.vita.fs.c.e g;
    private final File h;
    private final com.xunmeng.pinduoduo.vita.patch.inner.b i;
    private final com.xunmeng.pinduoduo.arch.vita.fs.a j;

    private boolean k(LocalComponentInfo localComponentInfo) {
        if (localComponentInfo == null) {
            return false;
        }
        String n = n();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yb\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.e, localComponentInfo.version, n);
        return v.d(localComponentInfo.version, n);
    }

    private boolean o(String str) {
        try {
            String[] list = PddActivityThread.currentApplication().getApplicationContext().getAssets().list("component");
            if (list == null) {
                return false;
            }
            for (String str2 : list) {
                if (l.R(str2, str)) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072yK", "0", e.getMessage());
            return false;
        }
    }

    public synchronized boolean a(String str, RemoteComponentInfo remoteComponentInfo, a.InterfaceC0471a interfaceC0471a) {
        String str2;
        h n;
        boolean e = this.g.e("patchComponent", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        this.j.g("patchComponent");
        if (!e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072uw", "0");
            this.j.h("patchComponent");
            return false;
        }
        File file = new File(str);
        if (l.G(file) && file.length() > 0) {
            String str3 = remoteComponentInfo.dirName;
            if (TextUtils.isEmpty(str3)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072uC", "0");
                this.g.g("patchComponent");
                this.j.h("patchComponent");
                interfaceC0471a.d(new Exception("remote dirName is empty"));
                return false;
            }
            LocalComponentInfo localComponentInfo = RemoteComponentInfo.toLocalComponentInfo(remoteComponentInfo);
            if (!k(localComponentInfo)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072v5", "0");
                this.g.g("patchComponent");
                this.j.h("patchComponent");
                return true;
            }
            LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(this.e);
            if (b != null) {
                str2 = l(b.dirName);
            } else {
                str2 = com.xunmeng.pinduoduo.arch.vita.b.a.y().getAbsolutePath() + File.separator + str3;
            }
            String str4 = str2;
            String str5 = this.d + File.separator + this.e;
            p(str5);
            interfaceC0471a.a(this.i);
            String str6 = remoteComponentInfo.diffType;
            if (TextUtils.isEmpty(str6)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072vc", "0");
                this.g.g("patchComponent");
                this.j.h("patchComponent");
                interfaceC0471a.d(new Exception("invalid diff type"));
                return false;
            }
            if ("br".equals(str6)) {
                this.i.d(str4, str, str5, remoteComponentInfo.securityLevel, remoteComponentInfo.securityKey);
            } else if ("7z".equals(str6)) {
                this.i.b(str4, str, str5, remoteComponentInfo.securityLevel, remoteComponentInfo.securityKey);
            } else {
                this.i.c(str4, str, str5, remoteComponentInfo.securityLevel, remoteComponentInfo.securityKey);
            }
            interfaceC0471a.b();
            this.j.h("patchComponent");
            if (!this.j.n(localComponentInfo, str5).f8501a) {
                this.g.g("patchComponent");
                interfaceC0471a.d(new Exception("patch upgrade fail, " + n.b));
                return false;
            }
            this.g.g("patchComponent");
            interfaceC0471a.c();
            q(str5);
            return true;
        }
        this.g.g("patchComponent");
        this.j.h("patchComponent");
        interfaceC0471a.d(new Exception("diff file not exist"));
        return false;
    }

    public synchronized boolean c(LocalComponentInfo localComponentInfo, com.xunmeng.pinduoduo.arch.vita.c.d dVar) {
        h h;
        if (!this.g.e("decompressAssetsComp", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072wV", "0");
            return false;
        }
        t k = com.xunmeng.pinduoduo.arch.vita.b.a.d().k();
        String c = com.xunmeng.pinduoduo.arch.vita.b.a.o().c(this.e);
        if (c != null && k.a(this.e, c)) {
            if (!com.xunmeng.pinduoduo.arch.vita.b.a.o().b(this.e)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072x1\u0005\u0007%s", "0", this.e);
                this.g.g("decompressAssetsComp");
                return true;
            }
            String str = this.d.getAbsolutePath() + File.separator + this.e;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072xv\u0005\u0007%s", "0", str);
            p(str);
            e eVar = e.f8500a;
            dVar.a();
            String str2 = com.pushsdk.a.d;
            try {
                if (o(this.e + ".br")) {
                    eVar = e.e;
                    str2 = ".br";
                } else {
                    if (o(this.e + ".7z")) {
                        eVar = e.c;
                        str2 = ".7z";
                    } else {
                        if (o(this.e + ".zip")) {
                            eVar = e.d;
                            str2 = ".zip";
                        } else if (o(this.e)) {
                            eVar = e.b;
                            str2 = com.pushsdk.a.d;
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072xw\u0005\u0007%s", "0", this.e);
                        }
                    }
                }
                long uptimeMillis = SystemClock.uptimeMillis();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072xx\u0005\u0007%s", "0", this.e);
                eVar.f("component" + File.separator + this.e + str2, str);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072xy\u0005\u0007%s\u0005\u0007%s", "0", this.e, Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
                if (NewDirCompUtils.a(this.e)) {
                    localComponentInfo.dirName = this.e + File.separator + localComponentInfo.version;
                    localComponentInfo.useNewDir = true;
                    String str3 = com.xunmeng.pinduoduo.arch.vita.b.a.z().getAbsolutePath() + File.separator + localComponentInfo.dirName;
                    p(str3);
                    if (!com.xunmeng.pinduoduo.arch.vita.utils.i.a(str, str3)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072wt\u0005\u0007%s\u0005\u0007%s", "0", str, str);
                        this.g.g("decompressAssetsComp");
                        dVar.c("decompress asset comp fail, move file from patch dir to real dir fail");
                        return false;
                    }
                    com.xunmeng.pinduoduo.arch.vita.b.a.d().z().b(this.e, localComponentInfo);
                    if (!com.xunmeng.pinduoduo.arch.vita.b.a.d().z().h(localComponentInfo, true).f8501a) {
                        this.g.g("decompressAssetsComp");
                        dVar.c("decompress asset comp fail, upgradeFromUpgradingPool fail, " + h.b);
                        return false;
                    }
                    dVar.b();
                    this.g.g("decompressAssetsComp");
                } else {
                    h n = this.j.n(localComponentInfo, str);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072y6\u0005\u0007%s\u0005\u0007%s", "0", this.e, n);
                    if (!n.f8501a) {
                        this.g.g("decompressAssetsComp");
                        dVar.c("decompress upgrade fail, " + n.b);
                        return false;
                    }
                    this.g.g("decompressAssetsComp");
                    dVar.b();
                    q(str);
                }
                return true;
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072xE\u0005\u0007%s", "0", l.s(e));
                this.g.g("decompressAssetsComp");
                dVar.c(l.s(e));
                return false;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072wW\u0005\u0007%s\u0005\u0007%s", "0", this.e, c);
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().a(this.e, 34, "backup comp version invalid", q.a("compVer", c).c());
        this.g.g("decompressAssetsComp");
        return false;
    }

    private void p(String str) {
        File file = new File(str);
        if (!l.G(file)) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.e().f("patchDirNotEmpty", this.e);
        File a2 = com.xunmeng.pinduoduo.arch.vita.b.a.g().a();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yL\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(StorageApi.b(file, new File(a2, file.getName() + "_" + System.currentTimeMillis()), "com.xunmeng.pinduoduo.arch.vita.e.b_0")));
        com.xunmeng.pinduoduo.arch.vita.b.a.g().b();
    }

    private void q(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072z7", "0");
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (!l.G(file)) {
            return;
        }
        File a2 = com.xunmeng.pinduoduo.arch.vita.b.a.g().a();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ze\u0005\u0007%s", "0", Boolean.valueOf(StorageApi.b(file, new File(a2, file.getName() + "_" + System.currentTimeMillis()), "com.xunmeng.pinduoduo.arch.vita.e.b_0")));
        com.xunmeng.pinduoduo.arch.vita.b.a.g().b();
    }

    public boolean b(String str, boolean z, RemoteComponentInfo remoteComponentInfo, a.InterfaceC0471a interfaceC0471a) {
        String l;
        String str2;
        int i;
        h h;
        if (!this.g.e("upgradeToUpgradingPool", VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072vJ", "0");
            return false;
        }
        File file = new File(str);
        if (!l.G(file) || file.length() <= 0) {
            this.g.g("upgradeToUpgradingPool");
            interfaceC0471a.d(new Exception("diff file not exist"));
            return false;
        }
        LocalComponentInfo localComponentInfo = RemoteComponentInfo.toLocalComponentInfo(remoteComponentInfo);
        if (!k(localComponentInfo)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072v5", "0");
            this.g.g("upgradeToUpgradingPool");
            return true;
        }
        localComponentInfo.dirName = this.e + File.separator + localComponentInfo.version;
        localComponentInfo.useNewDir = true;
        String str3 = com.xunmeng.pinduoduo.arch.vita.b.a.z().getAbsolutePath() + File.separator + localComponentInfo.dirName;
        LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(this.e);
        if (b == null) {
            p(str3);
            l = com.xunmeng.pinduoduo.arch.vita.b.a.z().getAbsolutePath() + File.separator + localComponentInfo.dirName;
        } else {
            if (b.useNewDir) {
                l = m(b.dirName);
            } else {
                l = l(b.dirName);
            }
            p(str3);
            if (z) {
                List<String> d = new com.xunmeng.pinduoduo.arch.vita.fs.d.l(b).d();
                d.add(this.e + ".manifest");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072wo\u0005\u0007%s", "0", Integer.valueOf(l.u(d)));
                boolean b2 = com.xunmeng.pinduoduo.arch.vita.utils.i.b(d, l, str3);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072wp\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(b2), this.e);
                if (!b2) {
                    this.g.g("upgradeToUpgradingPool");
                    interfaceC0471a.d(new Exception("copy old file fail before patch"));
                    return false;
                }
            }
        }
        String str4 = this.d + File.separator + this.e;
        p(str4);
        interfaceC0471a.a(this.i);
        String str5 = remoteComponentInfo.diffType;
        if (TextUtils.isEmpty(str5)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072vc", "0");
            this.g.g("upgradeToUpgradingPool");
            interfaceC0471a.d(new Exception("invalid diff type"));
            return false;
        }
        try {
            if ("br".equals(str5)) {
                str2 = str4;
                i = 2;
                this.i.d(l, str, str4, remoteComponentInfo.securityLevel, remoteComponentInfo.securityKey);
            } else {
                str2 = str4;
                i = 2;
                if ("7z".equals(str5)) {
                    this.i.b(l, str, str2, remoteComponentInfo.securityLevel, remoteComponentInfo.securityKey);
                } else {
                    this.i.c(l, str, str2, remoteComponentInfo.securityLevel, remoteComponentInfo.securityKey);
                }
            }
            interfaceC0471a.b();
            String str6 = str2;
            if (!com.xunmeng.pinduoduo.arch.vita.utils.i.a(str6, str3)) {
                Object[] objArr = new Object[i];
                objArr[0] = str6;
                objArr[1] = str3;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072wt\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                this.g.g("upgradeToUpgradingPool");
                interfaceC0471a.d(new Exception("move file from patch dir to real dir fail"));
                return false;
            }
            com.xunmeng.pinduoduo.arch.vita.b.a.d().z().b(this.e, localComponentInfo);
            if (!com.xunmeng.pinduoduo.arch.vita.b.a.d().z().h(localComponentInfo, true).f8501a) {
                this.g.g("upgradeToUpgradingPool");
                interfaceC0471a.d(new Exception("patch upgrade from upgrading pool fail, " + h.b));
                return false;
            }
            interfaceC0471a.c();
            this.g.g("upgradeToUpgradingPool");
            return true;
        } catch (Throwable th) {
            Logger.e("Vita.ComponentPatch", "upgrade to upgrading pool exception", th);
            this.g.g("upgradeToUpgradingPool");
            interfaceC0471a.d(new RuntimeException(th));
            return false;
        }
    }

    public b(String str, File file) {
        this.e = str;
        String a2 = com.xunmeng.pinduoduo.vita.patch.b.b.a(str);
        this.f = a2;
        this.d = file;
        File A = com.xunmeng.pinduoduo.arch.vita.b.a.A();
        this.g = com.xunmeng.pinduoduo.arch.vita.fs.c.e.a(new File(A, a2 + "-patch.vlock"));
        this.h = com.xunmeng.pinduoduo.arch.vita.b.a.g().a();
        this.i = new com.xunmeng.pinduoduo.vita.patch.inner.b(com.xunmeng.pinduoduo.arch.vita.b.a.s());
        this.j = com.xunmeng.pinduoduo.arch.vita.b.a.d().p().a(str);
    }

    private String l(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072yG", "0");
            return null;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.y().getAbsolutePath() + File.separator + str;
    }

    private String m(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072yG", "0");
            return null;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.z().getAbsolutePath() + File.separator + str;
    }

    private String n() {
        LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(this.e);
        if (b == null) {
            return "0.0.0";
        }
        return b.version;
    }
}
