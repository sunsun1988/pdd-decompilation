package com.xunmeng.pinduoduo.search.recharge.internal;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.search.recharge.internal.RechargeInfoResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends RecyclerView.Adapter {
    private WeakReference<Fragment> b;
    private List<RechargeInfoResponse.RechargeInfo> c = new ArrayList();
    private boolean d;
    private boolean e;
    private String f;
    private RechargeInfoResponse.SearchRechargeBanner g;
    private LayoutInflater h;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 9) {
            return new e(this.h.inflate(R.layout.pdd_res_0x7f0c04c6, viewGroup, false));
        }
        return new g(this.h.inflate(R.layout.pdd_res_0x7f0c04c8, viewGroup, false));
    }

    public void a(List<RechargeInfoResponse.RechargeInfo> list, RechargeInfoResponse.SearchRechargeBanner searchRechargeBanner, String str, Fragment fragment, boolean z) {
        this.c = list;
        this.g = searchRechargeBanner;
        this.f = str;
        this.b = new WeakReference<>(fragment);
        this.e = z;
        List<RechargeInfoResponse.RechargeInfo> list2 = this.c;
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
            this.d = false;
        } else {
            this.d = true;
            this.c = m.a();
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RechargeInfoResponse.RechargeInfo> list = this.c;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list) + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        List<RechargeInfoResponse.RechargeInfo> list = this.c;
        if (list != null && i == com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return 9;
        }
        return super.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof e) {
            ((e) viewHolder).a(this.g, false, this.f, this.e);
            viewHolder.itemView.setTag(this.g);
            return;
        }
        List<RechargeInfoResponse.RechargeInfo> list = this.c;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > i) {
            ((g) viewHolder).b((RechargeInfoResponse.RechargeInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i), this.d, this.f, this.b.get(), this.e);
        }
    }

    public f(Context context) {
        this.h = LayoutInflater.from(context);
    }
}
