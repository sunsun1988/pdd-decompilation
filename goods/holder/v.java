package com.xunmeng.pinduoduo.goods.holder;

import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class v implements Function {

    /* renamed from: a  reason: collision with root package name */
    static final Function f15963a = new v();

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        UnifyPriceResponse unifyPriceResponse;
        unifyPriceResponse = ((GoodsUIResponse) obj).getUnifyPriceResponse(false);
        return unifyPriceResponse;
    }

    private v() {
    }
}
