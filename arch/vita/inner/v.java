package com.xunmeng.pinduoduo.arch.vita.inner;

import android.content.SharedPreferences;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.IrisConnectType;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.constants.VitaConstants;
import com.xunmeng.pinduoduo.arch.vita.g.a;
import com.xunmeng.pinduoduo.arch.vita.inner.VitaDownload;
import com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.NewDirCompUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class v {
    private static volatile v q;
    private static final h r = new h();

    /* renamed from: a  reason: collision with root package name */
    public final al f8545a;
    private final com.xunmeng.pinduoduo.arch.vita.p.a s;
    private final boolean w;
    private final Gson t = new Gson();
    private final com.xunmeng.basiccomponent.irisinterface.downloader.f u = com.xunmeng.basiccomponent.irisinterface.downloader.f.a();
    private final Set<String> v = new HashSet();
    public final Set<String> b = new HashSet();
    private final List<com.xunmeng.pinduoduo.arch.vita.f.c> x = new ArrayList();
    private final List<com.xunmeng.pinduoduo.arch.vita.f.e> y = new ArrayList();
    private final DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d> z = new DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.v.1
        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        /* renamed from: b */
        public void onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
            v.this.e(dVar);
        }

        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        public void onProgress(long j, long j2) {
        }
    };

    private void H(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar, CompDownloadInfo compDownloadInfo) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072B8\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
        f(dVar, compDownloadInfo);
        if (!D(dVar)) {
            if (TextUtils.isEmpty(Y(compDownloadInfo).first)) {
                ac(compDownloadInfo.remoteInfo, 1);
            }
            com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.DOWNLOAD_FAILURE, compDownloadInfo);
        }
    }

    private synchronized boolean P(String str, String str2) {
        HashSet hashSet;
        SharedPreferences.Editor edit;
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.s;
        hashSet = new HashSet(aVar.getStringSet("vita_downloading_components_" + str, new HashSet()));
        hashSet.remove(str2);
        edit = this.s.edit();
        return edit.putStringSet("vita_downloading_components_" + str, hashSet).commit();
    }

    private int U(int i) {
        int i2 = 4;
        if (i != 4) {
            i2 = 8;
            if (i != 8) {
                return 2;
            }
        }
        return i2;
    }

    public void e(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zi\u0005\u0007%s", "0", dVar);
        if (dVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072zD", "0");
            return;
        }
        CompDownloadInfo compDownloadInfo = (CompDownloadInfo) com.xunmeng.pinduoduo.arch.vita.utils.u.a(this.t, dVar.e, CompDownloadInfo.class);
        if (compDownloadInfo == null) {
            com.xunmeng.basiccomponent.irisinterface.downloader.f.a().e(dVar.f2417a);
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072zU\u0005\u0007%s", "0", dVar.b);
            return;
        }
        if (compDownloadInfo.remoteInfo.isV3Comp) {
            Map<String, String> w = dVar.w();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072zV\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
            if (w != null) {
                compDownloadInfo.downloadingMeta = new Pair<>(compDownloadInfo.downloadingMeta.first, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(w, "x-pos-meta-digest"));
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Af\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
            }
            if (TextUtils.isEmpty(compDownloadInfo.downloadingMeta.second) && dVar.f == 8) {
                com.xunmeng.pinduoduo.arch.vita.b.a.E().d(compDownloadInfo.remoteInfo.uniqueName, 42);
            }
        }
        compDownloadInfo.downloadSize = ((float) dVar.h) / 1024.0f;
        compDownloadInfo.downloadTime = Math.max(0L, dVar.p);
        compDownloadInfo.downloadUrl = dVar.b;
        compDownloadInfo.downloadNetTime = Math.max(0L, dVar.r);
        compDownloadInfo.downloadIsJumpSuspend = dVar.u;
        compDownloadInfo.downloadIsBgSuspend = dVar.t;
        if (dVar.f != 8) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ay\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, Integer.valueOf(dVar.n), Integer.valueOf(dVar.o), dVar.l);
            if (dVar.f == 16) {
                if (B(dVar, compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.version)) {
                    l(11, "downloadErrorReason: " + dVar.o + "-" + dVar.n, compDownloadInfo, dVar);
                    this.v.add(C(dVar.o, dVar.n, compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.version));
                }
                H(dVar, compDownloadInfo);
                return;
            }
            IFetcherListener.ResultType resultType = IFetcherListener.ResultType.DOWNLOAD_CALLBACK_ERROR;
            R(compDownloadInfo, false, new IFetcherListener.b(resultType, "download error. " + dVar.f));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072AL\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(dVar.f), compDownloadInfo.remoteInfo.uniqueName);
            return;
        }
        ab(compDownloadInfo.remoteInfo);
        A(compDownloadInfo);
        F(dVar, compDownloadInfo);
    }

    public void l(int i, String str, CompDownloadInfo compDownloadInfo, com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
        N(i, str, compDownloadInfo, dVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(CompDownloadInfo compDownloadInfo, long j, com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
        boolean z;
        Logger.logI("Vita.VitaDownloaderV2", "execute:run2 compId:%s, downloadImmediately:%b, downloadPriority:%d, startTime: %d, currentTime:%d, costTime:%d, backgroundDownload: %b", "0", compDownloadInfo.remoteInfo.uniqueName, Boolean.valueOf(compDownloadInfo.downloadImmediately), Integer.valueOf(compDownloadInfo.downloadPriority), Long.valueOf(j), Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis() - j), Boolean.valueOf(compDownloadInfo.remoteInfo.backgroundDownload));
        if (!E(dVar.c)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jo\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
            R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.PATCH_FAIL, "PatchFile is not found"));
            return;
        }
        String c = this.f8545a.c(compDownloadInfo.remoteInfo.uniqueName);
        String str = compDownloadInfo.remoteInfo.version;
        if (com.xunmeng.pinduoduo.vita.patch.b.c.c(c, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072JB\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, c, str);
            com.xunmeng.basiccomponent.irisinterface.downloader.f.a().e(dVar.f2417a);
            R(compDownloadInfo, true, new IFetcherListener.b(IFetcherListener.ResultType.SUCCESS, "Component has been updated"));
            return;
        }
        String str2 = compDownloadInfo.localVersion;
        if (L(compDownloadInfo, dVar) && !com.xunmeng.pinduoduo.vita.patch.b.c.c(c, str2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072JW\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, c, str2);
            l(20, "local version has changed", compDownloadInfo, dVar);
            f(dVar, compDownloadInfo);
            return;
        }
        r.b(compDownloadInfo.remoteInfo.uniqueName);
        try {
            System.currentTimeMillis();
            IOException e = null;
            try {
                z = G(dVar.c, compDownloadInfo.downloadingMeta.second);
            } catch (IOException e2) {
                e = e2;
                z = false;
            }
            if (z) {
                com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.DOWNLOAD_SUCCESS, compDownloadInfo);
                String str3 = compDownloadInfo.remoteInfo.dirName;
                if (I(dVar, compDownloadInfo)) {
                    K(compDownloadInfo, str3);
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072K9\u0005\u0007%s\u0005\u0007%d", "0", compDownloadInfo.remoteInfo.uniqueName, Long.valueOf(Thread.currentThread().getId()));
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kq\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.downloadingMeta.second);
                String str4 = compDownloadInfo.downloadingMeta.second;
                if (e != null) {
                    str4 = e.getMessage();
                }
                l(6, str4, compDownloadInfo, dVar);
                H(dVar, compDownloadInfo);
            }
        } finally {
            r.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.inner.v$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8548a;

        static {
            int[] iArr = new int[VitaDownload.PatchType.values().length];
            f8548a = iArr;
            try {
                iArr[VitaDownload.PatchType.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8548a[VitaDownload.PatchType.BR_DIFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8548a[VitaDownload.PatchType.Z7_DIFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8548a[VitaDownload.PatchType.BR_FULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8548a[VitaDownload.PatchType.Z7_FULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8548a[VitaDownload.PatchType.ZIP_DIFF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private String C(int i, int i2, String str, String str2) {
        return str + str2 + i + "-" + i2;
    }

    private boolean D(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
        int i = dVar.n;
        int i2 = dVar.o;
        if ((400 <= i && i < 488) || ((500 <= i && i < 600) || (-100 <= i2 && i2 < 0))) {
            return true;
        }
        return false;
    }

    private boolean I(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar, CompDownloadInfo compDownloadInfo) {
        LocalComponentInfo d;
        if (compDownloadInfo == null) {
            R(new CompDownloadInfo(null, com.pushsdk.a.d), false, new IFetcherListener.b(IFetcherListener.ResultType.EXCEPTION_PROTECTION, "compDownloadInfo is null"));
            return false;
        } else if (compDownloadInfo.remoteInfo == null) {
            R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.EXCEPTION_PROTECTION, "compDownloadInfo remote is null"));
            return false;
        } else {
            ad(compDownloadInfo.remoteInfo);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072C8\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
            if (!E(dVar.c)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Cn\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                l(14, "patchFile not found", compDownloadInfo, dVar);
                R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.PATCH_FAIL, "PatchFile not found"));
                return false;
            }
            if (L(compDownloadInfo, dVar)) {
                if (NewDirCompUtils.a(compDownloadInfo.remoteInfo.uniqueName)) {
                    RemoteComponentInfo remoteComponentInfo = compDownloadInfo.remoteInfo;
                    remoteComponentInfo.dirName = compDownloadInfo.remoteInfo.uniqueName + File.separator + compDownloadInfo.remoteInfo.version;
                    LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(compDownloadInfo.remoteInfo.uniqueName);
                    if (b == null) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072CB\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                        f(dVar, compDownloadInfo);
                        return false;
                    } else if (!com.xunmeng.pinduoduo.aop_defensor.l.G(this.f8545a.r(b.dirName, compDownloadInfo.remoteInfo.uniqueName))) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072CC\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                        l(21, "manifest not found", compDownloadInfo, dVar);
                        this.f8545a.h(compDownloadInfo.remoteInfo.uniqueName);
                        f(dVar, compDownloadInfo);
                        return false;
                    }
                } else {
                    String t = this.f8545a.t(compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.dirName);
                    String j = this.f8545a.j(compDownloadInfo.remoteInfo.uniqueName);
                    if (TextUtils.isEmpty(t)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072CU\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.dirName, compDownloadInfo.remoteInfo.uniqueName);
                        R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.EXCEPTION_PROTECTION, "sourcePath shouldn't be null"));
                        return false;
                    } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R(t, j)) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072CV\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, t, j);
                        com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.DIR_MODIFY, compDownloadInfo);
                        f(dVar, compDownloadInfo);
                        return false;
                    } else if (!com.xunmeng.pinduoduo.aop_defensor.l.G(this.f8545a.r(compDownloadInfo.remoteInfo.dirName, compDownloadInfo.remoteInfo.uniqueName))) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dc\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                        l(21, "manifest not found", compDownloadInfo, dVar);
                        this.f8545a.h(compDownloadInfo.remoteInfo.uniqueName);
                        f(dVar, compDownloadInfo);
                        return false;
                    }
                }
                if (com.xunmeng.pinduoduo.arch.vita.b.a.j().c(compDownloadInfo.remoteInfo.uniqueName) && (d = this.f8545a.d(compDownloadInfo.remoteInfo.uniqueName)) != null && !d.isFileSeparatePatching) {
                    long currentTimeMillis = System.currentTimeMillis();
                    android.util.Pair<Boolean, String> x = this.f8545a.x(compDownloadInfo.remoteInfo.uniqueName, d);
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) x.first)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072Dd\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                        com.xunmeng.pinduoduo.arch.vita.utils.e.h(VitaConstants.ReportPatchCode.FILE_SEPA_PREPARE_FAILURE, compDownloadInfo.remoteInfo.uniqueName, com.pushsdk.a.d, (String) x.second, currentTimeMillis2);
                        this.f8545a.h(compDownloadInfo.remoteInfo.uniqueName);
                        f(dVar, compDownloadInfo);
                        return false;
                    }
                    com.xunmeng.pinduoduo.arch.vita.utils.e.h(VitaConstants.ReportPatchCode.FILE_SEPA_PREPARE_SUCCESS, compDownloadInfo.remoteInfo.uniqueName, com.pushsdk.a.d, (String) x.second, currentTimeMillis2);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ds\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                }
                LocalComponentInfo d2 = this.f8545a.d(compDownloadInfo.remoteInfo.uniqueName);
                if (d2 != null && !TextUtils.isEmpty(d2.getAbsFilesDir())) {
                    boolean isTrue = AbTest.isTrue("vita_fix_so_diff_multi_process_move_back_6980", false);
                    String str = compDownloadInfo.localVersion;
                    String str2 = compDownloadInfo.remoteInfo.version;
                    String compVersion = d2.getCompVersion();
                    if (isTrue && !TextUtils.equals(compVersion, str)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dt\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, compVersion, str, str2);
                        if (TextUtils.equals(compVersion, str2)) {
                            com.xunmeng.basiccomponent.irisinterface.downloader.f.a().e(dVar.f2417a);
                            R(compDownloadInfo, true, new IFetcherListener.b(IFetcherListener.ResultType.SUCCESS, "Component has been updated"));
                            return true;
                        }
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "target_version", str);
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "remote_version", str2);
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "local_version", compVersion);
                        com.xunmeng.pinduoduo.arch.vita.b.a.e().d("beforeMoveCompBackVersionCheckFail", compDownloadInfo.remoteInfo.uniqueName, hashMap);
                        com.xunmeng.pinduoduo.arch.vita.b.a.d().g().e(compDownloadInfo.remoteInfo.uniqueName, str);
                        f(dVar, compDownloadInfo);
                        return false;
                    }
                    long currentTimeMillis3 = System.currentTimeMillis();
                    android.util.Pair<Boolean, String> f = com.xunmeng.pinduoduo.arch.vita.b.a.d().p().a(compDownloadInfo.remoteInfo.uniqueName).f(compDownloadInfo.remoteInfo.uniqueName, d2);
                    long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis3;
                    if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) f.first)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072DK\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, f.second);
                        com.xunmeng.pinduoduo.arch.vita.utils.e.i(VitaConstants.ReportMoveDiffCode.MOVE_COMP_BACK_FAILURE, compDownloadInfo.remoteInfo.uniqueName, com.pushsdk.a.d, (String) f.second, currentTimeMillis4);
                        if (isTrue) {
                            com.xunmeng.pinduoduo.arch.vita.b.a.d().g().e(compDownloadInfo.remoteInfo.uniqueName, str);
                        } else {
                            this.f8545a.h(compDownloadInfo.remoteInfo.uniqueName);
                        }
                        f(dVar, compDownloadInfo);
                        return false;
                    }
                    com.xunmeng.pinduoduo.arch.vita.utils.e.i(VitaConstants.ReportMoveDiffCode.MOVE_COMP_BACK_SUCCESS, compDownloadInfo.remoteInfo.uniqueName, com.pushsdk.a.d, (String) f.second, currentTimeMillis4);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072E0\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                }
            }
            if (com.xunmeng.pinduoduo.arch.vita.b.a.m().j().contains(compDownloadInfo.remoteInfo.uniqueName)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Em\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
                R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.BLACK_LIST, "is hit balck list"));
                return false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072EA\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, V(compDownloadInfo, compDownloadInfo.downloadingMeta.first), Integer.valueOf(compDownloadInfo.remoteInfo.securityLevel));
            if (com.xunmeng.pinduoduo.arch.vita.b.a.m() instanceof VitaManagerImpl) {
                ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).X(compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.localVersion, compDownloadInfo.remoteInfo.version);
            }
            return J(dVar, compDownloadInfo);
        }
    }

    private boolean J(final com.xunmeng.basiccomponent.irisinterface.downloader.d dVar, final CompDownloadInfo compDownloadInfo) {
        boolean a2;
        if (compDownloadInfo.remoteInfo.uniqueName == null) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().e("comp id is null");
            return false;
        }
        compDownloadInfo.isSupportZipDiff = com.xunmeng.pinduoduo.arch.vita.utils.a.k();
        com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.START_PATCH, compDownloadInfo);
        if (com.xunmeng.pinduoduo.vita.patch.inner.a.c(compDownloadInfo.remoteInfo.securityLevel)) {
            com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.START_DECRYPT, compDownloadInfo);
        }
        a.InterfaceC0471a interfaceC0471a = new a.InterfaceC0471a() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.v.2
            long e;
            long f;

            @Override // com.xunmeng.pinduoduo.arch.vita.g.a.InterfaceC0471a
            public void a(com.xunmeng.pinduoduo.vita.patch.inner.b bVar) {
                bVar.a(new com.xunmeng.pinduoduo.vita.patch.a.a() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.v.2.1
                    @Override // com.xunmeng.pinduoduo.vita.patch.a.a
                    public void b(long j) {
                        compDownloadInfo.decryptTime = j;
                    }

                    @Override // com.xunmeng.pinduoduo.vita.patch.a.a
                    public void c(long j) {
                        compDownloadInfo.decompressTime = j;
                    }
                });
                this.e = System.currentTimeMillis();
                com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.PATCH_TO_EXTRA_DIR_START, compDownloadInfo);
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.g.a.InterfaceC0471a
            public void d(Exception exc) {
                CompDownloadInfo compDownloadInfo2 = compDownloadInfo;
                if (compDownloadInfo2 != null && compDownloadInfo2.remoteInfo != null && v.this.h(exc, compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.version)) {
                    v.this.g(exc, compDownloadInfo, dVar, false);
                    if (v.this.j(exc)) {
                        v.this.b.add(v.this.i(exc, compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.version));
                    }
                    if (v.this.k(exc) && (com.xunmeng.pinduoduo.arch.vita.b.a.m() instanceof VitaManagerImpl)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072zR", "0");
                        com.xunmeng.pinduoduo.arch.vita.b.a.d().m().b();
                    }
                }
                v.this.f(dVar, compDownloadInfo);
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.g.a.InterfaceC0471a
            public void b() {
                long currentTimeMillis = System.currentTimeMillis();
                this.f = currentTimeMillis;
                compDownloadInfo.patchTime = currentTimeMillis - this.e;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zf\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, Long.valueOf(compDownloadInfo.patchTime));
                com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.PATCH_TO_EXTRA_DIR_SUCCESS, compDownloadInfo);
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.g.a.InterfaceC0471a
            public void c() {
                compDownloadInfo.patchUpgradeTime = System.currentTimeMillis() - this.f;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zG\u0005\u0007%s\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName, Long.valueOf(compDownloadInfo.patchUpgradeTime));
                com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.PATCH_UPGRADE_SUCCESS, compDownloadInfo);
                if (NewDirCompUtils.a(compDownloadInfo.remoteInfo.uniqueName)) {
                    String str = compDownloadInfo.remoteInfo.uniqueName + File.separator + compDownloadInfo.remoteInfo.version;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072zQ\u0005\u0007%s", "0", str);
                    v.this.f8545a.y(compDownloadInfo.remoteInfo.uniqueName, str);
                }
            }
        };
        if (this.w && compDownloadInfo.downloadingMeta.first != null && compDownloadInfo.downloadingMeta.first.endsWith(".br")) {
            compDownloadInfo.remoteInfo.diffType = "br";
        } else if (compDownloadInfo.downloadingMeta.first != null && compDownloadInfo.downloadingMeta.first.endsWith(".7z")) {
            compDownloadInfo.remoteInfo.diffType = "7z";
        } else if (compDownloadInfo.downloadingMeta.first != null && compDownloadInfo.downloadingMeta.first.endsWith(".zip")) {
            compDownloadInfo.remoteInfo.diffType = "zip";
        } else {
            String h = com.xunmeng.pinduoduo.aop_defensor.h.h("wrong component format: neither br, 7z nor zip. Url is: %s", compDownloadInfo.downloadingMeta.first);
            Logger.logE("Vita.VitaDownloaderV2", h, "0");
            l(10, h, compDownloadInfo, dVar);
            f(dVar, compDownloadInfo);
        }
        if (NewDirCompUtils.a(compDownloadInfo.remoteInfo.uniqueName)) {
            boolean L = L(compDownloadInfo, dVar);
            RemoteComponentInfo remoteComponentInfo = compDownloadInfo.remoteInfo;
            remoteComponentInfo.dirName = compDownloadInfo.remoteInfo.uniqueName + File.separator + compDownloadInfo.remoteInfo.version;
            a2 = com.xunmeng.pinduoduo.arch.vita.b.a.p().a(compDownloadInfo.remoteInfo.uniqueName).b(dVar.c, L, compDownloadInfo.remoteInfo, interfaceC0471a);
        } else {
            a2 = com.xunmeng.pinduoduo.arch.vita.b.a.p().a(compDownloadInfo.remoteInfo.uniqueName).a(dVar.c, compDownloadInfo.remoteInfo, interfaceC0471a);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ES\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(a2), compDownloadInfo.remoteInfo.uniqueName);
        com.xunmeng.basiccomponent.irisinterface.downloader.f.a().e(dVar.f2417a);
        com.xunmeng.pinduoduo.arch.vita.b.a.g().b();
        if (!a2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072F8\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
            return false;
        }
        if (com.xunmeng.pinduoduo.vita.patch.inner.a.c(compDownloadInfo.remoteInfo.securityLevel)) {
            com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.DECRYPT_SUCCESS, compDownloadInfo);
        }
        com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.PATCH_SUCCESS, compDownloadInfo);
        ae(compDownloadInfo.remoteInfo);
        if (AbTest.isTrue("vita_fix_get_manifest_empty_6970", false)) {
            LocalComponentInfo b = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(compDownloadInfo.remoteInfo.uniqueName);
            if (b != null) {
                com.xunmeng.pinduoduo.arch.vita.af.a().f(b.dirName, b.uniqueName, b.version);
            }
        } else {
            com.xunmeng.pinduoduo.arch.vita.af.a().f(compDownloadInfo.remoteInfo.dirName, compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.version);
        }
        k.a().e(compDownloadInfo.remoteInfo.uniqueName);
        String str = compDownloadInfo.remoteInfo.uniqueName;
        if (com.xunmeng.pinduoduo.arch.vita.b.a.m() instanceof VitaManagerImpl) {
            ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).W(str);
        }
        R(compDownloadInfo, true, new IFetcherListener.b(IFetcherListener.ResultType.SUCCESS, null));
        return true;
    }

    private void K(CompDownloadInfo compDownloadInfo, String str) {
        if (P(str, compDownloadInfo.remoteInfo.uniqueName) && Q(str)) {
            this.f8545a.p(str);
        }
    }

    private boolean L(CompDownloadInfo compDownloadInfo, com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
        String V = V(compDownloadInfo, dVar.b);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(VitaDownload.PatchType.BR_DIFF.val, V) && !com.xunmeng.pinduoduo.aop_defensor.l.R(VitaDownload.PatchType.Z7_DIFF.val, V) && !com.xunmeng.pinduoduo.aop_defensor.l.R(VitaDownload.PatchType.ZIP_DIFF.val, V)) {
            return false;
        }
        return true;
    }

    private void O(List<CompDownloadInfo> list) {
        Set set;
        Set hashSet;
        HashMap hashMap = new HashMap();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            CompDownloadInfo compDownloadInfo = (CompDownloadInfo) V.next();
            String str = compDownloadInfo.remoteInfo.dirName;
            String str2 = compDownloadInfo.remoteInfo.uniqueName;
            if (hashMap.containsKey(str)) {
                hashSet = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, str);
            } else {
                hashSet = new HashSet();
            }
            hashSet.add(str2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, compDownloadInfo.remoteInfo.dirName, hashSet);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            SharedPreferences.Editor edit = this.s.edit();
            if (!edit.putStringSet("vita_downloading_components_" + ((String) entry.getKey()), (Set) entry.getValue()).commit() && (set = (Set) entry.getValue()) != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    CompDownloadInfo compDownloadInfo2 = (CompDownloadInfo) V2.next();
                    if (compDownloadInfo2 != null && set.contains(compDownloadInfo2.remoteInfo.uniqueName)) {
                        V2.remove();
                    }
                }
            }
        }
    }

    private boolean Q(String str) {
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.s;
        return aVar.getStringSet("vita_downloading_components_" + str, new HashSet()).isEmpty();
    }

    private void R(CompDownloadInfo compDownloadInfo, boolean z, IFetcherListener.b bVar) {
        r.c();
        if (compDownloadInfo != null && compDownloadInfo.remoteInfo != null) {
            S(z, bVar, compDownloadInfo.remoteInfo.uniqueName);
        }
    }

    private void S(boolean z, IFetcherListener.b bVar, String... strArr) {
        if (strArr != null) {
            ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Z(z, bVar, strArr);
        }
    }

    private boolean T(CompDownloadInfo compDownloadInfo) {
        boolean z;
        String str = "vita-comp-" + compDownloadInfo.remoteInfo.uniqueName;
        Pair<String, String> Y = Y(compDownloadInfo);
        Pair<Boolean, Boolean> W = W(str, compDownloadInfo.remoteInfo.uniqueName, Y.first, compDownloadInfo.remoteInfo.version, compDownloadInfo.downloadPriority);
        if (W.first != null && !com.xunmeng.pinduoduo.aop_defensor.p.g(W.first)) {
            if (W.second != null && com.xunmeng.pinduoduo.aop_defensor.p.g(W.second)) {
                return true;
            }
            return false;
        }
        c.a aVar = new c.a();
        if (TextUtils.isEmpty(Y.first)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FY", "0");
            return false;
        }
        aVar.w(Y.first);
        compDownloadInfo.downloadingMeta = Y;
        aVar.B(U(compDownloadInfo.downloadPriority));
        if (compDownloadInfo.downloadPriority == 8) {
            aVar.Q(true);
        }
        compDownloadInfo.startTime = System.currentTimeMillis();
        aVar.z(com.xunmeng.pinduoduo.arch.vita.utils.o.b(compDownloadInfo)).A("vita_download_channel").E(compDownloadInfo.remoteInfo.sortSeq).K(false);
        aVar.O(IrisConnectType.CDN);
        if (com.aimi.android.common.build.a.s) {
            if (!compDownloadInfo.remoteInfo.backgroundDownload && !compDownloadInfo.remoteInfo.uniqueName.contains("titan")) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = compDownloadInfo.remoteInfo.backgroundDownload;
        }
        aVar.R(z);
        Logger.logI("Vita.VitaDownloaderV2", "[Start download component] compUniqueName: %s; RemoteVersion: %s;  LocalVersion: %s; urlType: %s; securityLevel: %d; background: %b", "0", compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.version, compDownloadInfo.localVersion, V(compDownloadInfo, Y.first), Integer.valueOf(compDownloadInfo.remoteInfo.securityLevel), Boolean.valueOf(compDownloadInfo.remoteInfo.backgroundDownload));
        try {
            com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> c = com.xunmeng.basiccomponent.irisinterface.downloader.f.a().c(aVar.T());
            if (c != null) {
                c.a(this.z);
                com.xunmeng.basiccomponent.irisinterface.downloader.e d = c.d();
                if (d != null) {
                    this.s.putString(str, d.f2419a);
                }
            }
            com.xunmeng.pinduoduo.arch.vita.utils.e.b(VitaConstants.ReportPatchCode.START_DOWNLOAD, compDownloadInfo);
            return true;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.arch.vita.b.a.d().n().f(compDownloadInfo.remoteInfo.uniqueName, 12, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ge\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            return false;
        }
    }

    private Pair<Boolean, Boolean> W(String str, String str2, String str3, String str4, int i) {
        com.xunmeng.basiccomponent.irisinterface.downloader.e X = X(str);
        if (X != null && !TextUtils.isEmpty(X.f)) {
            CompDownloadInfo compDownloadInfo = (CompDownloadInfo) com.xunmeng.pinduoduo.arch.vita.utils.u.a(this.t, X.f, CompDownloadInfo.class);
            if (compDownloadInfo == null) {
                this.u.e(X.f2419a);
                return Pair.create(true, false);
            } else if (com.xunmeng.pinduoduo.arch.vita.utils.a.j() && !TextUtils.equals(X.c, str3)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gw\u0005\u0007%s", "0", str2);
                this.u.e(X.f2419a);
                return Pair.create(true, false);
            } else {
                String c = this.f8545a.c(str2);
                boolean containsKey = com.xunmeng.pinduoduo.arch.vita.b.a.d().i().b().containsKey(str2);
                String str5 = compDownloadInfo.localVersion;
                if (com.xunmeng.pinduoduo.arch.vita.b.a.h().a("ab_vita_ignore_so_version_check_6410", true)) {
                    if (!containsKey && !com.xunmeng.pinduoduo.vita.patch.b.c.c(c, str5)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072GQ\u0005\u0007%s\u0005\u0007%s", "0", str5, c);
                        this.u.e(X.f2419a);
                        return Pair.create(true, false);
                    }
                } else if (!com.xunmeng.pinduoduo.vita.patch.b.c.c(c, str5)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072GQ\u0005\u0007%s\u0005\u0007%s", "0", str5, c);
                    this.u.e(X.f2419a);
                    return Pair.create(true, false);
                }
                String str6 = compDownloadInfo.remoteInfo.version;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072H4\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", compDownloadInfo.remoteInfo.uniqueName, str6, str4, Integer.valueOf(X.b));
                com.xunmeng.basiccomponent.irisinterface.downloader.f.a().g(X.f2419a, U(i));
                if (com.xunmeng.pinduoduo.arch.vita.utils.z.h(str6, str4)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072H5", "0");
                    this.u.e(X.f2419a);
                } else if (com.xunmeng.pinduoduo.arch.vita.utils.z.h(str4, str6)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hr", "0");
                    return Pair.create(false, false);
                } else {
                    int i2 = X.b;
                    if (i2 != 2 && i2 != 1) {
                        if (i2 != 4 && i2 != 8) {
                            if (i2 == 16) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ik", "0");
                                this.u.e(X.f2419a);
                            }
                        } else {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072HX", "0");
                            this.u.d(X.f2419a, this.z);
                            return Pair.create(false, true);
                        }
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HI", "0");
                        return Pair.create(false, true);
                    }
                }
                return Pair.create(true, false);
            }
        }
        return Pair.create(true, false);
    }

    private com.xunmeng.basiccomponent.irisinterface.downloader.e X(String str) {
        String string = this.s.getString(str, com.pushsdk.a.d);
        if (!TextUtils.isEmpty(string)) {
            return com.xunmeng.basiccomponent.irisinterface.downloader.f.a().f(string);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
        if (Z(r2) == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.support.v4.util.Pair<java.lang.String, java.lang.String> Y(com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo r7) {
        /*
            r6 = this;
            com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo r0 = r7.remoteInfo
            java.lang.String r1 = ""
            android.support.v4.util.Pair r2 = android.support.v4.util.Pair.create(r1, r1)
            android.support.v4.util.Pair<java.lang.String, java.lang.String> r3 = r7.downloadingMeta
            F r3 = r3.first
            java.lang.String r3 = (java.lang.String) r3
            com.xunmeng.pinduoduo.arch.vita.inner.VitaDownload$PatchType r3 = com.xunmeng.pinduoduo.arch.vita.inner.VitaDownload.a(r7, r3)
            int[] r4 = com.xunmeng.pinduoduo.arch.vita.inner.v.AnonymousClass3.f8548a
            int r5 = r3.ordinal()
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.b(r4, r5)
            switch(r4) {
                case 1: goto L45;
                case 2: goto L36;
                case 3: goto L27;
                case 4: goto L21;
                case 5: goto L21;
                case 6: goto L21;
                default: goto L1f;
            }
        L1f:
            goto L8c
        L21:
            android.support.v4.util.Pair r2 = r0.getZipFullPair()
            goto L8c
        L27:
            android.support.v4.util.Pair r2 = r0.getZ7FullPair()
            boolean r4 = r6.Z(r2)
            if (r4 == 0) goto L8c
            android.support.v4.util.Pair r2 = r0.getZipFullPair()
            goto L8c
        L36:
            android.support.v4.util.Pair r2 = r0.getBrFullPair()
            boolean r4 = r6.Z(r2)
            if (r4 == 0) goto L8c
            android.support.v4.util.Pair r2 = r0.getZipFullPair()
            goto L8c
        L45:
            boolean r2 = r0.supportDiff
            if (r2 == 0) goto L6e
            android.support.v4.util.Pair r2 = r0.getBrDiffPair()
            boolean r4 = r6.w
            if (r4 == 0) goto L58
            boolean r4 = r6.Z(r2)
            if (r4 != 0) goto L58
            goto L8c
        L58:
            android.support.v4.util.Pair r2 = r0.getZ7DiffPair()
            boolean r4 = r6.Z(r2)
            if (r4 != 0) goto L63
            goto L8c
        L63:
            android.support.v4.util.Pair r2 = r0.getZipDiffPair()
            boolean r4 = r6.Z(r2)
            if (r4 != 0) goto L6e
            goto L8c
        L6e:
            android.support.v4.util.Pair r2 = r0.getBrFullPair()
            boolean r4 = r6.w
            if (r4 == 0) goto L7d
            boolean r4 = r6.Z(r2)
            if (r4 != 0) goto L7d
            goto L8c
        L7d:
            android.support.v4.util.Pair r2 = r0.getZ7FullPair()
            boolean r4 = r6.Z(r2)
            if (r4 != 0) goto L88
            goto L8c
        L88:
            android.support.v4.util.Pair r2 = r0.getZipFullPair()
        L8c:
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r4 = 0
            com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo r7 = r7.remoteInfo
            java.lang.String r7 = r7.uniqueName
            r0[r4] = r7
            r7 = 1
            r0[r7] = r3
            r7 = 2
            r0[r7] = r2
            java.lang.String r7 = "\u0005\u00072Iz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s"
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logD(r1, r7, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.vita.inner.v.Y(com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo):android.support.v4.util.Pair");
    }

    private boolean Z(Pair<String, String> pair) {
        if (pair != null && !TextUtils.isEmpty(pair.first)) {
            return false;
        }
        return true;
    }

    private void aa(RemoteComponentInfo remoteComponentInfo) {
        if (remoteComponentInfo == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.x));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.arch.vita.f.c) V.next()).a(remoteComponentInfo);
        }
    }

    private void ab(RemoteComponentInfo remoteComponentInfo) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.x));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.arch.vita.f.c) V.next()).b(remoteComponentInfo);
        }
    }

    private void ac(RemoteComponentInfo remoteComponentInfo, int i) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.x));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.arch.vita.f.c) V.next()).c(remoteComponentInfo, i);
        }
    }

    private void ad(RemoteComponentInfo remoteComponentInfo) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.y));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.arch.vita.f.e) V.next()).d(remoteComponentInfo);
        }
    }

    private void ae(RemoteComponentInfo remoteComponentInfo) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.y));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.arch.vita.f.e) V.next()).e(remoteComponentInfo);
        }
    }

    private void af(RemoteComponentInfo remoteComponentInfo, int i) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.y));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.arch.vita.f.e) V.next()).f(remoteComponentInfo, i);
        }
    }

    public static v c() {
        if (q == null) {
            synchronized (v.class) {
                if (q == null) {
                    q = new v();
                }
            }
        }
        return q;
    }

    public void f(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar, CompDownloadInfo compDownloadInfo) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072B9", "0");
        com.xunmeng.basiccomponent.irisinterface.downloader.f.a().e(dVar.f2417a);
        String str = Y(compDownloadInfo).first;
        if (!TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072By\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
            compDownloadInfo.isDegrade = true;
            T(compDownloadInfo);
            V(compDownloadInfo, str);
            return;
        }
        R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.ALL_RETRY_FAIL, "No more url to retry"));
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072BQ\u0005\u0007%s", "0", compDownloadInfo.remoteInfo.uniqueName);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(java.lang.Exception r17, com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo r18, com.xunmeng.basiccomponent.irisinterface.downloader.d r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.vita.inner.v.g(java.lang.Exception, com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo, com.xunmeng.basiccomponent.irisinterface.downloader.d, boolean):void");
    }

    public String i(Exception exc, String str, String str2) {
        return str + str2 + com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
    }

    public void n(com.xunmeng.pinduoduo.arch.vita.f.c cVar) {
        this.x.add(cVar);
    }

    public void o(com.xunmeng.pinduoduo.arch.vita.f.e eVar) {
        this.y.add(eVar);
    }

    private v() {
        al g = com.xunmeng.pinduoduo.arch.vita.b.a.g();
        this.f8545a = g;
        this.s = g.m();
        this.w = xmg.mobilebase.brotli.a.f26584a;
    }

    private void A(CompDownloadInfo compDownloadInfo) {
        boolean z;
        String str;
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.m()) {
            return;
        }
        VitaDownload.PatchType a2 = VitaDownload.a(compDownloadInfo, compDownloadInfo.downloadingMeta.first);
        boolean z2 = compDownloadInfo.isDegrade;
        if (a2 != VitaDownload.PatchType.BR_DIFF && a2 != VitaDownload.PatchType.Z7_DIFF && a2 != VitaDownload.PatchType.ZIP_DIFF) {
            z = false;
        } else {
            z = true;
        }
        if (a2 != VitaDownload.PatchType.BR_DIFF && a2 != VitaDownload.PatchType.BR_FULL) {
            if (a2 != VitaDownload.PatchType.Z7_DIFF && a2 != VitaDownload.PatchType.Z7_FULL) {
                str = "zip";
            } else {
                str = "7z";
            }
        } else {
            str = "br";
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().v().h(compDownloadInfo, z2, z, str);
    }

    private boolean B(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar, String str, String str2) {
        if (!D(dVar)) {
            return true;
        }
        return !this.v.contains(C(dVar.o, dVar.n, str, str2));
    }

    private boolean E(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file) || file.length() <= 0) {
            return false;
        }
        return true;
    }

    private void F(final com.xunmeng.basiccomponent.irisinterface.downloader.d dVar, final CompDownloadInfo compDownloadInfo) {
        boolean z = false;
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_vita_set_immediatedownload_6030", false);
        if (compDownloadInfo.downloadPriority != 8 || isFlowControl) {
            compDownloadInfo.downloadImmediately = com.xunmeng.pinduoduo.arch.vita.b.a.d().v().i(compDownloadInfo.remoteInfo.uniqueName);
            compDownloadInfo.downloadPriority = com.xunmeng.pinduoduo.arch.vita.b.a.d().v().j(compDownloadInfo.remoteInfo.uniqueName);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        Logger.logD("Vita.VitaDownloaderV2", "execute:run1 compId:%s, downloadImmediately:%b, downloadPriority:%d, startTime: %d, backgroundDownload: %b", "0", compDownloadInfo.remoteInfo.uniqueName, Boolean.valueOf(compDownloadInfo.downloadImmediately), Integer.valueOf(compDownloadInfo.downloadPriority), Long.valueOf(currentTimeMillis), Boolean.valueOf(compDownloadInfo.remoteInfo.backgroundDownload));
        if (!com.aimi.android.common.build.a.s ? !compDownloadInfo.remoteInfo.backgroundDownload : !(compDownloadInfo.remoteInfo.backgroundDownload || compDownloadInfo.remoteInfo.uniqueName.contains("titan"))) {
            z = true;
        }
        com.xunmeng.pinduoduo.arch.vita.fs.a.a.b().d(new com.xunmeng.pinduoduo.arch.vita.fs.a.c(new Runnable(this, compDownloadInfo, currentTimeMillis, dVar) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.w

            /* renamed from: a  reason: collision with root package name */
            private final v f8549a;
            private final CompDownloadInfo b;
            private final long c;
            private final com.xunmeng.basiccomponent.irisinterface.downloader.d d;

            @Override // java.lang.Runnable
            public void run() {
                this.f8549a.p(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8549a = this;
                this.b = compDownloadInfo;
                this.c = currentTimeMillis;
                this.d = dVar;
            }
        }, compDownloadInfo.downloadImmediately, compDownloadInfo.downloadPriority, z));
    }

    private boolean G(String str, String str2) throws IOException {
        FileInputStream fileInputStream;
        Throwable th;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return false;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            fileInputStream = null;
            th = th2;
        }
        try {
            boolean j = com.xunmeng.pinduoduo.arch.vita.utils.z.j(str2, fileInputStream);
            com.xunmeng.pinduoduo.arch.vita.utils.z.k(fileInputStream);
            return j;
        } catch (Throwable th3) {
            th = th3;
            com.xunmeng.pinduoduo.arch.vita.utils.z.k(fileInputStream);
            throw th;
        }
    }

    private boolean M(Exception exc) {
        String s = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
        if (TextUtils.isEmpty(s)) {
            return false;
        }
        if (!s.contains("Read-only file system") && !s.contains("Permission denied")) {
            return false;
        }
        return true;
    }

    private void N(int i, String str, CompDownloadInfo compDownloadInfo, com.xunmeng.basiccomponent.irisinterface.downloader.d dVar, Map<String, String> map) {
        Map<String, String> c = com.xunmeng.pinduoduo.arch.vita.utils.h.a().b("compName", com.xunmeng.pinduoduo.arch.vita.utils.f.a(compDownloadInfo.remoteInfo.uniqueName)).b("localVersion", compDownloadInfo.localVersion).b("newVersion", compDownloadInfo.remoteInfo.version).b("downloadUrl", dVar.b).b("patchType", V(compDownloadInfo, dVar.b)).b("realLocalVersion", this.f8545a.c(compDownloadInfo.remoteInfo.uniqueName)).b("irisDownloader", "true").c();
        if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            c.putAll(map);
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.d().n().a(compDownloadInfo.remoteInfo.uniqueName, i, str, c);
    }

    private static String V(CompDownloadInfo compDownloadInfo, String str) {
        VitaDownload.PatchType a2 = VitaDownload.a(compDownloadInfo, str);
        if (a2 != null) {
            return a2.val;
        }
        return VitaDownload.PatchType.UNKNOWN.val;
    }

    public boolean h(Exception exc, String str, String str2) {
        if (!j(exc)) {
            return true;
        }
        return !this.b.contains(i(exc, str, str2));
    }

    public boolean j(Exception exc) {
        if (!k(exc) && !M(exc)) {
            return false;
        }
        return true;
    }

    public boolean k(Exception exc) {
        String s = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
        if (TextUtils.isEmpty(s)) {
            return false;
        }
        if (!s.contains("No space left on device") && !s.contains("Disk space overflow") && !s.contains("write failed: ENOSPC (No space left on device)") && !s.contains("open failed: ENOSPC (No space left on device)")) {
            return false;
        }
        return true;
    }

    public void m(List<CompDownloadInfo> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            O(list);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                CompDownloadInfo compDownloadInfo = (CompDownloadInfo) V.next();
                if (compDownloadInfo != null) {
                    if (compDownloadInfo.remoteInfo != null && com.xunmeng.pinduoduo.arch.vita.b.a.m().P(compDownloadInfo.remoteInfo.uniqueName, compDownloadInfo.remoteInfo.version)) {
                        R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.EXCEPTION_PROTECTION, "version block"));
                    } else {
                        aa(compDownloadInfo.remoteInfo);
                        if (!T(compDownloadInfo)) {
                            R(compDownloadInfo, false, new IFetcherListener.b(IFetcherListener.ResultType.DOWNLOAD_HANDLE_ERROR, "download failed"));
                        }
                    }
                }
            }
        }
    }

    public h d() {
        return r;
    }
}
