package com.xunmeng.pinduoduo.goods.bottom.section;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.bottom.a.c;
import com.xunmeng.pinduoduo.goods.util.ay;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends h implements c.a {

    /* renamed from: a  reason: collision with root package name */
    protected Context f15692a;
    private com.xunmeng.pinduoduo.goods.bottom.a.c b;
    protected View c;
    protected com.xunmeng.pinduoduo.goods.model.m d;
    protected com.xunmeng.pinduoduo.goods.entity.section.a.b e;
    protected boolean f;
    protected boolean g;

    protected abstract View k(LayoutInflater layoutInflater, ViewGroup viewGroup);

    protected abstract void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar);

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public boolean h(com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        com.xunmeng.pinduoduo.goods.entity.section.a.a aVar = bVar.f15832a;
        if (aVar == null) {
            i(false);
            return true;
        }
        i(aVar.i(1));
        if (com.xunmeng.pinduoduo.goods.util.j.bd() && aVar.i(1) && this.f && this.g && this.b != null) {
            if (!com.xunmeng.pinduoduo.goods.util.j.cp()) {
                this.b.b = null;
            }
            this.b.c(true);
            return false;
        }
        int i = aVar.f15831a;
        if (i != 2) {
            if (i != 3) {
                if (i != 5) {
                    if (i != 6) {
                        return true;
                    }
                    com.xunmeng.pinduoduo.goods.bottom.c aj = this.y.aj();
                    boolean z = !aj.m(bVar.getSectionId());
                    if (!aj.z() || !com.xunmeng.pinduoduo.goods.bottom.a.a.b(this.y) || !z) {
                        return false;
                    }
                    return true;
                }
            } else {
                com.xunmeng.pinduoduo.goods.bottom.c aj2 = this.y.aj();
                if (aj2.m(bVar.getSectionId()) && (aj2.f() != 0 || aj2.l(bVar.getSectionId()))) {
                    return false;
                }
                return true;
            }
        }
        return com.xunmeng.pinduoduo.goods.bottom.a.a.b(this.y);
    }

    protected void i(boolean z) {
        this.f = z;
        if (z) {
            t().f15686a = false;
            t().b = this;
            this.g = t().d();
            return;
        }
        com.xunmeng.pinduoduo.goods.bottom.a.c cVar = this.b;
        if (cVar != null) {
            cVar.f15686a = true;
            this.b.b = null;
            this.g = this.b.d();
            return;
        }
        this.g = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(View view) {
        ay.q(view, com.xunmeng.pinduoduo.goods.utils.a.ae);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void m(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        int i;
        this.d = mVar;
        this.e = bVar;
        if (com.xunmeng.pinduoduo.goods.util.j.cp()) {
            com.xunmeng.pinduoduo.goods.entity.section.a.a aVar = bVar.f15832a;
            if (aVar == null) {
                i = 0;
            } else {
                i = aVar.g;
            }
            if (i != 0) {
                ay.q(this.c, com.xunmeng.pinduoduo.goods.utils.a.ae + ScreenUtil.dip2px(i));
            }
        }
        if (this.f && this.g) {
            r(8);
            return;
        }
        n(mVar, bVar);
        o(bVar);
    }

    protected void o(final com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        GoodsViewModel ac;
        final com.xunmeng.pinduoduo.goods.entity.section.a.a aVar = bVar.f15832a;
        if (aVar != null && aVar.j(4) && (ac = this.y.ac()) != null) {
            ac.postDelayed(aVar.c, new Runnable(this, bVar, aVar) { // from class: com.xunmeng.pinduoduo.goods.bottom.section.b

                /* renamed from: a  reason: collision with root package name */
                private final a f15694a;
                private final com.xunmeng.pinduoduo.goods.entity.section.a.b b;
                private final com.xunmeng.pinduoduo.goods.entity.section.a.a c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15694a.v(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15694a = this;
                    this.b = bVar;
                    this.c = aVar;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public boolean p(com.xunmeng.pinduoduo.goods.entity.section.a.b bVar, int i) {
        com.xunmeng.pinduoduo.goods.entity.section.a.a aVar = bVar.f15832a;
        if (aVar == null) {
            if (i == 0) {
                return false;
            }
            return true;
        } else if ((i == 1 && aVar.l(1)) || i == 0) {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void q() {
        com.xunmeng.pinduoduo.goods.bottom.a.c cVar = this.b;
        if (cVar != null) {
            cVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void r(int i) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.c, i);
        this.y.aj().x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void s() {
        this.y.aj().r();
    }

    public com.xunmeng.pinduoduo.goods.bottom.a.c t() {
        if (this.b == null) {
            this.b = new com.xunmeng.pinduoduo.goods.bottom.a.c(this.y, "group_section");
        }
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public View j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.f15692a = viewGroup.getContext();
        View k = k(layoutInflater, viewGroup);
        l(k);
        this.c = k;
        return k;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.a.c.a
    public void u(boolean z) {
        boolean z2;
        View view;
        View view2;
        if (com.xunmeng.pinduoduo.goods.util.j.cp()) {
            boolean z3 = true;
            if (!z && ((view2 = this.c) == null || view2.getParent() == null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && (!z || (view = this.c) == null || view.getParent() == null)) {
                z3 = false;
            }
            if (z3 && com.xunmeng.pinduoduo.goods.util.n.b(this.y) && this.y.aj().e(this.y.z())) {
                com.xunmeng.pinduoduo.goods.bottom.a.c cVar = this.b;
                if (cVar != null) {
                    cVar.e();
                    return;
                }
                return;
            }
            View view3 = this.c;
            if (view3 == null || view3.getParent() == null) {
                return;
            }
        }
        if (this.g != z) {
            this.g = z;
            if (z) {
                r(8);
                return;
            }
            com.xunmeng.pinduoduo.goods.model.m mVar = this.d;
            com.xunmeng.pinduoduo.goods.entity.section.a.b bVar = this.e;
            if (mVar != null && bVar != null) {
                r(0);
                n(mVar, bVar);
                o(bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(com.xunmeng.pinduoduo.goods.entity.section.a.b bVar, com.xunmeng.pinduoduo.goods.entity.section.a.a aVar) {
        s();
        if (!com.xunmeng.pinduoduo.util.x.c(this.y)) {
            return;
        }
        this.y.aj().k(bVar.getSectionId());
        if (com.xunmeng.pinduoduo.goods.util.j.bd() && aVar != null && aVar.f) {
            this.y.aj().d(this.y.z());
        }
    }

    public a(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }
}
