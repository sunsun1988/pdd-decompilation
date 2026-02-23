package com.xunmeng.pinduoduo.rich.emoji;

import com.xunmeng.pinduoduo.rich.emoji.i;

/* loaded from: classes5.dex */
public final /* synthetic */ class l implements Runnable {
    private final i.b b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(i.b bVar) {
        return new l(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.g();
    }

    private l(i.b bVar) {
        this.b = bVar;
    }
}
