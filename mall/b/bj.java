package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallRecommendMallInfo;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bj extends RecyclerView.Adapter<com.xunmeng.pinduoduo.mall.holder.ae> {
    private Context e;
    private final List<MallRecommendMallInfo.RecommendMallInfo> f = new ArrayList();
    private int g = 0;

    public void a(List<MallRecommendMallInfo.RecommendMallInfo> list, int i) {
        this.f.clear();
        this.f.addAll(list);
        this.g = (i - ScreenUtil.dip2px(18.0f)) / 2;
        notifyDataSetChanged();
    }

    public RecyclerView.ItemDecoration b() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.bj.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                int dip2px = ScreenUtil.dip2px(2.0f);
                if (childAdapterPosition != 0) {
                    if (childAdapterPosition != 1) {
                        if (childAdapterPosition != 2) {
                            if (childAdapterPosition == 3) {
                                rect.set(dip2px, dip2px, 0, 0);
                                return;
                            }
                            return;
                        }
                        rect.set(0, dip2px, dip2px, 0);
                        return;
                    }
                    rect.set(dip2px, 0, 0, dip2px);
                    return;
                }
                rect.set(0, 0, dip2px, dip2px);
            }
        };
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public com.xunmeng.pinduoduo.mall.holder.ae onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new com.xunmeng.pinduoduo.mall.holder.ae(LayoutInflater.from(this.e).inflate(R.layout.pdd_res_0x7f0c0338, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public void onBindViewHolder(com.xunmeng.pinduoduo.mall.holder.ae aeVar, int i) {
        aeVar.a((MallRecommendMallInfo.RecommendMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i), this.g);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }

    public bj(Context context) {
        this.e = context;
    }
}
