package com.xunmeng.pinduoduo.classification.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.classification.e.m;
import com.xunmeng.pinduoduo.classification.entity.ThreeLevelClassification;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends a<ThreeLevelClassification, m> {
    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: o */
    public m k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return m.a(layoutInflater, viewGroup, this.n);
    }

    @Override // com.xunmeng.pinduoduo.classification.a.a, com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: p */
    public void onBindViewHolder(m mVar, int i) {
        ThreeLevelClassification threeLevelClassification = (ThreeLevelClassification) f(i);
        if (threeLevelClassification != null) {
            threeLevelClassification.setChildIdx(i);
        }
        mVar.itemView.setTag(f(i));
        mVar.itemView.setOnClickListener(this.n);
        mVar.bindData((ThreeLevelClassification) f(i));
    }

    public f(Context context, View.OnClickListener onClickListener) {
        super(context, onClickListener);
    }
}
