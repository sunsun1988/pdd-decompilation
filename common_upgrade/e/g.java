package com.xunmeng.pinduoduo.common_upgrade.e;

import com.google.gson.Gson;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchReportAction;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.PatchUpgradeInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d> {

    /* renamed from: a  reason: collision with root package name */
    public final PatchUpgradeInfo f13864a;
    public final a b;

    public g(PatchUpgradeInfo patchUpgradeInfo, a aVar) {
        this.f13864a = patchUpgradeInfo;
        this.b = aVar;
    }

    @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
    /* renamed from: c */
    public void onCompleted(final com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Upgrade, "PatchIrisDownloadCallback#onCompleted", new Runnable() { // from class: com.xunmeng.pinduoduo.common_upgrade.e.g.1
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                try {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073fe", "0");
                    com.xunmeng.basiccomponent.irisinterface.downloader.d dVar2 = dVar;
                    if (dVar2 == null) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073fs", "0");
                        return;
                    }
                    int i = dVar2.f;
                    File file = new File(dVar.c);
                    com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> a2 = com.xunmeng.pinduoduo.arch.foundation.c.c().g().a(com.xunmeng.pinduoduo.arch.foundation.b.a.a());
                    if (i == 8 && file.exists() && file.isFile()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    PatchUpgradeInfo patchUpgradeInfo = (PatchUpgradeInfo) a2.get().fromJson(dVar.e, (Class<Object>) PatchUpgradeInfo.class);
                    HashMap hashMap = new HashMap();
                    hashMap.put("downloadType", "IrisDownloadPatch");
                    if (z) {
                        g.this.b.I(PatchReportAction.DownloadOk, patchUpgradeInfo.patchVersion, null, hashMap);
                        g.this.b.E(patchUpgradeInfo, dVar.c);
                    } else {
                        String str = "[Iris] download fail, errorCode:" + dVar.o + ", errorMsg:" + dVar.l;
                        hashMap.put("status", String.valueOf(dVar.f));
                        hashMap.put(Consts.ERRPR_CODE, String.valueOf(dVar.o));
                        hashMap.put("description", str);
                        g.this.b.I(PatchReportAction.DownloadFail, patchUpgradeInfo.patchVersion, null, hashMap);
                        g.this.b.F(patchUpgradeInfo, "ResponseCode " + dVar.o);
                        g.this.b.B(g.this.f13864a);
                        Logger.logI("Upgrade.IrisCallback", str, "0");
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073fQ\u0005\u0007%s", "0", Boolean.valueOf(z));
                } catch (Exception e) {
                    g.this.b.B(g.this.f13864a);
                    Logger.e("Upgrade.IrisCallback", "[onCompleted] read download info error: %s", e);
                }
            }
        });
    }

    @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
    public void onProgress(long j, long j2) {
    }
}
