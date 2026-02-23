package com.xunmeng.pinduoduo.sku;

import android.util.Pair;
import com.xunmeng.pinduoduo.entity.SkuSrvItem;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface k {
    void A(SkuSrvItem skuSrvItem);

    void B();

    void C(boolean z);

    void D(LinkedList<Pair<String, String>> linkedList);

    Map<String, String> E();

    void F(com.xunmeng.pinduoduo.goods.model.aa aaVar);

    int G();

    boolean a(GoodsEntity goodsEntity, Map<String, String> map);

    SkuItem b(String str, String str2);

    void c(List<SkuItem> list, boolean z);

    void d(SkuItem skuItem, Boolean bool, boolean z);

    List<String> e();

    Map<String, List<SkuItem>> f();

    Map<String, SkuItem> g();

    SkuEntity h();

    boolean i();

    int j();

    List<String> k(boolean z);

    Set<String> l();

    int m(List<com.xunmeng.pinduoduo.sku.c.b> list, String str, boolean z);

    SkuEntity n(Map<String, SkuItem> map, boolean z);

    List<SkuItem> o(int i, boolean z);

    List<SkuItem> p(String str);

    List<SkuItem> q();

    void r(boolean z);

    boolean s();

    SkuEntity t();

    void u(List<String> list, String str);

    void v();

    boolean w();

    SkuSrvItem x();

    List<SkuSrvItem> y();

    List<SkuSrvItem> z(List<SkuSrvItem> list);
}
