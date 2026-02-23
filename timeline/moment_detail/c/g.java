package com.xunmeng.pinduoduo.timeline.moment_detail.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    public int p;
    public String q;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList(1);
        if (this.p > 0 && !TextUtils.isEmpty(this.q)) {
            com.xunmeng.pinduoduo.timeline.moment_detail.b.a aVar = new com.xunmeng.pinduoduo.timeline.moment_detail.b.a();
            aVar.f23644a = this.p;
            arrayList.add(aVar);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 1;
    }
}
