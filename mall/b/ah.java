package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    public static final int f17370a = ScreenUtil.dip2px(3.0f);
    public static final int b = ScreenUtil.dip2px(12.0f);
    public boolean c = false;
    public final List<e.a> d = new ArrayList();
    private Context i;
    private LayoutInflater j;

    public void h(Map<String, PriceInfo> map) {
        PriceInfo priceInfo;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d); i++) {
            e.a aVar = (e.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i);
            if (aVar != null && map.containsKey(aVar.d()) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, aVar.d())) != null) {
                aVar.f17598a = priceInfo.getPriceType();
                aVar.b = priceInfo.getPriceInfo();
                notifyItemChanged(i);
            }
        }
    }

    public void e(List<e.a> list) {
        if (list != null && !list.isEmpty()) {
            this.d.clear();
            this.d.addAll(list);
            notifyDataSetChanged();
        }
    }

    public RecyclerView.ItemDecoration f() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.ah.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    rect.set(ah.b, 0, 0, 0);
                } else if (childAdapterPosition == com.xunmeng.pinduoduo.aop_defensor.l.u(ah.this.d) - 1) {
                    rect.set(ah.f17370a, 0, ah.b, 0);
                } else {
                    rect.set(ah.f17370a, 0, 0, 0);
                }
            }
        };
    }

    public HashSet<String> g() {
        HashSet<String> hashSet = new HashSet<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d);
        while (V.hasNext()) {
            e.a aVar = (e.a) V.next();
            if (aVar != null) {
                hashSet.add(aVar.d());
            }
        }
        return hashSet;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.d);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.bk) {
            ((com.xunmeng.pinduoduo.mall.holder.bk) viewHolder).a((e.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i), i, this.c);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new com.xunmeng.pinduoduo.mall.holder.bk(this.j.inflate(R.layout.pdd_res_0x7f0c02df, viewGroup, false), this.i);
    }

    public ah(Context context) {
        this.i = context;
        this.j = LayoutInflater.from(context);
    }
}
