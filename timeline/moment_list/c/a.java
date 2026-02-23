package com.xunmeng.pinduoduo.timeline.moment_list.c;

import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    public boolean p;
    public String q;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList(1);
        if (!this.p) {
            com.xunmeng.pinduoduo.timeline.moment_list.b.a aVar = new com.xunmeng.pinduoduo.timeline.moment_list.b.a();
            aVar.f23716a = this.q;
            arrayList.add(aVar);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 2;
    }
}
