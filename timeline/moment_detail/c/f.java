package com.xunmeng.pinduoduo.timeline.moment_detail.c;

import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.a.ap;
import com.xunmeng.pinduoduo.timeline.entity.BottomRecModel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private final BottomRecModel p;
    private final boolean q;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList();
        if (this.q) {
            arrayList.add(new ap());
        } else {
            arrayList.add(new com.xunmeng.pinduoduo.timeline.moment_detail.b.c());
        }
        arrayList.add(new com.xunmeng.pinduoduo.timeline.moment_detail.b.d(this.p));
        return arrayList;
    }

    public f(BottomRecModel bottomRecModel, boolean z) {
        this.p = bottomRecModel;
        this.q = z;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 33;
    }
}
