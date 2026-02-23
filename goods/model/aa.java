package com.xunmeng.pinduoduo.goods.model;

import android.util.Pair;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface aa {
    GoodsResponse d();

    boolean e();

    Object g(Object obj);

    int h();

    boolean i();

    GroupEntity j(boolean z);

    String k();

    void l(Map<String, SkuItem> map);

    LinkedList<Pair<String, String>> m();

    Map<String, String> n();

    void o();

    int p();

    int q();

    boolean r();

    Postcard s();

    GoodsUIResponse t();

    String u();

    com.xunmeng.pinduoduo.sku_service.entity.c v();

    String w();
}
