package com.xunmeng.pinduoduo.lego.util;

import com.xunmeng.pinduoduo.apm.common.FinalizeWatcher;

/* loaded from: classes4.dex */
final /* synthetic */ class e implements FinalizeWatcher.a {
    private final Runnable c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static FinalizeWatcher.a b(Runnable runnable) {
        return new e(runnable);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.FinalizeWatcher.a
    public void a() {
        this.c.run();
    }

    private e(Runnable runnable) {
        this.c = runnable;
    }
}
