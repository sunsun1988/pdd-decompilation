package com.xunmeng.pinduoduo.timeline.moment_feed.h;

import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private boolean p;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.xunmeng.pinduoduo.timeline.moment_feed.b.b(this.p));
        return arrayList;
    }

    public a(boolean z) {
        this.p = z;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 113011;
    }
}
