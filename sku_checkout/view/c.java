package com.xunmeng.pinduoduo.sku_checkout.view;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import com.xunmeng.pinduoduo.sku_service.entity.h;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface c {
    void L();

    void M(String str);

    void N();

    Window O();

    View P();

    void Q();

    PageStack T();

    void U(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, SkuEntity skuEntity, boolean z);

    void V(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar);

    void aA(String str);

    void aB(boolean z);

    void aC();

    void aD(int i);

    void aE(long j, long j2);

    long aF();

    long aH();

    void aT(Set<String> set);

    void aU();

    void aV();

    void aW(boolean z);

    Context aX();

    void aY(long j, CombineGroup combineGroup);

    void aZ(boolean z);

    void ap(List<String> list, Map<String, List<SkuItem>> map, List<SkuEntity> list2, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, com.xunmeng.pinduoduo.sku.oldForNew.a aVar2);

    void at();

    void au(int i);

    void av(int i);

    void aw(CharSequence charSequence, CharSequence charSequence2);

    void ax(String str, SkuIcon skuIcon);

    void ay(int i, CharSequence charSequence);

    void az(SkuItem skuItem, String str, String str2);

    void ba();

    boolean bb(List<h> list);

    void be();

    void bf();

    void bg();

    void bh(SkuItem skuItem);

    void bi(String str);

    void bj(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, List<PayButtonContent> list, List<PayButtonContent> list2);

    Window bk();

    void bl(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar);

    View bm();

    void bn(String str);

    void bo(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, boolean z);

    void bp(com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar);

    void bq(q qVar);

    void bs(AdditionalDisplayVo additionalDisplayVo);

    void bt(com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a aVar);

    void bu(boolean z);

    void bv(String str);

    void bw(String str, int i);

    void bx(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2);

    void cr(boolean z);

    void cu(int i);

    void cv(boolean z);

    void dismiss();
}
