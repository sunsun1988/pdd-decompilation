package com.xunmeng.pinduoduo.mall.j;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.c.r;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends RecyclerView.Adapter<d> {
    private final List<MallTabInfoInner> d = new ArrayList();
    private final MallFragment e;
    private MallTabInfo f;
    private int g;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void onBindViewHolder(d dVar, int i) {
        dVar.a(this.f, (MallTabInfoInner) r.a(this.d, i), i, this.g);
    }

    public void c(MallTabInfo mallTabInfo, int i) {
        List<MallTabInfoInner> list;
        this.f = mallTabInfo;
        this.g = i;
        if (mallTabInfo != null && (list = mallTabInfo.foldTabList) != null) {
            this.d.clear();
            this.d.addAll(list);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.d);
    }

    public c(MallFragment mallFragment) {
        this.e = mallFragment;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: a */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0322, viewGroup, false), this.e);
    }
}
