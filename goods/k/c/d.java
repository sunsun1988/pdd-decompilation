package com.xunmeng.pinduoduo.goods.k.c;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends RecyclerView.ViewHolder {
    private TextView b;

    public void a(String str) {
        l.O(this.b, str);
    }

    public d(View view) {
        super(view);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091941);
    }
}
