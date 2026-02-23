package com.xunmeng.pinduoduo.arch.config.logic;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.bean.UpgradeEntity;
import com.xunmeng.pinduoduo.arch.config.e.j;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.exception.FrozenUpgradeException;
import com.xunmeng.pinduoduo.arch.config.exception.RetryStrategy;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.util.UpdateToDate;
import com.xunmeng.pinduoduo.arch.config.internal.util.g;
import com.xunmeng.pinduoduo.arch.config.internal.util.n;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.http.exception.UnexpectedCodeException;
import com.xunmeng.pinduoduo.threadpool.SmartExecutor;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8257a;
    private static volatile c h;
    private d e = new d();
    private SmartExecutor f = ThreadPool.getInstance().getSmartExecutor(SubThreadBiz.MangoFetcher);
    private g g = new g("config_update_lock_file");

    public static c b() {
        e c = com.android.efix.d.c(new Object[0], null, f8257a, true, 4231);
        if (c.f1422a) {
            return (c) c.b;
        }
        if (h == null) {
            synchronized (c.class) {
                if (h == null) {
                    h = new c();
                }
            }
        }
        return h;
    }

    private boolean i(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, this, f8257a, false, 4234);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (str == null || !com.xunmeng.pinduoduo.arch.config.e.d.c(str)) {
            return false;
        }
        if (this.e.b(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072oU", "0");
            return false;
        }
        String str2 = com.xunmeng.pinduoduo.arch.config.d.a.a().e().cv;
        if (com.xunmeng.pinduoduo.arch.foundation.b.e.c(str2, str)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072pq\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            return false;
        } else if (com.xunmeng.pinduoduo.arch.config.e.d.d(str2, true)) {
            return new com.xunmeng.pinduoduo.arch.config.e.d(str).h(new com.xunmeng.pinduoduo.arch.config.e.d(str2));
        } else {
            return true;
        }
    }

    private byte[] l(com.xunmeng.pinduoduo.arch.config.b.e eVar, UpgradeEntity upgradeEntity) throws FrozenUpgradeException {
        e c = com.android.efix.d.c(new Object[]{eVar, upgradeEntity}, this, f8257a, false, 21000);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.arch.config.internal.e.a.i(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
        byte[] a2 = com.xunmeng.pinduoduo.arch.config.e.e.a(eVar.a(), upgradeEntity, eVar.b());
        if (a2 != null) {
            upgradeEntity.decryptTime = SystemClock.elapsedRealtime() - elapsedRealtime;
            com.xunmeng.pinduoduo.arch.config.internal.e.a.j(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.decryptTime, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
            return a2;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072qz", "0");
        com.xunmeng.pinduoduo.arch.config.internal.e.a.k(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, "decrypt error: result is null", upgradeEntity.perceiveType);
        upgradeEntity.downgradeType = "downgrade_type_decrypt_fail";
        upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
        throw FrozenUpgradeException.create(ErrorCode.DecryptFailure, RetryStrategy.c(RetryStrategy.StrategyCode.SLEEP));
    }

    private byte[] m(byte[] bArr, UpgradeEntity upgradeEntity) throws FrozenUpgradeException {
        e c = com.android.efix.d.c(new Object[]{bArr, upgradeEntity}, this, f8257a, false, 4248);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        try {
            return j.a(bArr);
        } catch (Exception e) {
            Logger.logE("PinRC.MFetcher", "unGzip error. " + l.s(e), "0");
            throw FrozenUpgradeException.create(ErrorCode.DeCompressFailure, RetryStrategy.d(), l.s(e));
        }
    }

    private void n(byte[] bArr, UpgradeEntity upgradeEntity) throws Exception {
        if (com.android.efix.d.c(new Object[]{bArr, upgradeEntity}, this, f8257a, false, 4249).f1422a) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.arch.config.internal.e.a.l(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
        try {
            byte[] m = m(bArr, upgradeEntity);
            upgradeEntity.decompressTime = SystemClock.elapsedRealtime() - elapsedRealtime;
            com.xunmeng.pinduoduo.arch.config.internal.e.a.m(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.decompressTime, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
            if (upgradeEntity.usingDiff) {
                o(m, upgradeEntity);
            } else {
                p(m, upgradeEntity);
            }
        } catch (Exception e) {
            if (e instanceof FrozenUpgradeException) {
                FrozenUpgradeException frozenUpgradeException = (FrozenUpgradeException) e;
                if (!ErrorCode.DeCompressFailure.equals(frozenUpgradeException.errorCode)) {
                    if (!ErrorCode.PatchFailure.equals(frozenUpgradeException.errorCode)) {
                        if (ErrorCode.Md5VerifyFailure.equals(frozenUpgradeException.errorCode)) {
                            com.xunmeng.pinduoduo.arch.config.internal.e.a.t(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, e.getMessage(), upgradeEntity.perceiveType);
                            upgradeEntity.downgradeType = "downgrade_type_md5_check_fail";
                            upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
                        }
                    } else {
                        com.xunmeng.pinduoduo.arch.config.internal.e.a.q(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, e.getMessage(), upgradeEntity.perceiveType);
                        upgradeEntity.downgradeType = "downgrade_type_diff_fail";
                        upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
                    }
                } else {
                    com.xunmeng.pinduoduo.arch.config.internal.e.a.n(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, e.getMessage(), upgradeEntity.perceiveType);
                    upgradeEntity.downgradeType = "downgrade_type_decompress_fail";
                    upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
                }
            }
            throw e;
        }
    }

    private String q(String str, String str2, boolean z) {
        e c = com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8257a, false, 4252);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (m.j().g()) {
            return r("https://dl-test.pddpic.com", str, str2, z);
        }
        if (z) {
            z = com.xunmeng.pinduoduo.arch.config.d.a.a().d();
        }
        String c2 = m.d().v().c();
        if (!TextUtils.isEmpty(c2)) {
            return s("https://" + c2, str, str2, z);
        } else if (m.j().x("ab_switch_config_cdn_host_0520", true)) {
            return s("https://cfg.pddpic.com", str, str2, z);
        } else {
            return r("https://ccdn.yangkeduo.com", str, str2, z);
        }
    }

    private String r(String str, String str2, String str3, boolean z) {
        e c = com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8257a, false, 4253);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (z) {
            return str + h.h("/mobile-config-api/app_config/%s/%s/%s", str2, str3, "1");
        }
        return str + h.h("/mobile-config-api/app_config/%s/%s", str3, "1");
    }

    private String s(String str, String str2, String str3, boolean z) {
        e c = com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8257a, false, 4254);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (z) {
            return str + h.h("/api/one/mobile_config/diff?old_cv=%s&new_cv=%s&sec_version=%s", str2, str3, "1");
        }
        return str + h.h("/api/one/mobile_config/fulldose?cv=%s&sec_version=%s", str3, "1");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c(final Pair<String, String> pair, boolean z) {
        if (com.android.efix.d.c(new Object[]{pair, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8257a, false, 4237).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.arch.config.e.a.v() && !com.xunmeng.pinduoduo.arch.config.e.a.w()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072pr", "0");
            return;
        }
        String str = (String) pair.first;
        Logger.logD("PinRC.MFetcher", "[MFetcher] Try to enqueue IncomingCv: " + str, "0");
        String str2 = com.xunmeng.pinduoduo.arch.config.d.a.a().e().cv;
        if (!i(str)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072ps\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            n.a().c(true);
            UpdateToDate.a("config").d(true);
            if (z) {
                com.xunmeng.pinduoduo.arch.config.a.a.a().e("not_update", null);
            }
            return;
        }
        Logger.logD("PinRC.MFetcher", "Perceive new upgradable IncomingCv: " + str, "0");
        com.xunmeng.pinduoduo.arch.config.a.a.a().d(new com.xunmeng.pinduoduo.arch.config.e.d(str), new com.xunmeng.pinduoduo.arch.config.e.d(str2));
        n.a().c(false);
        this.f.cancelWaitingTasks();
        this.f.execute("RemoteConfig#MFetcher", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.logic.c.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8258a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f8258a, false, 20966).f1422a) {
                    return;
                }
                c.this.d(pair);
            }
        });
    }

    private void j(UpgradeEntity upgradeEntity, boolean z, String str) throws FrozenUpgradeException {
        boolean z2;
        if (com.android.efix.d.c(new Object[]{upgradeEntity, new Byte(z ? (byte) 1 : (byte) 0), str}, this, f8257a, false, 4244).f1422a) {
            return;
        }
        this.g.a();
        String str2 = com.xunmeng.pinduoduo.arch.config.d.a.a().e().cv;
        if (!z && com.xunmeng.pinduoduo.arch.config.e.d.d(str2, true)) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str3 = upgradeEntity.newCv;
        if (!i(str3)) {
            this.g.c();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072q3\u0005\u0007%s", "0", str3);
            HashMap hashMap = new HashMap();
            l.I(hashMap, "remoteCV", str3);
            l.I(hashMap, "localCV", str2);
            i.e(ErrorCode.UpdateExceptionError.code, "doExecute local is new cv", hashMap);
            return;
        }
        com.xunmeng.pinduoduo.arch.config.internal.e.a.b(upgradeEntity.perceiveType);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072qt\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, str3, Boolean.valueOf(z), Boolean.valueOf(z2));
        String q = q(str2, str3, z2);
        upgradeEntity.set(str2, str3, z2, str, z, q);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072qu\u0005\u0007%s", "0", q);
        try {
            n(l(k(upgradeEntity), upgradeEntity), upgradeEntity);
            if (!com.xunmeng.pinduoduo.arch.config.n.a().l()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072qv", "0");
                com.xunmeng.pinduoduo.arch.config.n.a().k();
            }
            com.xunmeng.pinduoduo.arch.config.internal.util.d.h(str2, str3);
        } catch (Exception e) {
            boolean z3 = e instanceof FrozenUpgradeException;
            if (z3) {
                upgradeEntity.isMutilProcessSupport = true;
                i.a((FrozenUpgradeException) e, upgradeEntity);
            }
            if (z2) {
                Logger.logE("PinRC.MFetcher", "doExecute Diff-Upgrade fails, downgrade to Full-Upgrade." + l.s(e), "0");
                this.g.c();
                j(upgradeEntity, true, str);
            } else {
                Logger.logE("PinRC.MFetcher", "doExecute Full-Upgrade fails." + l.s(e), "0");
                if (z3) {
                    this.g.c();
                    throw ((FrozenUpgradeException) e);
                }
            }
        }
        boolean c = this.g.c();
        Logger.logI("PinRC.MFetcher", "doExecuteNew isSuccess: " + c, "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v9 */
    private com.xunmeng.pinduoduo.arch.config.b.e k(UpgradeEntity upgradeEntity) throws FrozenUpgradeException {
        com.xunmeng.pinduoduo.arch.config.b.e f;
        c cVar = this;
        e c = com.android.efix.d.c(new Object[]{upgradeEntity}, cVar, f8257a, false, 20995);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.arch.config.b.e) c.b;
        }
        ?? d = com.xunmeng.pinduoduo.arch.config.b.c.d();
        try {
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                upgradeEntity.startTime = elapsedRealtime - upgradeEntity.updateStartTime;
                try {
                    com.xunmeng.pinduoduo.arch.config.internal.e.a.c(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.perceiveType, upgradeEntity.startTime, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.downloadUrl, String.valueOf(cVar.e.d()), d);
                    String str = upgradeEntity.downloadUrl;
                    d = d == true ? 1 : 0;
                    f = com.xunmeng.pinduoduo.arch.config.b.c.f(str, d);
                } catch (UnexpectedCodeException e) {
                    e = e;
                    cVar = d == true ? 1 : 0;
                } catch (IOException e2) {
                    e = e2;
                    cVar = d == true ? 1 : 0;
                }
                try {
                    if (f != null) {
                        byte[] a2 = f.a();
                        if (a2 != null && a2.length != 0) {
                            upgradeEntity.downloadTime = SystemClock.elapsedRealtime() - elapsedRealtime;
                            com.xunmeng.pinduoduo.arch.config.internal.e.a.d(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.downloadTime, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType, upgradeEntity.downloadUrl, a2.length, d);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            com.xunmeng.pinduoduo.arch.config.internal.e.a.f(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
                            com.xunmeng.pinduoduo.arch.config.e.i.d(f);
                            upgradeEntity.verifySignTime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                            com.xunmeng.pinduoduo.arch.config.internal.e.a.g(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.verifySignTime, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
                            upgradeEntity.set(f.c(), f.d());
                            return f;
                        }
                        throw new IOException("receive empty data");
                    }
                    throw new IOException("fetchConfigResult is null");
                } catch (UnexpectedCodeException e3) {
                    e = e3;
                    String message = e.getMessage();
                    Logger.logE("PinRC.MFetcher", "download error: " + message + " error code: " + e.getResponseCode(), "0");
                    com.xunmeng.pinduoduo.arch.config.internal.e.a.e(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, message, upgradeEntity.perceiveType, upgradeEntity.downloadUrl, cVar);
                    upgradeEntity.downgradeType = "downgrade_type_download_fail";
                    upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
                    throw FrozenUpgradeException.create(ErrorCode.DownloadFailure, RetryStrategy.c(RetryStrategy.StrategyCode.SLEEP), message);
                } catch (IOException e4) {
                    e = e4;
                    String message2 = e.getMessage();
                    com.xunmeng.pinduoduo.arch.config.internal.e.a.e(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, message2, upgradeEntity.perceiveType, upgradeEntity.downloadUrl, cVar);
                    upgradeEntity.downgradeType = "downgrade_type_download_fail";
                    upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
                    throw FrozenUpgradeException.create(ErrorCode.DownloadFailure, RetryStrategy.c(RetryStrategy.StrategyCode.SLEEP), message2);
                }
            } catch (FrozenUpgradeException e5) {
                String message3 = e5.getMessage();
                if (ErrorCode.SignVerifyFailure.equals(e5.errorCode)) {
                    com.xunmeng.pinduoduo.arch.config.internal.e.a.h(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, message3, upgradeEntity.perceiveType);
                    upgradeEntity.downgradeType = "downgrade_type_verify_sign_fail";
                    upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
                }
                throw e5;
            } catch (Throwable th) {
                String r = l.r(th);
                Logger.logE("PinRC.MFetcher", "download error: " + r, "0");
                throw FrozenUpgradeException.create(ErrorCode.DownloadFailure, RetryStrategy.c(RetryStrategy.StrategyCode.SLEEP), r);
            }
        } catch (UnexpectedCodeException e6) {
            e = e6;
            cVar = d;
        } catch (IOException e7) {
            e = e7;
            cVar = d;
        }
    }

    private void o(byte[] bArr, UpgradeEntity upgradeEntity) throws Exception {
        String str;
        if (com.android.efix.d.c(new Object[]{bArr, upgradeEntity}, this, f8257a, false, 4250).f1422a) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.arch.config.internal.e.a.o(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
        byte[] b = com.xunmeng.pinduoduo.arch.config.d.a.a().b(true);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072r4", "0");
        if (bArr.length > 0) {
            if (b != null && b.length > 0) {
                try {
                    byte[] a2 = xmg.mobilebase.b.a.a(b, bArr);
                    upgradeEntity.diffTime = SystemClock.elapsedRealtime() - elapsedRealtime;
                    com.xunmeng.pinduoduo.arch.config.internal.e.a.p(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.diffTime, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
                    p(a2, upgradeEntity);
                    return;
                } catch (Throwable th) {
                    str = "Patch fails." + th.getMessage();
                }
            } else {
                str = "Patch fails.local data is empty";
            }
        } else {
            str = "Patch fails.diff is empty";
        }
        Logger.logE("PinRC.MFetcher", str, "0");
        throw FrozenUpgradeException.create(ErrorCode.PatchFailure, str);
    }

    private void p(byte[] bArr, UpgradeEntity upgradeEntity) throws FrozenUpgradeException {
        String str;
        String str2;
        long elapsedRealtime;
        Set<String> keySet;
        long elapsedRealtime2;
        if (com.android.efix.d.c(new Object[]{bArr, upgradeEntity}, this, f8257a, false, 4251).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072rb", "0");
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.arch.config.internal.e.a.r(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
        if (com.xunmeng.pinduoduo.arch.config.internal.i.b(bArr, upgradeEntity.fullMd5)) {
            long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime3;
            com.xunmeng.pinduoduo.arch.config.internal.e.a.s(upgradeEntity.usingDiff, upgradeEntity.isDegrade, elapsedRealtime4, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
            try {
                elapsedRealtime = SystemClock.elapsedRealtime();
                com.xunmeng.pinduoduo.arch.config.internal.e.a.u(upgradeEntity.usingDiff, upgradeEntity.isDegrade, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
                com.xunmeng.pinduoduo.arch.config.c.a.a().f(true);
                Map<String, String> d = com.xunmeng.pinduoduo.arch.config.c.a.a().d(bArr);
                keySet = d.keySet();
                com.xunmeng.pinduoduo.arch.config.e.a.y("PinRC.MFetcher", d, upgradeEntity.newCv);
                com.xunmeng.pinduoduo.arch.config.d.a.a().c(bArr, false, upgradeEntity.newCv, upgradeEntity.newCvv);
                elapsedRealtime2 = SystemClock.elapsedRealtime();
                str2 = "0";
                try {
                    str = "PinRC.MFetcher";
                } catch (Throwable th) {
                    th = th;
                    str = "PinRC.MFetcher";
                }
            } catch (Throwable th2) {
                th = th2;
                str = "PinRC.MFetcher";
                str2 = "0";
            }
            try {
                com.xunmeng.pinduoduo.arch.config.internal.e.a.v(upgradeEntity.downloadTime, upgradeEntity.verifySignTime, upgradeEntity.decryptTime, upgradeEntity.decompressTime, upgradeEntity.diffTime, elapsedRealtime4, elapsedRealtime2 - elapsedRealtime, upgradeEntity.usingDiff, upgradeEntity.isDegrade, elapsedRealtime2 - upgradeEntity.updateStartTime, upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.downgradeType, upgradeEntity.downgradePreTime, upgradeEntity.perceiveType);
                com.xunmeng.pinduoduo.arch.config.internal.d.b().e("updateConfigTime", String.valueOf(System.currentTimeMillis()));
                if (keySet != null) {
                    com.xunmeng.pinduoduo.arch.config.a.a.a().c(upgradeEntity.newCv);
                    com.xunmeng.pinduoduo.arch.config.a.a.a().b(keySet);
                }
                n.a().c(true);
                UpdateToDate.a("config").d(true);
                com.xunmeng.pinduoduo.arch.config.a.a.a().e("require_update", "update_success");
                return;
            } catch (Throwable th3) {
                th = th3;
                Logger.logE(str, "Fail to save to localFile." + l.r(th), str2);
                com.xunmeng.pinduoduo.arch.config.internal.e.a.w(upgradeEntity.usingDiff, upgradeEntity.isDegrade, l.r(th), upgradeEntity.localCv, upgradeEntity.newCv, upgradeEntity.perceiveType);
                upgradeEntity.downgradeType = "downgrade_type_save_fail";
                upgradeEntity.downgradePreTime = SystemClock.elapsedRealtime();
                throw FrozenUpgradeException.create(ErrorCode.SaveToLocalFailure, RetryStrategy.c(RetryStrategy.StrategyCode.NO_MORE), l.r(th));
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072rG", "0");
        throw FrozenUpgradeException.create(ErrorCode.Md5VerifyFailure, "newConfigData md5 verify Fail");
    }

    public void d(Pair<String, String> pair) {
        String str;
        if (com.android.efix.d.c(new Object[]{pair}, this, f8257a, false, 4240).f1422a) {
            return;
        }
        try {
            str = (String) pair.first;
            Logger.logI("PinRC.MFetcher", "processInComingCv, cv is " + str, "0");
        } catch (Exception e) {
            Logger.logE("PinRC.MFetcher", "Process FetcherTask fails. " + l.s(e), "0");
            HashMap hashMap = new HashMap();
            l.I(hashMap, "is_mutil_process_update_support", "true");
            int i = ErrorCode.ProcessFetcherTaskException.code;
            i.e(i, "Process FetcherTask fails. " + l.s(e), hashMap);
        }
        if (!i(str)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072pA", "0");
            return;
        }
        Logger.logI("PinRC.MFetcher", "[MFetcher Executor] Retrieve a newCv." + str, "0");
        this.e.c(str);
        j(new UpgradeEntity(str, (String) pair.second, SystemClock.elapsedRealtime()), false, String.valueOf(System.currentTimeMillis()));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072pZ", "0");
    }

    private c() {
    }
}
