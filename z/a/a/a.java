package com.xunmeng.pinduoduo.z.a.a;

import com.xunmeng.pinduoduo.threadpool.PddHandler;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class a implements cc.suitalk.ipcinvoker.j.a {
    public static com.android.efix.a b;
    final PddHandler c;
    final String d;

    @Override // cc.suitalk.ipcinvoker.j.a
    public boolean a(Runnable runnable) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{runnable}, this, b, false, 22205);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.c.post(this.d, runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, PddHandler pddHandler) {
        this.d = str;
        this.c = pddHandler;
    }
}
