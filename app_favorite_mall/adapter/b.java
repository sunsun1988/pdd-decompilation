package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends i {
    private Context b;
    private LayoutInflater c;
    private FavoriteMallInfo e;
    private String f;
    private List<FavoriteMallInfo.Goods> d = new ArrayList();
    private boolean g = false;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                return com.xunmeng.pinduoduo.app_favorite_mall.c.y.e(this.c, viewGroup);
            }
            return new com.xunmeng.pinduoduo.app_favorite_mall.c.x(this.c.inflate(R.layout.pdd_res_0x7f0c0221, viewGroup, false));
        }
        return com.xunmeng.pinduoduo.app_favorite_mall.c.a.d.a(this.c, viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.adapter.i
    public void a(FavoriteMallInfo favoriteMallInfo, String str) {
        if (favoriteMallInfo != null) {
            this.g = com.xunmeng.pinduoduo.aop_defensor.l.R("19", favoriteMallInfo.getViewElementType());
            this.e = favoriteMallInfo;
            this.d.clear();
            List<FavoriteMallInfo.Goods> goodsList = favoriteMallInfo.getGoodsList();
            if (!this.g) {
                h(goodsList);
            }
            this.d.addAll(goodsList);
        }
        this.f = str;
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (this.g || list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.p((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, b), b, this.f).c(this.b).b(2099522).d(this.e));
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(this.d), 2);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.g) {
            return 2;
        }
        com.xunmeng.pinduoduo.app_favorite_mall.entity.t promotionInfo = ((FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).getPromotionInfo();
        if (promotionInfo == null) {
            return 0;
        }
        return promotionInfo.b();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.x) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.x) viewHolder).b(this.e, (FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i), i);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.y) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.y) viewHolder).b(this.e, (FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i), i);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.a.d) {
            ((com.xunmeng.pinduoduo.app_favorite_mall.c.a.d) viewHolder).b(this.e, (FavoriteMallInfo.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i), i);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable != null) {
                trackable.track();
            }
        }
    }

    public b(Context context) {
        this.b = context;
        this.c = LayoutInflater.from(context);
    }

    private void h(Collection<FavoriteMallInfo.Goods> collection) {
        Iterator<FavoriteMallInfo.Goods> it = collection.iterator();
        while (it.hasNext()) {
            FavoriteMallInfo.Goods next = it.next();
            if (next == null || next.getPromotionInfo() == null) {
                it.remove();
            }
        }
    }
}
