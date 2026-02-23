package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class an extends RecyclerView.ViewHolder {
    private TextView b;
    private ImageView c;
    private int d;
    private int e;

    public void a(String str, int i, String str2, View.OnClickListener onClickListener) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.width = i;
        this.itemView.setLayoutParams(layoutParams);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str);
        this.itemView.setOnClickListener(onClickListener);
        f(str2);
    }

    public an(View view) {
        super(view);
        this.b = (TextView) view.findViewById(R.id.title);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f091038);
        this.d = view.getContext().getResources().getColor(R.color.pdd_res_0x7f06035f);
        this.e = view.getContext().getResources().getColor(R.color.pdd_res_0x7f060361);
    }

    private void f(String str) {
        char c = 0;
        if (!TextUtils.isEmpty(str)) {
            char c2 = 65535;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            if (i != -1468263350) {
                if (i == 106934601 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "price")) {
                    c2 = 1;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "_price")) {
                c2 = 0;
            }
            if (c2 != 0) {
                if (c2 == 1) {
                    c = 2;
                }
            } else {
                c = 1;
            }
        }
        if (c != 0) {
            if (c != 1) {
                if (c == 2) {
                    this.b.setTextColor(this.d);
                    this.c.setImageResource(R.drawable.pdd_res_0x7f070297);
                    return;
                }
                return;
            }
            this.b.setTextColor(this.d);
            this.c.setImageResource(R.drawable.pdd_res_0x7f070298);
            return;
        }
        this.b.setTextColor(this.e);
        this.c.setImageResource(R.drawable.pdd_res_0x7f070299);
    }
}
