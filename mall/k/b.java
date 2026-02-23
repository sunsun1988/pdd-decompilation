package com.xunmeng.pinduoduo.mall.k;

import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.MallBrandAuthInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.aa;
import com.xunmeng.pinduoduo.mall.model.CouponInfoViewModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private CustomMallInfo m;
    private boolean n;
    private MallBrandAuthInfo o;
    private CouponInfoViewModel p;
    private aa q;
    private MallDecorationResponse.FavoriteInfo r;

    public b b(CustomMallInfo customMallInfo) {
        this.m = customMallInfo;
        return this;
    }

    public b d(boolean z) {
        this.n = z;
        return this;
    }

    public b f(MallBrandAuthInfo mallBrandAuthInfo) {
        this.o = mallBrandAuthInfo;
        return this;
    }

    public b h(CouponInfoViewModel couponInfoViewModel) {
        this.p = couponInfoViewModel;
        return this;
    }

    public b j(aa aaVar) {
        this.q = aaVar;
        return this;
    }

    public b l(MallDecorationResponse.FavoriteInfo favoriteInfo) {
        this.r = favoriteInfo;
        return this;
    }

    public CustomMallInfo a() {
        return this.m;
    }

    public boolean c() {
        return this.n;
    }

    public MallBrandAuthInfo e() {
        return this.o;
    }

    public CouponInfoViewModel g() {
        return this.p;
    }

    public aa i() {
        return this.q;
    }

    public MallDecorationResponse.FavoriteInfo k() {
        return this.r;
    }
}
