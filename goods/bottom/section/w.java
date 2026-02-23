package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomSection;
import com.xunmeng.pinduoduo.goods.entity.DirectConfirmGroupTip;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class w extends c {
    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a, com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void m(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        GoodsViewModel ac;
        super.m(mVar, bVar);
        BottomSection f = com.xunmeng.pinduoduo.goods.util.ab.f(mVar);
        if (f == null) {
            r(8);
            return;
        }
        DirectConfirmGroupTip directConfirmGroupTip = f.getDirectConfirmGroupTip();
        if (directConfirmGroupTip == null) {
            r(8);
            return;
        }
        String tip = directConfirmGroupTip.getTip();
        if (!TextUtils.isEmpty(tip)) {
            com.xunmeng.pinduoduo.goods.utils.b.r(this.b, tip);
        }
        if (bVar.f15832a == null && (ac = this.y.ac()) != null) {
            ac.postDelayed(com.xunmeng.pinduoduo.goods.util.m.i(), new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.bottom.section.x

                /* renamed from: a  reason: collision with root package name */
                private final w f15700a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15700a.s();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15700a = this;
                }
            });
        }
    }

    public w(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }
}
