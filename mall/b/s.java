package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s extends bo {
    private Context f;
    private LayoutInflater g;
    private com.xunmeng.pinduoduo.mall.a.n h;
    private int j;
    private final List<GoodsCategoryEntity> i = new ArrayList();
    private List<com.xunmeng.pinduoduo.mall.holder.ar> k = new ArrayList();

    private void n(List<GoodsCategoryEntity> list) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (goodsCategoryEntity != null) {
                goodsCategoryEntity.setFirstLevelPosition(i);
                List<GoodsCategoryEntity> categoryList = goodsCategoryEntity.getCategoryList();
                if (categoryList != null) {
                    for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(categoryList); i2++) {
                        GoodsCategoryEntity goodsCategoryEntity2 = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(categoryList, i2);
                        if (goodsCategoryEntity2 != null) {
                            goodsCategoryEntity2.setFirstLevelPosition(i);
                            goodsCategoryEntity2.setSecondLevel(true);
                        }
                    }
                }
            }
        }
    }

    private void o() {
        List<GoodsCategoryEntity> categoryList;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i); i++) {
            GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
            if (goodsCategoryEntity != null && (categoryList = goodsCategoryEntity.getCategoryList()) != null) {
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(categoryList); i2++) {
                    GoodsCategoryEntity goodsCategoryEntity2 = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(categoryList, i2);
                    if (goodsCategoryEntity2 != null) {
                        goodsCategoryEntity2.setParentCategoryId(goodsCategoryEntity.getCategory_id());
                    }
                }
            }
        }
    }

    public int b(int i) {
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i); i2++) {
            GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i2);
            if (goodsCategoryEntity != null && goodsCategoryEntity.getFirstLevelPosition() == i) {
                return i2;
            }
        }
        return 0;
    }

    public GoodsCategoryEntity c(String str) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i); i++) {
            GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
            if (goodsCategoryEntity != null) {
                String category_id = goodsCategoryEntity.getCategory_id();
                if (!TextUtils.isEmpty(category_id) && com.xunmeng.pinduoduo.aop_defensor.l.R(category_id, str)) {
                    return goodsCategoryEntity;
                }
            }
        }
        return null;
    }

    private void l(List<GoodsCategoryEntity> list) {
        this.i.clear();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (goodsCategoryEntity != null && goodsCategoryEntity.getLevelFlag() == 3) {
                List<GoodsCategoryEntity> categoryList = goodsCategoryEntity.getCategoryList();
                if (categoryList != null) {
                    for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(categoryList); i2++) {
                        GoodsCategoryEntity goodsCategoryEntity2 = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(categoryList, i2);
                        if (goodsCategoryEntity2 != null) {
                            goodsCategoryEntity2.setRightTitle(true);
                        }
                    }
                    this.i.addAll(categoryList);
                }
            } else {
                this.i.add(goodsCategoryEntity);
            }
        }
    }

    private int m(int i) {
        GoodsCategoryEntity goodsCategoryEntity;
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) && (goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i)) != null) {
            return goodsCategoryEntity.getFirstLevelPosition();
        }
        return 0;
    }

    public void e() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.k);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.mall.holder.ar arVar = (com.xunmeng.pinduoduo.mall.holder.ar) V.next();
            if (arVar != null) {
                arVar.c();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.k);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.mall.holder.ar arVar = (com.xunmeng.pinduoduo.mall.holder.ar) V.next();
                if (arVar != null) {
                    arVar.b();
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V2.next());
                if (b >= 0 && b < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
                    arrayList.add(new com.xunmeng.pinduoduo.mall.q.c((GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, b)));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.ar) {
            ((com.xunmeng.pinduoduo.mall.holder.ar) viewHolder).a((GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        GoodsCategoryEntity goodsCategoryEntity;
        int i;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if ((trackable instanceof com.xunmeng.pinduoduo.mall.q.c) && (goodsCategoryEntity = (GoodsCategoryEntity) ((com.xunmeng.pinduoduo.mall.q.c) trackable).t) != null) {
                    EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.f).pageElSn(31223);
                    if (goodsCategoryEntity.isSecondLevel()) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    pageElSn.append("cat_level", i).impr().track();
                }
            }
        }
    }

    public s(Context context, com.xunmeng.pinduoduo.mall.a.n nVar) {
        this.f = context;
        this.g = LayoutInflater.from(context);
        this.h = nVar;
        double displayWidth = ScreenUtil.getDisplayWidth(context);
        Double.isNaN(displayWidth);
        this.j = ((int) (displayWidth * 0.76d)) - ScreenUtil.dip2px(6.0f);
    }

    public void a(List<GoodsCategoryEntity> list) {
        n(list);
        l(list);
        o();
        this.k.clear();
        notifyDataSetChanged();
    }

    public int d(LinearLayoutManager linearLayoutManager) {
        return Math.max(m(linearLayoutManager.findFirstVisibleItemPosition()), 0);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (getItemViewType(i) == 1) {
            com.xunmeng.pinduoduo.mall.holder.ar arVar = new com.xunmeng.pinduoduo.mall.holder.ar(this.f, this.j, this.g.inflate(R.layout.pdd_res_0x7f0c0346, viewGroup, false), this.g, this.h);
            this.k.add(arVar);
            return arVar;
        }
        return new EmptyHolder(this.g.inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 1;
    }
}
