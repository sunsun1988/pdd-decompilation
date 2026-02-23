package com.xunmeng.pinduoduo.timeline.friends_selection;

import java.util.List;

/* loaded from: classes6.dex */
public final /* synthetic */ class ab implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final List c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(List list) {
        return new ab(list);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.addAll((List) obj);
    }

    private ab(List list) {
        this.c = list;
    }
}
