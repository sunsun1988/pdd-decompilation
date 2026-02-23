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
public class ae extends RecyclerView.ViewHolder {
    private final TextView c;

    private ae(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f09192e);
    }

    public static ae a(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new ae(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0441, viewGroup, false));
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            this.c.setVisibility(8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
        this.c.setVisibility(0);
    }
}
