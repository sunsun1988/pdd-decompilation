package com.xunmeng.pinduoduo.common_upgrade.e;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.common_upgrade.PatchType;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchReportAction;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchRequestStatus;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.PatchExpInfo;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.PatchUpgradeInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a {
    public static com.android.efix.a q;
    private final com.xunmeng.pinduoduo.common_upgrade.report.a c;
    private final com.xunmeng.pinduoduo.common_upgrade.b.c e;
    private com.xunmeng.pinduoduo.common_upgrade.c m;
    private com.xunmeng.pinduoduo.common_upgrade.d.a.a o;
    public final Context r;
    protected boolean s = true;
    private boolean R = false;
    private boolean S = false;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f13859a = AbTest.instance().isFlowControl("ab_upgrade_read_config_521", true);
    private final boolean b = AbTest.instance().isFlowControl("ab_tinker_patch_command_5500", false);
    private final com.xunmeng.pinduoduo.common_upgrade.f h = com.xunmeng.pinduoduo.common_upgrade.f.a();

    private void T(PatchUpgradeInfo patchUpgradeInfo) {
        if (com.android.efix.d.c(new Object[]{patchUpgradeInfo}, this, q, false, 5886).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073fB\u0005\u0007%s", "0", patchUpgradeInfo);
        if (patchUpgradeInfo.clearFlag) {
            y(PatchRequestStatus.CLEAR_PATCH, 0L);
            if (j() != patchUpgradeInfo.patchVersion) {
                return;
            }
            com.xunmeng.pinduoduo.common_upgrade.c cVar = this.m;
            if (cVar != null) {
                cVar.c();
            }
            H(PatchReportAction.PatchClear, j());
            k(patchUpgradeInfo.patchVersion);
        } else if (patchUpgradeInfo.patchVersion <= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fC", "0");
            y(PatchRequestStatus.DATA_NULL, 0L);
        } else if (this.R) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fD", "0");
        } else {
            int X = X(patchUpgradeInfo.abResult);
            if (X == 2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073fF\u0005\u0007%d", "0", Long.valueOf(patchUpgradeInfo.patchVersion));
            } else if (X == 3) {
                if (this.h.b() > 0) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073gd", "0");
                    y(PatchRequestStatus.CLEAR_PATCH, 0L);
                    com.xunmeng.pinduoduo.common_upgrade.c cVar2 = this.m;
                    if (cVar2 != null) {
                        cVar2.c();
                    }
                    H(PatchReportAction.PatchClear, this.h.b());
                    k(patchUpgradeInfo.patchVersion);
                }
            } else {
                this.R = true;
                y(PatchRequestStatus.SUCCESS, patchUpgradeInfo.patchVersion);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ge", "0");
                A(patchUpgradeInfo);
                if (!this.e.c(new f(this, patchUpgradeInfo))) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073gf", "0");
                    B(patchUpgradeInfo);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void Q() {
        if (com.android.efix.d.c(new Object[0], this, q, false, 5888).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073gh", "0");
        if (!this.f13859a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gj", "0");
            return;
        }
        PatchUpgradeInfo a2 = com.xunmeng.pinduoduo.common_upgrade.config.a.a();
        if (a2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gk", "0");
        } else if (!l.R(String.valueOf(com.xunmeng.pinduoduo.arch.foundation.c.c().e().d()), a2.internalNo)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gS", "0");
        } else if (a2.patchVersion <= j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gT", "0");
        } else {
            if (AbTest.instance().isFlowControl("ab_read_config_reporter_524", true) && !d()) {
                z(a2);
            }
            x(a2);
        }
    }

    private boolean V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 5909);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.S && com.xunmeng.pinduoduo.bridge.a.e();
    }

    private void W(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, q, false, 5910).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Upgrade, "Patch#showToast", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.common_upgrade.e.b

            /* renamed from: a  reason: collision with root package name */
            private final a f13862a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f13862a.P(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13862a = this;
                this.b = str;
            }
        });
    }

    private static int X(PatchExpInfo patchExpInfo) {
        long j;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{patchExpInfo}, null, q, true, 5911);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (patchExpInfo == null || TextUtils.isEmpty(patchExpInfo.abKey)) {
            return 1;
        }
        String tag = AbTest.instance().getTag(patchExpInfo.abKey);
        if (TextUtils.isEmpty(tag)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073hw\u0005\u0007%s", "0", patchExpInfo.abKey);
            j = patchExpInfo.abHitVid;
        } else {
            try {
                j = Long.parseLong(tag);
            } catch (NumberFormatException unused) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073hR\u0005\u0007%s", "0", tag);
                j = patchExpInfo.abHitVid;
            }
        }
        if (j != patchExpInfo.abHitVid) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073hV\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(patchExpInfo.abHitVid));
        }
        if (patchExpInfo.abExpVids == null || !patchExpInfo.abExpVids.contains(Long.valueOf(j))) {
            if (patchExpInfo.abRefVids == null || !patchExpInfo.abRefVids.contains(Long.valueOf(j)) || !patchExpInfo.abClear) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    private void Y() {
        com.xunmeng.pinduoduo.common_upgrade.d.a.a aVar;
        if (com.android.efix.d.c(new Object[0], this, q, false, 5912).f1422a || (aVar = this.o) == null) {
            return;
        }
        aVar.c(f(), new com.xunmeng.pinduoduo.common_upgrade.g(this) { // from class: com.xunmeng.pinduoduo.common_upgrade.e.c
            private final a b;

            @Override // com.xunmeng.pinduoduo.common_upgrade.g
            public com.xunmeng.pinduoduo.common_upgrade.b a() {
                return this.b.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void Z() {
        if (com.android.efix.d.c(new Object[0], this, q, false, 5913).f1422a) {
            return;
        }
        if (!this.f13859a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073io", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ip", "0");
        Configuration.getInstance().registerConfigStatListener(new com.xunmeng.core.config.b(this) { // from class: com.xunmeng.pinduoduo.common_upgrade.e.d
            private final a b;

            @Override // com.xunmeng.core.config.b
            public void a(String str, String str2) {
                this.b.O(str, str2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(final PatchUpgradeInfo patchUpgradeInfo) {
        if (com.android.efix.d.c(new Object[]{patchUpgradeInfo}, this, q, false, 5889).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073gV", "0");
        C(patchUpgradeInfo);
        H(PatchReportAction.DownloadBegin, patchUpgradeInfo.patchVersion);
        try {
            QuickCall.o(patchUpgradeInfo.url).L().y(File.createTempFile("volantis_patch", ".apk"), new QuickCall.c() { // from class: com.xunmeng.pinduoduo.common_upgrade.e.a.1
                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.c
                public void b(IOException iOException) {
                    Logger.e("Patch.CommonPatchHandler", "[downloadPatchDirect] download failed: %s", iOException);
                    a.this.F(patchUpgradeInfo, iOException.getClass().getSimpleName());
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "downloadType", "QuickCallPatch");
                    l.I(hashMap, "errorMsg", iOException.getMessage());
                    a.this.I(PatchReportAction.DownloadFail, patchUpgradeInfo.patchVersion, null, hashMap);
                }

                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.c
                public void d(File file) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073f3", "0");
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "downloadType", "QuickCallPatch");
                    a.this.I(PatchReportAction.DownloadOk, patchUpgradeInfo.patchVersion, null, hashMap);
                    a.this.E(patchUpgradeInfo, file.getAbsolutePath());
                }

                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.c
                public void c(long j, long j2) {
                }
            });
        } catch (IOException e) {
            F(patchUpgradeInfo, e.getClass().getSimpleName());
            HashMap hashMap = new HashMap();
            l.I(hashMap, "downloadType", "QuickCallPatch");
            I(PatchReportAction.DownloadFail, patchUpgradeInfo.patchVersion, null, hashMap);
            Logger.e("Patch.CommonPatchHandler", "[downloadPatchDirect] create tmp file error: %s", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void C(PatchUpgradeInfo patchUpgradeInfo) {
        if (com.android.efix.d.c(new Object[]{patchUpgradeInfo}, this, q, false, 5890).f1422a) {
            return;
        }
        if (V()) {
            W("补丁开始下载");
        }
        D(patchUpgradeInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void E(PatchUpgradeInfo patchUpgradeInfo, String str) {
        String str2;
        if (!com.android.efix.d.c(new Object[]{patchUpgradeInfo, str}, this, q, false, 5892).f1422a && str != null && !TextUtils.isEmpty(str)) {
            if (V()) {
                if (PatchType.TINKER.equals(f()) && Build.VERSION.SDK_INT <= 28) {
                    str2 = "补丁下载成功，设备版本较低，请将应用退回后台等待补丁安装";
                } else {
                    str2 = "补丁下载成功，开始安装";
                }
                W(str2);
            }
            n(patchUpgradeInfo, str);
            com.xunmeng.pinduoduo.common_upgrade.c cVar = this.m;
            if (cVar != null) {
                cVar.b(str, patchUpgradeInfo.patchVersion);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void F(PatchUpgradeInfo patchUpgradeInfo, String str) {
        if (com.android.efix.d.c(new Object[]{patchUpgradeInfo, str}, this, q, false, 5894).f1422a) {
            return;
        }
        if (V()) {
            W("补丁下载失败");
        }
        G(patchUpgradeInfo, str);
    }

    public final void H(PatchReportAction patchReportAction, long j) {
        if (com.android.efix.d.c(new Object[]{patchReportAction, new Long(j)}, this, q, false, 5897).f1422a) {
            return;
        }
        I(patchReportAction, j, null, null);
    }

    public final void I(PatchReportAction patchReportAction, long j, QuickCall.b<Void> bVar, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{patchReportAction, new Long(j), bVar, map}, this, q, false, 5903).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ht\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(patchReportAction.code), Long.valueOf(j));
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, String> map2 = map;
        l.I(map2, "patch_load_start_time", String.valueOf(J()));
        l.I(map2, "patch_load_end_time", String.valueOf(K()));
        l.I(map2, "patch_type", String.valueOf(f().code));
        this.c.a(patchReportAction, j, bVar, map2);
        i(patchReportAction, j);
        com.xunmeng.pinduoduo.common_upgrade.c cVar = this.m;
        if (cVar != null) {
            cVar.e(patchReportAction);
        }
        if (this.o != null) {
            int b = l.b(AnonymousClass2.f13861a, patchReportAction.ordinal());
            if (b != 1) {
                if (b == 2) {
                    this.o.d(PatchReportAction.InstallOk, f(), j);
                    return;
                }
                return;
            }
            this.o.d(PatchReportAction.LoadOk, f(), j);
        }
    }

    public void L(boolean z) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, q, false, 5906).f1422a) {
            return;
        }
        try {
            this.e.d(this.h.g());
        } catch (Exception e) {
            Logger.e("Patch.CommonPatchHandler", "[onInstallFinish] remove download task error", e);
        }
        if (V()) {
            if (z) {
                str = "补丁安装成功，重启应用生效";
            } else {
                str = "补丁安装失败";
            }
            W(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void M(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, q, false, 5907).f1422a) {
            return;
        }
        this.h.h(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 5908);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.h.g();
    }

    public abstract PatchType f();

    public abstract void g(boolean z);

    public abstract long j();

    public abstract void k(long j);

    public abstract void n(PatchUpgradeInfo patchUpgradeInfo, String str);

    public abstract com.xunmeng.pinduoduo.common_upgrade.b p();

    public final void w(boolean z) {
        com.xunmeng.pinduoduo.common_upgrade.d.a.a aVar;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, q, false, 5884).f1422a) {
            return;
        }
        g(z);
        this.e.b(z, this.h.g());
        Y();
        if (this.b && (aVar = this.o) != null) {
            aVar.b(f());
        }
        Z();
    }

    public void x(PatchUpgradeInfo patchUpgradeInfo) {
        if (com.android.efix.d.c(new Object[]{patchUpgradeInfo}, this, q, false, 5885).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073f4\u0005\u0007%s", "0", patchUpgradeInfo);
        if (patchUpgradeInfo == null) {
            return;
        }
        com.xunmeng.pinduoduo.common_upgrade.c cVar = this.m;
        if (cVar != null) {
            cVar.d(patchUpgradeInfo);
        }
        this.S = patchUpgradeInfo.isDebug;
        if (d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073f6", "0");
            if (V()) {
                W("补丁正在执行中，请稍候");
                return;
            }
            return;
        }
        T(patchUpgradeInfo);
    }

    public final void y(PatchRequestStatus patchRequestStatus, long j) {
        if (com.android.efix.d.c(new Object[]{patchRequestStatus, new Long(j)}, this, q, false, 5887).f1422a) {
            return;
        }
        this.c.b(j);
        if (patchRequestStatus == PatchRequestStatus.DATA_NULL || patchRequestStatus == PatchRequestStatus.FAILED) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gg", "0");
            Q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.common_upgrade.e.a$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13861a;

        static {
            int[] iArr = new int[PatchReportAction.values().length];
            f13861a = iArr;
            try {
                iArr[PatchReportAction.LoadOk.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13861a[PatchReportAction.InstallOk.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(String str) {
        Toast.makeText(this.r, str, 0).show();
    }

    public a(Context context) {
        this.r = context;
        this.c = new com.xunmeng.pinduoduo.common_upgrade.report.a(context);
        this.e = new com.xunmeng.pinduoduo.common_upgrade.b.b(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(String str, String str2) {
        try {
            String configuration = Configuration.getInstance().getConfiguration("upgrade.delay_read_config_time", String.valueOf(1800000));
            double random = Math.random();
            double e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(configuration, 1800000) + 1;
            Double.isNaN(e);
            int i = (int) (random * e);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073it\u0005\u0007%s", "0", Integer.valueOf(i));
            ThreadPool.getInstance().scheduleTask(ThreadBiz.Upgrade, "Patch#handleConfigChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.common_upgrade.e.e

                /* renamed from: a  reason: collision with root package name */
                private final a f13863a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13863a.Q();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13863a = this;
                }
            }, i, TimeUnit.MILLISECONDS);
        } catch (Exception e2) {
            Logger.e("Patch.CommonPatchHandler", "[handleConfigChanged] error", e2);
        }
    }

    public void G(PatchUpgradeInfo patchUpgradeInfo, String str) {
    }

    public void i(PatchReportAction patchReportAction, long j) {
    }

    public long J() {
        return 0L;
    }

    public long K() {
        return 0L;
    }

    public boolean d() {
        return false;
    }

    public void l() {
    }

    public void A(PatchUpgradeInfo patchUpgradeInfo) {
    }

    public void D(PatchUpgradeInfo patchUpgradeInfo) {
    }

    public final void t(com.xunmeng.pinduoduo.common_upgrade.c cVar) {
        this.m = cVar;
    }

    public final void u(com.xunmeng.pinduoduo.common_upgrade.d.a.a aVar) {
        this.o = aVar;
    }

    public final void v(boolean z) {
        this.s = z;
    }

    public void z(PatchUpgradeInfo patchUpgradeInfo) {
    }
}
