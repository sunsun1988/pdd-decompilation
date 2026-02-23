package com.xunmeng.pinduoduo.timeline.moment_detail.c;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.a.ap;
import com.xunmeng.pinduoduo.timeline.entity.LegoTemplateData;
import com.xunmeng.pinduoduo.timeline.manager.n;
import com.xunmeng.pinduoduo.timeline.new_moments.d.u;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class j extends u {
    public final LegoTemplateData p;
    public final JsonElement q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.u, com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList(0);
        if (!r()) {
            return arrayList;
        }
        arrayList.add(new ap());
        com.xunmeng.pinduoduo.timeline.new_moments.b.j jVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.j();
        jVar.b = this.C;
        jVar.f23872a = n.f23492a.a(this.C);
        arrayList.add(jVar);
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.u, com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        if (this.C != null) {
            return true;
        }
        return false;
    }

    public j(LegoTemplateData legoTemplateData, JsonElement jsonElement) {
        this.p = legoTemplateData;
        this.q = jsonElement;
    }
}
