package com.xunmeng.pinduoduo.mall.entity;

import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public String f17602a;
    private MallRecommendMallInfo p;
    private final List<Integer> n = new ArrayList();
    private final List<MallRecommendGoods> o = new ArrayList();
    private final List<MallRecommendProductBoard> q = new ArrayList();
    private final List<i> r = new ArrayList();
    private final Map<Integer, DynamicViewEntity> s = new HashMap();

    public void c(int i) {
        this.n.add(Integer.valueOf(i));
    }

    public void e(MallRecommendGoods mallRecommendGoods) {
        this.o.add(mallRecommendGoods);
    }

    public void i(MallRecommendProductBoard mallRecommendProductBoard) {
        this.q.add(mallRecommendProductBoard);
    }

    public void k(i iVar) {
        this.r.add(iVar);
    }

    public void m(int i, DynamicViewEntity dynamicViewEntity) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.s, Integer.valueOf(i), dynamicViewEntity);
    }

    public void g(MallRecommendMallInfo mallRecommendMallInfo) {
        this.p = mallRecommendMallInfo;
    }

    public List<Integer> b() {
        return this.n;
    }

    public List<MallRecommendGoods> d() {
        return this.o;
    }

    public MallRecommendMallInfo f() {
        return this.p;
    }

    public List<MallRecommendProductBoard> h() {
        return this.q;
    }

    public List<i> j() {
        return this.r;
    }

    public Map<Integer, DynamicViewEntity> l() {
        return this.s;
    }
}
