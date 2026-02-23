package com.xunmeng.pinduoduo.social.new_moments.a;

import com.xunmeng.pinduoduo.social.common.entity.Comment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bj extends a {
    public Comment f;
    private List<Comment> k;

    public List<Comment> g() {
        if (this.k == null) {
            this.k = new ArrayList(0);
        }
        return this.k;
    }

    public void j(List<Comment> list) {
        this.k = list;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 113002;
    }
}
