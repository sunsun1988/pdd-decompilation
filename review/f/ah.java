package com.xunmeng.pinduoduo.review.f;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah extends RecyclerView.ViewHolder {
    private TextView c;

    private ah(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.c = textView;
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, textView);
    }

    public static ah b(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new ah(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0444, viewGroup, false));
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
    }
}
