package com.xunmeng.pinduoduo.social.mall.a.h;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.social.common.entity.NsIndexPath;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f22290a = "abs_section_" + StringUtil.get32UUID();
    private final List<com.xunmeng.pinduoduo.social.mall.base.a.b.a> g = new ArrayList(0);

    public abstract List<com.xunmeng.pinduoduo.social.mall.base.a.b.a> f();

    public void b() {
        ArrayList arrayList = new ArrayList(0);
        arrayList.addAll(f());
        this.g.clear();
        this.g.addAll(arrayList);
        c();
    }

    public void c() {
        boolean z;
        int u = l.u(this.g);
        for (int i = 0; i < u; i++) {
            com.xunmeng.pinduoduo.social.mall.base.a.b.a aVar = (com.xunmeng.pinduoduo.social.mall.base.a.b.a) l.y(this.g, i);
            aVar.d = NsIndexPath.patchIndexPath(0, i);
            boolean z2 = true;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            aVar.e = z;
            if (i != u - 1) {
                z2 = false;
            }
            aVar.f = z2;
        }
    }

    public int d() {
        return l.u(this.g);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return j$$ExternalSynthetic0.m0(this.f22290a, ((a) obj).f22290a);
        }
        return false;
    }

    public List<com.xunmeng.pinduoduo.social.mall.base.a.b.a> e() {
        return this.g;
    }
}
