package com.xunmeng.pinduoduo.wallet.common.card.rec;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public Runnable f25509a;
    private int d;
    private boolean e = false;

    public void b(int i) {
        if (i > 0) {
            this.d = i;
            this.e = true;
        }
    }

    public void c(Runnable runnable) {
        if (this.e) {
            int i = this.d - 1;
            this.d = i;
            if (i <= 0) {
                this.e = false;
                Runnable runnable2 = this.f25509a;
                if (runnable2 != null) {
                    runnable2.run();
                    this.f25509a = null;
                    return;
                }
                return;
            }
            return;
        }
        runnable.run();
    }
}
