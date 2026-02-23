package com.xunmeng.pinduoduo.favbase.l;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ViewHolder {
    private final ImageView c;

    public void b() {
        l.U(this.c, 0);
        this.c.startAnimation(AnimationUtils.loadAnimation(this.c.getContext(), R.anim.pdd_res_0x7f01002c));
    }

    public a(View view) {
        super(view);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090fcc);
    }

    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0257, viewGroup, false));
    }
}
