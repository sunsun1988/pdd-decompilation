package com.xunmeng.pinduoduo.social.mall.entity.a;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends Trackable<MallMoment> {

    /* renamed from: a  reason: collision with root package name */
    public final int f22307a;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f22307a != cVar.f22307a || !j$$ExternalSynthetic0.m0(this.listId, cVar.listId)) {
            return false;
        }
        return j$$ExternalSynthetic0.m0(this.t, cVar.t);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public int hashCode() {
        int i;
        int i2 = 0;
        if (this.t != 0) {
            i = ((MallMoment) this.t).hashCode();
        } else {
            i = 0;
        }
        int i3 = ((i * 31) + this.f22307a) * 31;
        if (this.listId != null) {
            i2 = l.i(this.listId);
        }
        return i3 + i2;
    }

    public c(MallMoment mallMoment, String str, int i) {
        super(mallMoment, str);
        this.f22307a = i;
    }
}
