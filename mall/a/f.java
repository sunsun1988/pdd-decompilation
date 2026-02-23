package com.xunmeng.pinduoduo.mall.a;

import android.support.v4.app.Fragment;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.model.CouponInfoViewModel;
import com.xunmeng.pinduoduo.mall.view.MallProductPageView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface f {
    void c();

    void d(String str);

    void e(boolean z);

    void f();

    void g(MallProductPageView mallProductPageView);

    void h(GoodsCategoryEntity goodsCategoryEntity, int i, int i2);

    void i(boolean z);

    void j(boolean z, ICommonCallBack iCommonCallBack, boolean z2, String str, String str2, int i);

    void k(String str, int i, int i2);

    void l(boolean z);

    void m(boolean z);

    void n(int i);

    void o(int i);

    void p(boolean z);

    Fragment q();

    void r(PromotionDialogCouponInfo.RegionPromotion regionPromotion);

    void s();

    void t(CouponInfoViewModel couponInfoViewModel, boolean z);
}
