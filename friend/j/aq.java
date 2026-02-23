package com.xunmeng.pinduoduo.friend.j;

import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aq extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public TextView f15478a;
    private ConstraintLayout c;
    private TextView d;

    public static aq b(ViewGroup viewGroup, com.xunmeng.pinduoduo.friend.listener.b bVar) {
        return new aq(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0265, viewGroup, false), bVar);
    }

    private aq(View view, final com.xunmeng.pinduoduo.friend.listener.b bVar) {
        super(view);
        this.c = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904cf);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f090a07);
        this.f15478a = (TextView) view.findViewById(R.id.tv_title);
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.friend.j.aq.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                bVar.a();
            }
        });
    }
}
