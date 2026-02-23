package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.holder.MergeChildHistoryViewSelectedStyle;
import com.xunmeng.pinduoduo.goods.holder.MergeGroupViewHolder;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends com.xunmeng.pinduoduo.goods.holder.a.b {
    public static com.android.efix.a e;

    public static boolean f(com.xunmeng.pinduoduo.goods.model.m mVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar}, null, e, true, 7223);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.goods.util.j.cr() && MergeGroupViewHolder.checkValid(mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder a(int i, ViewGroup viewGroup, LayoutInflater layoutInflater, Map<Object, RecyclerView.ViewHolder> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), viewGroup, layoutInflater, map}, this, e, false, 7229);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (viewGroup == null || layoutInflater == null || map == null) {
            return null;
        }
        MergeChildHistoryViewSelectedStyle mergeChildHistoryViewSelectedStyle = new MergeChildHistoryViewSelectedStyle(viewGroup, layoutInflater);
        if (mergeChildHistoryViewSelectedStyle.getItemView() == null) {
            return null;
        }
        a aVar = new a(mergeChildHistoryViewSelectedStyle.getItemView(), mergeChildHistoryViewSelectedStyle);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "GroupSelectedSkuBinder", aVar);
        return aVar;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ViewHolder implements com.xunmeng.pinduoduo.goods.holder.c {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15722a;
        private final MergeChildHistoryViewSelectedStyle b;

        @Override // com.xunmeng.pinduoduo.goods.holder.c
        public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
            if (com.android.efix.d.c(new Object[]{mVar, productDetailFragment}, this, f15722a, false, 7225).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.goods.holder.d.b(this, mVar, productDetailFragment);
        }

        @Override // com.xunmeng.pinduoduo.goods.holder.c
        public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
            if (com.android.efix.d.c(new Object[]{mVar, productDetailFragment, new Integer(i)}, this, f15722a, false, 7219).f1422a || mVar == null) {
                return;
            }
            this.b.bindSkuData(mVar.ao(16450896), mVar);
        }

        @Override // com.xunmeng.pinduoduo.goods.holder.c
        public void setItemFlex(ItemFlex itemFlex) {
            if (com.android.efix.d.c(new Object[]{itemFlex}, this, f15722a, false, 7233).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.goods.holder.d.c(this, itemFlex);
        }

        public a(View view, MergeChildHistoryViewSelectedStyle mergeChildHistoryViewSelectedStyle) {
            super(view);
            this.b = mergeChildHistoryViewSelectedStyle;
        }
    }
}
