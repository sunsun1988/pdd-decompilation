package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomSection;
import com.xunmeng.pinduoduo.goods.entity.PrescriptionTip;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y extends c {
    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a, com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void m(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        super.m(mVar, bVar);
        BottomSection f = com.xunmeng.pinduoduo.goods.util.ab.f(mVar);
        if (f == null) {
            r(8);
            return;
        }
        PrescriptionTip prescriptionTip = f.getPrescriptionTip();
        if (prescriptionTip == null) {
            r(8);
            return;
        }
        String tip = prescriptionTip.getTip();
        if (!TextUtils.isEmpty(tip)) {
            com.xunmeng.pinduoduo.goods.utils.b.r(this.b, tip);
        }
    }

    public y(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }
}
