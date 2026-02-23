package com.xunmeng.pinduoduo.review.f;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends RecyclerView.ViewHolder {
    private TextView c;

    public void a(long j) {
        if (j > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, ImString.format(R.string.app_review_illegal_comments, String.valueOf(j)));
            this.c.setVisibility(0);
            return;
        }
        this.c.setVisibility(8);
    }

    private i(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0905a4);
    }

    public static i b(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new i(layoutInflater.inflate(R.layout.pdd_res_0x7f0c043d, viewGroup, false));
    }
}
