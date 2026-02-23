package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.z.ab;
import com.xunmeng.pinduoduo.util.ItemFlex;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends com.xunmeng.pinduoduo.goods.holder.a.b {
    public static int e(com.xunmeng.pinduoduo.goods.model.m mVar) {
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar.c).h(m.f15723a).j(-1));
        if (b == 0) {
            return 16453632;
        }
        if (b != 1) {
            return -1;
        }
        return 16453633;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return ab.c();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        com.xunmeng.pinduoduo.goods.model.m n = n();
        if (n == null) {
            return null;
        }
        switch (e(n)) {
            case 16453632:
                com.xunmeng.pinduoduo.goods.dynamic.section.mall.b h = com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.h(layoutInflater, viewGroup);
                h.l = this;
                return h;
            case 16453633:
                ProductDetailFragment m = m();
                if (m == null) {
                    return null;
                }
                com.xunmeng.pinduoduo.goods.dynamic.section.r f = com.xunmeng.pinduoduo.goods.dynamic.section.r.f(layoutInflater, viewGroup, m);
                f.l = this;
                return f;
            default:
                return null;
        }
    }
}
