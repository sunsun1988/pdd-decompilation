package com.xunmeng.pinduoduo.goods.bottom.a;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.b.h;
import com.xunmeng.pinduoduo.goods.dynamic.b.e;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.goods.util.n;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.pinduoduo.goods.o.b<Integer> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15686a;
    public a b;
    private final ProductDetailFragment g;
    private int h;
    private int i;
    private boolean j = false;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void u(boolean z);
    }

    public boolean d() {
        int i = this.i;
        if (i >= 0 && this.h > i) {
            return false;
        }
        return true;
    }

    public void e() {
        GoodsViewModel ac;
        if (this.i >= 0 && (ac = this.g.ac()) != null) {
            ac.getScrollFirstPosObservable().b(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: f */
    public void update(Integer num) {
        boolean z;
        if (num == null) {
            return;
        }
        this.h = p.b(num);
        if (this.f15686a) {
            return;
        }
        a aVar = this.b;
        if (aVar != null) {
            if (p.b(num) <= this.i) {
                z = true;
            } else {
                z = false;
            }
            aVar.u(z);
        }
        if (this.j && p.b(num) > this.i) {
            com.xunmeng.pinduoduo.goods.bottom.c aj = this.g.aj();
            if (!aj.p()) {
                this.j = false;
                aj.d(this.g.e);
            }
        }
    }

    public c(ProductDetailFragment productDetailFragment, String str) {
        h Z;
        GoodsViewModel ac;
        this.g = productDetailFragment;
        Integer b = e.b(str);
        if (b != null && (Z = productDetailFragment.Z()) != null) {
            int w = Z.w(p.b(b));
            this.i = w;
            if (w >= 0 && (ac = productDetailFragment.ac()) != null) {
                this.h = p.b(ac.getScrollFirstPosObservable().e());
                ac.getScrollFirstPosObservable().a(this);
            }
        }
        if (j.cp() && n.b(productDetailFragment)) {
            productDetailFragment.aj().j(this);
        }
    }

    public void c(boolean z) {
        if (j.bd()) {
            this.j = z;
        }
    }
}
