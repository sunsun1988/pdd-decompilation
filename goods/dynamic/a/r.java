package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.dynamic.section.aj;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends com.xunmeng.pinduoduo.goods.holder.a.b {
    private static View e(Context context) {
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, com.xunmeng.android_ui.a.a.j));
        view.setBackgroundColor(-723724);
        return view;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new aj(e(viewGroup.getContext()));
    }
}
