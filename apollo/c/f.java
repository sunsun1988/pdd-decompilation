package com.xunmeng.pinduoduo.apollo.c;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.apollo.g.f {
    private final com.xunmeng.core.config.d b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.apollo.g.f a(com.xunmeng.core.config.d dVar) {
        return new f(dVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.f
    public void onConfigChanged(String str, String str2, String str3) {
        this.b.onConfigChanged(str, str2, str3);
    }

    private f(com.xunmeng.core.config.d dVar) {
        this.b = dVar;
    }
}
