package com.xunmeng.pinduoduo.timeline.view;

import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.List;

/* loaded from: classes6.dex */
public final /* synthetic */ class bb implements ItemFlex.b {
    private final List c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ItemFlex.b b(List list) {
        return new bb(list);
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
    public int a() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    private bb(List list) {
        this.c = list;
    }
}
