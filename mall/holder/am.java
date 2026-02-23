package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class am extends RecyclerView.ViewHolder {
    private TextView b;
    private int c;
    private int d;

    public void a(String str, boolean z, int i, View.OnClickListener onClickListener) {
        int i2;
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.width = i;
        this.itemView.setLayoutParams(layoutParams);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str);
        TextView textView = this.b;
        if (z) {
            i2 = this.c;
        } else {
            i2 = this.d;
        }
        textView.setTextColor(i2);
        this.itemView.setOnClickListener(onClickListener);
    }

    public am(View view) {
        super(view);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f09104e);
        this.c = view.getContext().getResources().getColor(R.color.pdd_res_0x7f06035f);
        this.d = view.getContext().getResources().getColor(R.color.pdd_res_0x7f060361);
    }
}
