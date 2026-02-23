package com.xunmeng.pinduoduo.pisces.a;

import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.List;

/* loaded from: classes5.dex */
public final /* synthetic */ class g implements ItemFlex.b {
    private final List c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ItemFlex.b b(List list) {
        return new g(list);
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
    public int a() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    private g(List list) {
        this.c = list;
    }
}
