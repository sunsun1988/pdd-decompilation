package com.xunmeng.pinduoduo.volantis.c;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.common_upgrade.PatchType;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchReportAction;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.PatchUpgradeInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.shareutil.ShareKenitInternals;
import xmg.mobilebase.kenit.loader.shareutil.ShareLoadReport;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends com.xunmeng.pinduoduo.common_upgrade.e.a {
    private static a X;
    private boolean Y;

    /* renamed from: a  reason: collision with root package name */
    public final c f25246a;
    public boolean b;

    public void e(long j) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zI\u0005\u0007%s", "0", Long.valueOf(j));
        ThreadPool.getInstance().ioTask(ThreadBiz.Upgrade, "VolantisKenitPatch#cleanPatch", new Runnable(this) { // from class: com.xunmeng.pinduoduo.volantis.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f25250a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25250a.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25250a = this;
            }
        });
    }

    private void Z(long j) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075A6", "0");
        if (this.b) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075A7", "0");
            return;
        }
        try {
            String o = this.f25246a.o();
            if (!TextUtils.isEmpty(o) && !"null".equals(o)) {
                JSONObject jSONObject = new JSONObject(o);
                if (j != jSONObject.optLong("patchVersion", 0L)) {
                    jSONObject.put("patchVersion", j);
                    jSONObject.put("failedCount", 1);
                    this.f25246a.p(jSONObject.toString());
                    this.f25246a.k(0L);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075A9", "0");
                    return;
                }
                int optInt = jSONObject.optInt("failedCount", 0) + 1;
                jSONObject.put("failedCount", optInt);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Aa\u0005\u0007%s", "0", Integer.valueOf(optInt));
                this.f25246a.p(jSONObject.toString());
                if (optInt < com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("upgrade.tinkerLoadRetryCount", "5"), 5)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ac", "0");
                    this.f25246a.k(0L);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("patchVersion", j);
            jSONObject2.put("failedCount", 1);
            this.f25246a.p(jSONObject2.toString());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075A8", "0");
            this.f25246a.k(0L);
        } catch (Exception e) {
            Logger.e("Upgrade.VolantisKenitPatch", "[handleTinkerLoadFailed] error", e);
        }
    }

    public static a c(Context context) {
        if (X == null) {
            synchronized (a.class) {
                if (X == null) {
                    X = new a(context);
                }
            }
        }
        return X;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void A(PatchUpgradeInfo patchUpgradeInfo) {
        boolean z;
        ShareKenitInternals.setPatchSeqWithSharedPreferences(this.r, patchUpgradeInfo.patchSeq);
        ShareKenitInternals.setDownloadPatchVersion(this.r, (int) patchUpgradeInfo.patchVersion);
        Context context = this.r;
        String str = patchUpgradeInfo.md5;
        if (patchUpgradeInfo.applyProcess == 0) {
            z = true;
        } else {
            z = false;
        }
        ShareKenitInternals.setApplyAllProcessWithSharedPreferences(context, str, z);
        com.xunmeng.pinduoduo.volantis.d.a.b().g(patchUpgradeInfo.trigger);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public boolean d() {
        return xmg.mobilebase.kenit.lib.util.b.c(this.r);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void g(boolean z) {
        this.Y = z;
        if (z) {
            this.f25246a.l();
            this.f25246a.i();
            this.f25246a.s();
            this.f25246a.f();
        }
        com.xunmeng.pinduoduo.volantis.c.a.b.f();
        ThreadPool.getInstance().ioTask(ThreadBiz.Upgrade, "VolantisKenitPatch#init", new Runnable() { // from class: com.xunmeng.pinduoduo.volantis.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                int downloadPatchVersion;
                com.xunmeng.pinduoduo.volantis.c.a.b.g(a.this.r);
                if (ShareKenitInternals.getPatchVersion(a.this.r) == 0 && (downloadPatchVersion = ShareKenitInternals.getDownloadPatchVersion(a.this.r)) > 0) {
                    ShareLoadReport.loadReport(a.this.r, "real_load_ref", downloadPatchVersion, null);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075z6\u0005\u0007%d", "0", Integer.valueOf(downloadPatchVersion));
                }
            }
        });
        ShareKenitInternals.setPageReady(true);
        try {
            String configuration = Configuration.getInstance().getConfiguration("upgrade.patchLoadSampleRate", null);
            if (configuration != null) {
                ShareKenitInternals.setPatchLoadSampleRate(this.r, Integer.parseInt(configuration));
            }
        } catch (Exception e) {
            Logger.e("Upgrade.VolantisKenitPatch", "[init] parse patch load sample rate error!", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void i(PatchReportAction patchReportAction, long j) {
        boolean z;
        long e = this.f25246a.e();
        if (PatchReportAction.InstallBegin == patchReportAction && e > 0 && e == j) {
            z = true;
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.volantis.c.a.a.a(this.r, patchReportAction, j, this.s, z);
    }

    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public long j() {
        return this.f25246a.j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void k(long j) {
        this.f25246a.k(0L);
        this.f25246a.f();
        com.xunmeng.pinduoduo.volantis.kenithelper.a.i(this.r);
    }

    public void m(long j) {
        try {
            String q = this.f25246a.q();
            if (!TextUtils.isEmpty(q) && !"null".equals(q)) {
                JSONObject jSONObject = new JSONObject(q);
                if (j != jSONObject.optLong("patchVersion", 0L)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075AL", "0");
                    jSONObject.put("patchVersion", j);
                    jSONObject.put("failedCount", 1);
                    this.f25246a.r(jSONObject.toString());
                    return;
                }
                int optInt = jSONObject.optInt("failedCount", 0) + 1;
                jSONObject.put("failedCount", optInt);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075AM\u0005\u0007%s", "0", Integer.valueOf(optInt));
                this.f25246a.r(jSONObject.toString());
                if (optInt > com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("upgrade.tinkerRetryCount", "5"), 5)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075AN", "0");
                    this.f25246a.k(j);
                    return;
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075AK", "0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("patchVersion", j);
            jSONObject2.put("failedCount", 1);
            this.f25246a.r(jSONObject2.toString());
        } catch (Exception e) {
            Logger.e("Upgrade.VolantisKenitPatch", "[handleInstallTinkerFailed] error", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void n(PatchUpgradeInfo patchUpgradeInfo, String str) {
        if (this.f25246a.b() != patchUpgradeInfo.patchVersion) {
            this.f25246a.c(patchUpgradeInfo.patchVersion);
        }
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.c();
        H(PatchReportAction.InstallBegin, patchUpgradeInfo.patchVersion);
        this.f25246a.d(patchUpgradeInfo.patchVersion);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        this.f25246a.l();
        this.f25246a.f();
        com.xunmeng.pinduoduo.volantis.kenithelper.a.i(this.r);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public com.xunmeng.pinduoduo.common_upgrade.b p() {
        if (this.b) {
            return new com.xunmeng.pinduoduo.common_upgrade.b(this.f25246a.j(), PatchReportAction.InstallOk);
        }
        if (com.xunmeng.pinduoduo.volantis.kenithelper.a.d()) {
            return new com.xunmeng.pinduoduo.common_upgrade.b(this.f25246a.j(), PatchReportAction.LoadOk);
        }
        return null;
    }

    private a(Context context) {
        super(context);
        this.b = false;
        this.f25246a = new c();
    }

    public void h(final boolean z, final QuickCall.b<Void> bVar, final Map<String, String> map) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Upgrade, "VolantisKenitPatch#patchComplete", new Runnable() { // from class: com.xunmeng.pinduoduo.volantis.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                PatchReportAction patchReportAction;
                long b = a.this.f25246a.b();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075z4\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Long.valueOf(b));
                if (z) {
                    a.this.f25246a.k(b);
                    ShareKenitInternals.setPatchVersion(a.this.r, b);
                    a.this.b = true;
                } else {
                    a.this.m(b);
                }
                a aVar = a.this;
                if (z) {
                    patchReportAction = PatchReportAction.InstallOk;
                } else {
                    patchReportAction = PatchReportAction.InstallFail;
                }
                aVar.I(patchReportAction, b, bVar, map);
                a.this.f25246a.d(0L);
                a.this.L(z);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void l() {
        PatchReportAction patchReportAction;
        boolean d = com.xunmeng.pinduoduo.volantis.kenithelper.a.d();
        int e = com.xunmeng.pinduoduo.volantis.kenithelper.a.e();
        if (e != -11 && e != -2 && e != -3 && e != -4) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075z9\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(this.f25246a.j()), Boolean.valueOf(d), Integer.valueOf(e), Boolean.valueOf(this.Y));
            if (!d && this.f25246a.j() > 0 && !this.Y) {
                Z(this.f25246a.j());
            }
            String m = com.xunmeng.pinduoduo.volantis.kenithelper.a.m();
            if (!this.Y) {
                com.xunmeng.pinduoduo.volantis.c.a.b.b(this.f25246a, d, com.xunmeng.pinduoduo.common_upgrade.upgrade.a.a(this.r).b(), e);
            }
            if (TextUtils.isEmpty(m)) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075zb", "0");
            } else if (TextUtils.equals(m, this.f25246a.g())) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075zG", "0");
            } else {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "loadCode", String.valueOf(e));
                if (d) {
                    patchReportAction = PatchReportAction.LoadOk;
                } else {
                    patchReportAction = PatchReportAction.LoadFail;
                }
                I(patchReportAction, this.f25246a.b(), null, hashMap);
                this.f25246a.h(m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void G(PatchUpgradeInfo patchUpgradeInfo, String str) {
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.f(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public long J() {
        return com.xunmeng.pinduoduo.volantis.kenithelper.a.f25254a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public long K() {
        return com.xunmeng.pinduoduo.volantis.kenithelper.a.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public PatchType f() {
        return PatchType.TINKER;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void D(PatchUpgradeInfo patchUpgradeInfo) {
        com.xunmeng.pinduoduo.volantis.kenithelper.b.b.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.common_upgrade.e.a
    public void z(PatchUpgradeInfo patchUpgradeInfo) {
        com.xunmeng.pinduoduo.volantis.c.a.b.d(patchUpgradeInfo);
    }
}
