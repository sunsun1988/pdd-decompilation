package com.xunmeng.pinduoduo.timeline.new_moments.b;

import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k extends ab {

    /* renamed from: a  reason: collision with root package name */
    public int f23873a;
    private List<UgcEntity> d;

    public List<UgcEntity> b() {
        if (this.d == null) {
            this.d = new ArrayList(0);
        }
        return this.d;
    }

    public void c(List<UgcEntity> list) {
        this.d = list;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 27;
    }
}
