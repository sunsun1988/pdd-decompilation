package com.xunmeng.pinduoduo.timeline.new_moments.b;

import com.xunmeng.pinduoduo.social.common.comment.u;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i extends ab {

    /* renamed from: a  reason: collision with root package name */
    public boolean f23871a;
    private List<WorkSpec> j = new ArrayList(0);
    private List<UgcOutBean> k = new ArrayList(0);
    private List<u> l = new ArrayList(0);

    public List<WorkSpec> b() {
        if (this.j == null) {
            this.j = new ArrayList(0);
        }
        return this.j;
    }

    public List<UgcOutBean> d() {
        if (this.k == null) {
            this.k = new ArrayList(0);
        }
        return this.k;
    }

    public List<u> f() {
        if (this.l == null) {
            this.l = new ArrayList(0);
        }
        return this.l;
    }

    public void c(List<WorkSpec> list) {
        this.j = list;
    }

    public void e(List<UgcOutBean> list) {
        this.k = list;
    }

    public void g(List<u> list) {
        this.l = list;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 6;
    }
}
