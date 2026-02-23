package com.xunmeng.pinduoduo.vita.adapter.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_storage_base.IApmStorageService;
import com.xunmeng.pinduoduo.app_storage_base.StorageOptCaller;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements com.xunmeng.pinduoduo.arch.vita.n.b {
    private final long c;

    public f(long j) {
        this.c = j;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075wY\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(z.l()));
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.b
    public boolean a() {
        if (z.l() < this.c) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075xp", "0");
            com.xunmeng.pinduoduo.arch.vita.b.a.d().n().c(13, "disk not enough");
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.b
    public void b() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xw\u0005\u0007%s", "0", Long.valueOf(z.l()));
        ((IApmStorageService) Router.build("Pdd.IApmStorageService").getModuleService(IApmStorageService.class)).notifyLowStorage(null, this.c, StorageOptCaller.BasicSupport);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xV\u0005\u0007%s", "0", Long.valueOf(z.l()));
    }
}
