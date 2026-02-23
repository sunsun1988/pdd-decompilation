package com.xunmeng.pinduoduo.order.impl;

import com.xunmeng.pinduoduo.api.order.a.c;
import com.xunmeng.pinduoduo.api.order.b.a;
import com.xunmeng.pinduoduo.api.order.service.OrderService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OrderServiceImpl implements OrderService {
    @Override // com.xunmeng.pinduoduo.api.order.service.OrderService
    public void confirmShipmentOrder(BaseFragment baseFragment, String str, a aVar, com.xunmeng.pinduoduo.arch.foundation.a.a<c> aVar2) {
        com.xunmeng.pinduoduo.order.g.a aVar3 = new com.xunmeng.pinduoduo.order.g.a(baseFragment);
        aVar3.w();
        aVar3.y(str, aVar, aVar2);
    }
}
