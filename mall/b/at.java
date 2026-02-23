package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.mall.entity.MallDiscountActInfo;
import com.xunmeng.pinduoduo.mall.entity.MallFullbackActInfo;
import com.xunmeng.pinduoduo.mall.holder.cx;
import com.xunmeng.pinduoduo.mall.holder.de;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class at extends RecyclerView.Adapter {
    private LayoutInflater c;
    private Context d;
    private com.xunmeng.pinduoduo.mall.a.f e;
    private final List<Object> f = new ArrayList();
    private boolean g = false;
    private boolean h = false;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                return new EmptyHolder(this.c.inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
            }
            return new cx(this.c.inflate(R.layout.pdd_res_0x7f0c02f5, viewGroup, false), this.d, this.g);
        }
        return new de(this.d, this.c.inflate(R.layout.pdd_res_0x7f0c0301, viewGroup, false), this.g);
    }

    private void i(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        if (viewHolder instanceof de) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i);
            if (y instanceof MallFullbackActInfo) {
                ((de) viewHolder).c(y, z, this.h);
            }
        }
    }

    private void j(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        if (viewHolder instanceof cx) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i);
            if (y instanceof MallDiscountActInfo) {
                ((cx) viewHolder).c(y, z, this.h);
            }
        }
    }

    public void b(boolean z) {
        this.h = z;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i);
        if (y instanceof MallDiscountActInfo) {
            return 2;
        }
        if (y instanceof MallFullbackActInfo) {
            return 1;
        }
        return super.getItemViewType(i);
    }

    public at(Context context, com.xunmeng.pinduoduo.mall.a.f fVar) {
        this.d = context;
        this.c = LayoutInflater.from(context);
        this.e = fVar;
    }

    public void a(List<Object> list) {
        if (!list.isEmpty()) {
            this.f.clear();
            this.f.addAll(list);
            boolean z = true;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.f) != 1) {
                z = false;
            }
            this.g = z;
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int itemViewType = getItemViewType(i);
        if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(this.f) - 1) {
            z = true;
        } else {
            z = false;
        }
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                j(viewHolder, i, z);
                return;
            }
            return;
        }
        i(viewHolder, i, z);
    }
}
