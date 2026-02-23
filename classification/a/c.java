package com.xunmeng.pinduoduo.classification.a;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.classification.e.k;
import com.xunmeng.pinduoduo.classification.entity.BrandEntity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends com.xunmeng.pinduoduo.classification.a.a<BrandEntity, k> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ItemDecoration {
        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            RecyclerView.ViewHolder findContainingViewHolder = recyclerView.findContainingViewHolder(view);
            if (findContainingViewHolder != null && findContainingViewHolder.getAdapterPosition() >= 3) {
                rect.top = com.xunmeng.pinduoduo.classification.b.a.p * 2;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: o */
    public k k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return k.a(layoutInflater, viewGroup, this.n);
    }

    public c(Context context, View.OnClickListener onClickListener) {
        super(context, onClickListener);
    }
}
