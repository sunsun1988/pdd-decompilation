package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g extends RecyclerView.ViewHolder implements View.OnClickListener {
    private TextView b;
    private com.xunmeng.pinduoduo.app_favorite_mall.adapter.j c;
    private TextView d;
    private RecyclerView e;
    private String f;

    private g(View view) {
        super(view);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091c02);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f09196c);
        view.findViewById(R.id.pdd_res_0x7f091d03).setOnClickListener(this);
        this.e = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09145a);
        com.xunmeng.pinduoduo.app_favorite_mall.adapter.j jVar = new com.xunmeng.pinduoduo.app_favorite_mall.adapter.j();
        this.c = jVar;
        this.e.setAdapter(jVar);
        this.e.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        this.e.setFocusableInTouchMode(false);
        this.e.requestFocus();
        com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(view.getContext()).pageElSn(264158).impr().track();
    }

    public static g a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new g(layoutInflater.inflate(R.layout.pdd_res_0x7f0c020f, viewGroup, false));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && view.getId() == R.id.pdd_res_0x7f091d03) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.f, com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(264158).click().track());
        }
    }
}
