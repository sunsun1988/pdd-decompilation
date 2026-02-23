package com.xunmeng.pinduoduo.goods.bottom.a;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.bottom.section.p;
import com.xunmeng.pinduoduo.goods.model.m;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final p f15685a;
    public final com.xunmeng.pinduoduo.goods.entity.section.a.b b;
    public final String c;
    private final ViewGroup n;
    private final LayoutInflater o;
    private boolean p;
    private View q;

    public String d() {
        return this.b.getSectionId();
    }

    public boolean e() {
        return this.f15685a.h(this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return TextUtils.equals(this.c, ((b) obj).c);
        }
        return false;
    }

    public boolean f(String str) {
        return this.f15685a.z(str);
    }

    public void g() {
        if (!this.p) {
            this.p = true;
            this.f15685a.A();
            View j = this.f15685a.j(this.o, this.n);
            this.q = j;
            if (j != null) {
                this.n.addView(j);
            }
        }
    }

    public void h(m mVar) {
        Logger.logI("GoodsDetail.BottomSectionWrapper", "onResume, sectionId=" + this.b.getSectionId(), "0");
        this.f15685a.m(mVar, this.b);
    }

    public void i() {
        Logger.logI("GoodsDetail.BottomSectionWrapper", "onDestroy, sectionId=" + this.b.getSectionId(), "0");
        this.f15685a.q();
    }

    public void j(float f) {
        this.f15685a.B(f);
    }

    public boolean k(int i) {
        return this.f15685a.p(this.b, i);
    }

    public int l() {
        return this.f15685a.x();
    }

    public boolean m() {
        if (com.xunmeng.pinduoduo.goods.utils.b.l(this.n) && com.xunmeng.pinduoduo.goods.utils.b.l(this.q)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "BottomSectionWrapper{sectionId=" + this.b.getSectionId() + '}';
    }

    public b(p pVar, LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar, String str) {
        this.f15685a = pVar;
        this.o = layoutInflater;
        this.n = viewGroup;
        this.b = bVar;
        this.c = str;
    }
}
