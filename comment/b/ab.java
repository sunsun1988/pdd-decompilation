package com.xunmeng.pinduoduo.comment.b;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ab extends RecyclerView.ViewHolder {
    private ab(View view, Pair<Integer, Integer> pair) {
        super(view);
        int b = (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.first) - com.xunmeng.pinduoduo.comment.a.f.f13375a) / 3;
        GridLayoutManager.b bVar = new GridLayoutManager.b(-2, -2);
        bVar.width = b;
        bVar.height = b;
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913fe);
        if (relativeLayout != null) {
            relativeLayout.setLayoutParams(bVar);
        }
    }

    public static ab a(ViewGroup viewGroup, LayoutInflater layoutInflater, Pair<Integer, Integer> pair) {
        return new ab(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01b7, viewGroup, false), pair);
    }
}
