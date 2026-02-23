package com.xunmeng.pinduoduo.lego.v8.utils.promise;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final /* synthetic */ class o implements t {
    private final LePromise c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t b(LePromise lePromise) {
        return new o(lePromise);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
    public void a(Object obj) {
        this.c.D(obj);
    }

    private o(LePromise lePromise) {
        this.c = lePromise;
    }
}
