package com.xunmeng.pinduoduo.personal_center.util;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Runnable f19209a;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f19209a.run();
        } catch (Exception e) {
            Logger.i("PersonalSafeRunnable", e);
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
        }
    }

    public j(Runnable runnable) {
        this.f19209a = runnable;
    }

    private j() {
    }
}
