package com.xunmeng.pinduoduo.timeline.new_moments.profile.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private String p;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(this.p)) {
            return arrayList;
        }
        arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.f(this.p));
        return arrayList;
    }

    public a(String str) {
        this.p = str;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 300001;
    }
}
