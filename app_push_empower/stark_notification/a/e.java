package com.xunmeng.pinduoduo.app_push_empower.stark_notification.a;

import com.xunmeng.pinduoduo.app_push_empower.stark_notification.main.StarkBinder;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {
    private final StarkBinder b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(StarkBinder starkBinder) {
        return new e(starkBinder);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.refresh();
    }

    private e(StarkBinder starkBinder) {
        this.b = starkBinder;
    }
}
