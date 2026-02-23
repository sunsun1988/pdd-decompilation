package com.xunmeng.pinduoduo.sku;

import android.graphics.Bitmap;
import android.util.Pair;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface a {
    void a(com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar);

    void b(boolean z);

    void c(Map<String, String> map);

    void d(GoodsDetailTransition goodsDetailTransition);

    void e();

    void f(ISkuManager.d dVar, ISkuManager iSkuManager);

    SkuEntity g();

    @Deprecated
    String h();

    long i();

    void j();

    void k(boolean z);

    void l(boolean z);

    void m(String str);

    void n(String str);

    void o(List<String> list, String str);

    void p(Map<String, String> map);

    void q(LinkedList<Pair<String, String>> linkedList);

    int r();

    boolean s();

    Map<String, SkuItem> t();

    Bitmap u();

    CharSequence v();

    Map<String, List<SkuItem>> w();

    void x();

    void y();
}
