package com.xunmeng.pinduoduo.app_default_home.dualcolumn;

import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.home.base.coupon.price.CouponPriceInfo;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface r extends com.aimi.android.common.mvp.a {
    void A(HomePageData homePageData);

    void B(String str, String str2);

    void O(CouponPriceInfo couponPriceInfo);

    void P();

    Map<String, String> V();

    void Z(boolean z, HomeBodyData homeBodyData, Integer num);

    void v(HomeBodyData homeBodyData, int i, String str, boolean z, String str2, boolean z2);

    void w(int i, HttpError httpError, int i2);

    void x(Exception exc, int i);

    void y(String str, String str2, boolean z);

    void z(HomePageData homePageData, boolean z, String str);
}
