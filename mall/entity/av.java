package com.xunmeng.pinduoduo.mall.entity;

import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class av {

    /* renamed from: a  reason: collision with root package name */
    public NewMallGroupApi f17575a;
    public MallDecorationResponse b;
    public at c;
    private MallCertificatedInfo r;
    private MallBrandAuthInfo s;
    private MallCombinationInfo.m t;
    private MallCombinationInfo.k u;
    private MallCombinationInfo.i v;
    private final List<Object> w = new ArrayList();
    private MallCombinationInfo.MallLivePreInfo x;
    private aa y;

    public void m(List<Object> list) {
        if (list != null && !list.isEmpty()) {
            this.w.addAll(list);
        }
    }

    public void e(MallCertificatedInfo mallCertificatedInfo) {
        this.r = mallCertificatedInfo;
    }

    public void g(MallBrandAuthInfo mallBrandAuthInfo) {
        this.s = mallBrandAuthInfo;
    }

    public void i(MallCombinationInfo.m mVar) {
        this.t = mVar;
    }

    public void k(MallCombinationInfo.k kVar) {
        this.u = kVar;
    }

    public void l(MallCombinationInfo.i iVar) {
        this.v = iVar;
    }

    public void n(aa aaVar) {
        this.y = aaVar;
    }

    public void q(MallCombinationInfo.MallLivePreInfo mallLivePreInfo) {
        this.x = mallLivePreInfo;
    }

    public MallCertificatedInfo d() {
        return this.r;
    }

    public MallBrandAuthInfo f() {
        return this.s;
    }

    public MallCombinationInfo.m h() {
        return this.t;
    }

    public MallCombinationInfo.k j() {
        return this.u;
    }

    public List<Object> o() {
        return this.w;
    }

    public MallCombinationInfo.MallLivePreInfo p() {
        return this.x;
    }
}
