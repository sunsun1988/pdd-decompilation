package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PropertyItem;
import com.xunmeng.pinduoduo.goods.entity.SkuProperty;
import com.xunmeng.pinduoduo.goods.util.ag;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends n.a<com.xunmeng.pinduoduo.goods.model.m> implements l {
    public static i a() {
        return new i();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<com.xunmeng.pinduoduo.goods.model.m> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new i(mVar, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        List<PropertyItem> list;
        List<SkuProperty> list2;
        SkuProperty skuProperty;
        List<PropertyItem> propertyItems;
        if (this.t != 0 && com.xunmeng.pinduoduo.util.x.a(context)) {
            GoodsResponse a2 = com.xunmeng.pinduoduo.goods.util.ab.a((com.xunmeng.pinduoduo.goods.model.aa) this.t);
            String str = null;
            if (a2 != null) {
                list = a2.getGoodsProperty();
                list2 = a2.getSkuProperty();
            } else {
                list = null;
                list2 = null;
            }
            if ((list2 != null && !list2.isEmpty()) || (list != null && !list.isEmpty())) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(941225).o().p();
                int i = 0;
                if (list != null && !list.isEmpty()) {
                    i = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
                }
                if (list2 != null && !list2.isEmpty() && i < com.xunmeng.pinduoduo.goods.b.q.f15676a) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V.hasNext() && ((skuProperty = (SkuProperty) V.next()) == null || (propertyItems = skuProperty.getPropertyItems()) == null || propertyItems.isEmpty() || (i = i + com.xunmeng.pinduoduo.aop_defensor.l.u(propertyItems)) < com.xunmeng.pinduoduo.goods.b.q.f15676a)) {
                    }
                }
                if (i >= com.xunmeng.pinduoduo.goods.b.q.f15676a) {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(4936016).o().p();
                }
            }
            if (a2 != null) {
                str = a2.getGoods_desc();
            }
            if (ag.r((com.xunmeng.pinduoduo.goods.model.aa) this.t) == 2 && !TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(4936001).o().p();
            }
        }
    }

    private i() {
    }

    public i(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        super(mVar, str);
    }
}
