package com.xunmeng.pinduoduo.timeline.new_moments.b;

import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.entity.MIBaseData;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b<D extends MIBaseData> extends ab {
    private final int b;
    private D c;

    public b(int i) {
        this.b = i;
    }

    public void a(D d) {
        this.c = d;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return this.b;
    }
}
