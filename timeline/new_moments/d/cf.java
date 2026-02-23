package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cf extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private final List<User> r = new ArrayList(0);

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        com.xunmeng.pinduoduo.social.new_moments.a.as asVar = new com.xunmeng.pinduoduo.social.new_moments.a.as();
        asVar.b(p());
        arrayList.add(asVar);
        return arrayList;
    }

    public void q(List<User> list) {
        this.r.clear();
        this.r.addAll(list);
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 952784;
    }

    public List<User> p() {
        return this.r;
    }
}
