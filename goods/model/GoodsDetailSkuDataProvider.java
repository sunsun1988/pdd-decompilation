package com.xunmeng.pinduoduo.goods.model;

import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsDetailSkuDataProvider implements ISkuDataProvider {
    private WeakReference<ProductDetailFragment> fragmentWeakReference;
    public int key = -1;
    private final z hasLocalGroupProvider = new z(this) { // from class: com.xunmeng.pinduoduo.goods.model.f

        /* renamed from: a  reason: collision with root package name */
        private final GoodsDetailSkuDataProvider f16063a;

        @Override // com.xunmeng.pinduoduo.goods.model.z
        public int getHasLocalGroup() {
            return this.f16063a.lambda$new$0$GoodsDetailSkuDataProvider();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16063a = this;
        }
    };

    public static boolean isBuySupport(aa aaVar) {
        GoodsResponse goodsResponse;
        if (aaVar != null) {
            goodsResponse = aaVar.d();
        } else {
            goodsResponse = null;
        }
        if (goodsResponse == null || !aaVar.e()) {
            return false;
        }
        GoodsControl v = com.xunmeng.pinduoduo.goods.util.ab.v(aaVar);
        if (v != null && v.getHideOtherBuyEntry() == 1) {
            return false;
        }
        if (goodsResponse.getEvent_type() == 2 && goodsResponse.getGroupNumFull() == 1) {
            return false;
        }
        return true;
    }

    public ProductDetailFragment getFragmentWeakReference() {
        return this.fragmentWeakReference.get();
    }

    public GoodsDetailSkuDataProvider(ProductDetailFragment productDetailFragment) {
        this.fragmentWeakReference = new WeakReference<>(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public boolean buySupport() {
        return isBuySupport(getGoodsModel());
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public aa getGoodsModel() {
        ProductDetailFragment fragmentWeakReference = getFragmentWeakReference();
        if (fragmentWeakReference != null) {
            return fragmentWeakReference.z();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public com.xunmeng.pinduoduo.interfaces.c getGroupOrderIdProvider() {
        ProductDetailFragment fragmentWeakReference = getFragmentWeakReference();
        if (fragmentWeakReference != null) {
            return fragmentWeakReference.X();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int lambda$new$0$GoodsDetailSkuDataProvider() {
        ProductDetailFragment fragmentWeakReference = getFragmentWeakReference();
        if (fragmentWeakReference != null) {
            return fragmentWeakReference.getHasLocalGroup();
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public z getHasLocalGroupProvider() {
        return this.hasLocalGroupProvider;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public com.xunmeng.pinduoduo.interfaces.s[] getLisbonEvents() {
        return null;
    }
}
