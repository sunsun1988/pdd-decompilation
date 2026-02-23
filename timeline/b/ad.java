package com.xunmeng.pinduoduo.timeline.b;

/* loaded from: classes6.dex */
public final /* synthetic */ class ad implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final StringBuilder c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(StringBuilder sb) {
        return new ad(sb);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.append((String) obj);
    }

    private ad(StringBuilder sb) {
        this.c = sb;
    }
}
