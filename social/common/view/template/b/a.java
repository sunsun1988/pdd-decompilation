package com.xunmeng.pinduoduo.social.common.view.template.b;

import android.view.View;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.expand.e;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a<V extends View> {

    /* renamed from: a  reason: collision with root package name */
    protected V f22233a;
    private e k;
    private UniversalDetailConDef l;
    private ComplexElementDef m;
    private EventTrackSafetyUtils.Builder n;
    private String o;
    private int p;
    private int q;
    private int r;

    private void s() {
        this.p = 0;
        this.q = Integer.MAX_VALUE;
        this.r = 16;
    }

    public void j() {
        V v = this.f22233a;
        if (v instanceof TextAreaTypeView) {
            UniversalDetailConDef universalDetailConDef = this.l;
            if (universalDetailConDef != null) {
                ((TextAreaTypeView) v).b(this.k, universalDetailConDef, this.n, this.o, this.r, this.q, this.p);
                return;
            }
            ComplexElementDef complexElementDef = this.m;
            if (complexElementDef != null) {
                ((TextAreaTypeView) v).a(this.k, complexElementDef, this.n, this.o, this.r, this.q, this.p);
            }
        }
    }

    public a(V v) {
        this.f22233a = v;
        s();
    }

    public a b(e eVar) {
        this.k = eVar;
        return this;
    }

    public a c(UniversalDetailConDef universalDetailConDef) {
        this.l = universalDetailConDef;
        return this;
    }

    public a d(ComplexElementDef complexElementDef) {
        this.m = complexElementDef;
        return this;
    }

    public a e(EventTrackSafetyUtils.Builder builder) {
        this.n = builder;
        return this;
    }

    public a f(String str) {
        this.o = str;
        return this;
    }

    public a g(int i) {
        this.p = i;
        return this;
    }

    public a h(int i) {
        this.q = i;
        return this;
    }

    public a i(int i) {
        this.r = i;
        return this;
    }
}
