package com.xunmeng.pinduoduo.social.topic.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bi extends a {
    private TextView n;

    public static bi a(ViewGroup viewGroup) {
        return new bi(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05b8, viewGroup, false));
    }

    public void m(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, str);
    }

    private bi(View view) {
        super(view);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091beb);
    }
}
