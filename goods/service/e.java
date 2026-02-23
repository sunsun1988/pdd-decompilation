package com.xunmeng.pinduoduo.goods.service;

import com.xunmeng.router.Router;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class e {
    public static IGoodsCouponService a() {
        return (IGoodsCouponService) Router.build("IGoodsCouponService").getModuleService(IGoodsCouponService.class);
    }
}
