package com.xunmeng.pinduoduo.goods.holder;

import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class x implements Function {

    /* renamed from: a  reason: collision with root package name */
    static final Function f15965a = new x();

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        return Integer.valueOf(((UnifyPriceResponse.Banner) obj).getMinWidth());
    }

    private x() {
    }
}
