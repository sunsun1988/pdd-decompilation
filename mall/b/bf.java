package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bf extends bo {
    private Context c;
    private com.xunmeng.pinduoduo.mall.a.f e;
    private com.xunmeng.pinduoduo.mall.a.n f;
    private final List<GoodsCategoryEntity> d = new ArrayList();
    private List<com.xunmeng.pinduoduo.mall.holder.bi> g = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends Trackable<GoodsCategoryEntity> {

        /* renamed from: a  reason: collision with root package name */
        public int f17399a;

        public a(GoodsCategoryEntity goodsCategoryEntity, int i) {
            super(goodsCategoryEntity);
            this.f17399a = i;
        }

        @Override // com.xunmeng.pinduoduo.util.impr.Trackable
        public String toString() {
            return "category_id=" + ((GoodsCategoryEntity) this.t).getCategory_id() + "; name=" + ((GoodsCategoryEntity) this.t).getName();
        }
    }

    private void h(List<GoodsCategoryEntity> list) {
        List<GoodsCategoryEntity> categoryList;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (goodsCategoryEntity != null && (categoryList = goodsCategoryEntity.getCategoryList()) != null && !categoryList.isEmpty()) {
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(categoryList); i2++) {
                    GoodsCategoryEntity goodsCategoryEntity2 = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(categoryList, i2);
                    if (goodsCategoryEntity2 != null) {
                        goodsCategoryEntity2.setSubCategory(true);
                        goodsCategoryEntity2.setParentCategoryId(goodsCategoryEntity.getCategory_id());
                    }
                }
            }
        }
    }

    public void a(List<GoodsCategoryEntity> list) {
        this.g.clear();
        this.d.clear();
        this.d.addAll(list);
        h(this.d);
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (b >= 0 && b < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d)) {
                    arrayList.add(new a((GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, b), b));
                    com.xunmeng.pinduoduo.mall.a.f fVar = this.e;
                    if (fVar != null) {
                        if (b > 10) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fVar.l(z);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.d);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((com.xunmeng.pinduoduo.mall.holder.bi) viewHolder).a((GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i), com.pushsdk.a.d, this.f);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(this.c).inflate(R.layout.pdd_res_0x7f0c02de, (ViewGroup) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(4.0f));
        inflate.setBackgroundDrawable(gradientDrawable);
        com.xunmeng.pinduoduo.mall.holder.bi biVar = new com.xunmeng.pinduoduo.mall.holder.bi(inflate);
        this.g.add(biVar);
        return biVar;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.mall.holder.bi biVar = (com.xunmeng.pinduoduo.mall.holder.bi) V.next();
                if (biVar != null) {
                    biVar.b();
                }
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                Trackable trackable = (Trackable) V2.next();
                if (trackable instanceof a) {
                    a aVar = (a) trackable;
                    NewEventTrackerUtils.with(this.c).pageElSn(31222).append("cate_id", ((GoodsCategoryEntity) aVar.t).getCategory_id()).append("mall_idx", aVar.f17399a).impr().track();
                }
            }
        }
    }

    public bf(Context context, com.xunmeng.pinduoduo.mall.a.n nVar, com.xunmeng.pinduoduo.mall.a.f fVar) {
        this.c = context;
        this.f = nVar;
        this.e = fVar;
    }

    public GoodsCategoryEntity b(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d); i++) {
                GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i);
                if (goodsCategoryEntity != null) {
                    String category_id = goodsCategoryEntity.getCategory_id();
                    if (!TextUtils.isEmpty(category_id) && com.xunmeng.pinduoduo.aop_defensor.l.R(category_id, str)) {
                        return goodsCategoryEntity;
                    }
                }
            }
            return null;
        }
        return null;
    }
}
