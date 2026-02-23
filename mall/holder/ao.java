package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ao extends RecyclerView.Adapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static final int f17656a = ScreenUtil.dip2px(15.0f);
    private Context d;
    private LayoutInflater e;
    private final List<GoodsCategoryEntity> f = new ArrayList();
    private com.xunmeng.pinduoduo.mall.a.n g;
    private int h;

    private void i(ap apVar, int i) {
        apVar.a((GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i));
    }

    public void b(GoodsCategoryEntity goodsCategoryEntity) {
        this.f.clear();
        List<GoodsCategoryEntity> categoryList = goodsCategoryEntity.getCategoryList();
        if (categoryList != null && !categoryList.isEmpty()) {
            this.f.addAll(categoryList);
        } else {
            this.f.add(goodsCategoryEntity);
        }
        notifyDataSetChanged();
    }

    public RecyclerView.ItemDecoration c() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.holder.ao.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                super.getItemOffsets(rect, view, recyclerView, state);
                if (recyclerView.getChildAdapterPosition(view) < 0) {
                    return;
                }
                rect.set(ao.f17656a, 0, ao.f17656a, ao.f17656a);
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        GoodsCategoryEntity goodsCategoryEntity;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (b < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f) && (goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, b)) != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.mall.r.h(goodsCategoryEntity));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof ap) {
            i((ap) viewHolder, i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ap(this.d, this.h, this.e.inflate(R.layout.pdd_res_0x7f0c0345, viewGroup, false), this.g);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof com.xunmeng.pinduoduo.mall.r.h) {
                ((com.xunmeng.pinduoduo.mall.r.h) trackable).a(this.d);
            }
        }
    }

    public ao(Context context, int i, LayoutInflater layoutInflater, com.xunmeng.pinduoduo.mall.a.n nVar) {
        this.d = context;
        this.e = layoutInflater;
        this.g = nVar;
        this.h = i;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
