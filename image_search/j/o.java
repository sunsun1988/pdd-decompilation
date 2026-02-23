package com.xunmeng.pinduoduo.image_search.j;

import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.List;

/* loaded from: classes4.dex */
public final /* synthetic */ class o implements ItemFlex.b {
    private final List c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ItemFlex.b b(List list) {
        return new o(list);
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
    public int a() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    private o(List list) {
        this.c = list;
    }
}
