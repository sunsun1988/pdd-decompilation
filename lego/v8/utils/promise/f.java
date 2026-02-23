package com.xunmeng.pinduoduo.lego.v8.utils.promise;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final /* synthetic */ class f implements t {
    private final LePromise c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t b(LePromise lePromise) {
        return new f(lePromise);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
    public void a(Object obj) {
        this.c.h(obj);
    }

    private f(LePromise lePromise) {
        this.c = lePromise;
    }
}
