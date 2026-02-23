package com.xunmeng.pinduoduo.goods.bottom.section;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.RecommendGoodsListFinal;
import com.xunmeng.pinduoduo.goods.util.ag;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends h {
    private com.xunmeng.pinduoduo.goods.k.a.a d;
    private com.xunmeng.pinduoduo.goods.k.a e;
    private RecommendGoodsListFinal f;
    private final WeakReference<ProductDetailFragment> g;
    private com.xunmeng.pinduoduo.goods.k.b.a i;

    public void b(com.xunmeng.pinduoduo.goods.model.m mVar) {
        WeakReference<ProductDetailFragment> weakReference = this.g;
        if (weakReference != null && weakReference.get() != null) {
            com.xunmeng.pinduoduo.goods.k.b.a aVar = this.i;
            if (aVar != null && aVar.isShowing()) {
                this.i.dismiss();
            }
            com.xunmeng.pinduoduo.goods.model.a aVar2 = (com.xunmeng.pinduoduo.goods.model.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(g.f15697a).j(null);
            if (aVar2 != null && !aVar2.a()) {
                return;
            }
            com.xunmeng.pinduoduo.goods.k.a aj = mVar.aj();
            this.e = aj;
            this.i = aj.a(this.g.get().getContext(), this.d, this.f, mVar.u());
            GoodsViewModel fromContext = GoodsViewModel.fromContext(this.g.get().getContext());
            if (fromContext != null && this.d != null) {
                fromContext.getBottomNavigation().c(this.d.f15997a);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public boolean h(com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        if (this.i == null && com.xunmeng.pinduoduo.goods.util.j.bu()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void m(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        com.xunmeng.pinduoduo.goods.k.a.a aVar = (com.xunmeng.pinduoduo.goods.k.a.a) bVar.getSectionData(com.xunmeng.pinduoduo.goods.k.a.a.class);
        this.d = aVar;
        if (aVar != null) {
            aVar.c = "drop_activity";
            a(mVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void q() {
        com.xunmeng.pinduoduo.goods.k.b.a aVar = this.i;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    public e(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
        this.g = new WeakReference<>(productDetailFragment);
    }

    public void a(final com.xunmeng.pinduoduo.goods.model.m mVar) {
        WeakReference<ProductDetailFragment> weakReference;
        GoodsResponse d = mVar.d();
        if (d != null && (weakReference = this.g) != null && weakReference.get() != null) {
            String m = com.xunmeng.pinduoduo.goods.d.a.m(d.getGoods_id(), com.xunmeng.pinduoduo.goods.d.a.c(), 1, "goods_detail", com.xunmeng.pinduoduo.goods.util.m.b(), ag.C(mVar), d.getMall_sn(), this.g.get().getReferPageContext(), 0, null);
            HashMap hashMap = new HashMap(4);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "biz_scene", "drop_activity");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "noAd", "true");
            com.xunmeng.pinduoduo.goods.util.p.e(this.g.get().requestTag(), m + "&" + ag.D(hashMap), new ICommonCallBack(this, mVar) { // from class: com.xunmeng.pinduoduo.goods.bottom.section.f

                /* renamed from: a  reason: collision with root package name */
                private final e f15696a;
                private final com.xunmeng.pinduoduo.goods.model.m b;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    this.f15696a.c(this.b, i, (RecommendGoodsListFinal) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15696a = this;
                    this.b = mVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(com.xunmeng.pinduoduo.goods.model.m mVar, int i, RecommendGoodsListFinal recommendGoodsListFinal) {
        if (i == 60000) {
            Logger.logI("DropActivityBottomSection", "onResponseError, code = " + i, "0");
            return;
        }
        this.f = recommendGoodsListFinal;
        b(mVar);
    }
}
