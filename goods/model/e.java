package com.xunmeng.pinduoduo.goods.model;

import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.util.aq;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements aa {
    private LinkedList<Pair<String, String>> A;
    private Boolean C;
    private Boolean D;
    private GroupEntity E;
    private GroupEntity F;
    private int G;
    private int H;

    /* renamed from: a  reason: collision with root package name */
    public PostcardExt f16062a;
    private Map<Object, Object> x;
    private GoodsResponse y;
    private aq z;
    private int B = -1;
    public boolean b = true;

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean e() {
        GoodsResponse goodsResponse = this.y;
        if (goodsResponse == null) {
            return false;
        }
        if (this.C == null) {
            this.C = Boolean.valueOf(com.xunmeng.pinduoduo.goods.util.ag.g(goodsResponse));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.C);
    }

    public void f(Object obj, Object obj2) {
        if (this.x == null) {
            this.x = new HashMap(2);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.x, obj, obj2);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public Object g(Object obj) {
        Map<Object, Object> map = this.x;
        if (map != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.h(map, obj);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int h() {
        if (this.B == -1) {
            this.B = com.xunmeng.pinduoduo.goods.util.ag.j(this.y);
        }
        return this.B;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean i() {
        GoodsResponse goodsResponse = this.y;
        if (goodsResponse == null) {
            return false;
        }
        if (this.D == null) {
            this.D = Boolean.valueOf(com.xunmeng.pinduoduo.goods.util.ag.h(goodsResponse));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.D);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public GroupEntity j(boolean z) {
        GoodsResponse goodsResponse = this.y;
        if (goodsResponse == null) {
            return null;
        }
        if (z) {
            if (this.E == null) {
                this.E = com.xunmeng.pinduoduo.goods.util.ag.d(goodsResponse.getGroup(), true);
            }
            return this.E;
        }
        if (this.F == null) {
            this.F = com.xunmeng.pinduoduo.goods.util.ag.d(goodsResponse.getGroup(), false);
        }
        return this.F;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public String k() {
        GoodsResponse goodsResponse = this.y;
        if (goodsResponse == null) {
            return com.pushsdk.a.d;
        }
        return goodsResponse.getHdUrl();
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public void l(Map<String, SkuItem> map) {
        if (map == null) {
            return;
        }
        LinkedList<Pair<String, String>> linkedList = this.A;
        if (linkedList == null) {
            this.A = new LinkedList<>();
        } else {
            linkedList.clear();
        }
        for (Map.Entry<String, SkuItem> entry : map.entrySet()) {
            String key = entry.getKey();
            SkuItem value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                this.A.add(new Pair<>(key, value.desc));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public Map<String, String> n() {
        aq aqVar = this.z;
        if (aqVar == null || !aqVar.j()) {
            return null;
        }
        return this.z.k();
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public void o() {
        aq aqVar = this.z;
        if (aqVar != null) {
            aqVar.e = -1;
        }
    }

    public e(ProductDetailFragment productDetailFragment) {
        PageStack pageStack;
        FragmentActivity activity = productDetailFragment.getActivity();
        if ((activity instanceof BaseActivity) && (pageStack = ((BaseActivity) activity).getPageStack()) != null) {
            this.G = pageStack.page_hash;
        }
        this.H = productDetailFragment.af();
    }

    public void c(m mVar) {
        this.y = mVar.d();
        this.f16062a = mVar.f;
        this.z = mVar.z;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public GoodsUIResponse t() {
        return ab.a(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public String u() {
        return ab.b(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public com.xunmeng.pinduoduo.sku_service.entity.c v() {
        return ab.g(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public String w() {
        return ab.h(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public GoodsResponse d() {
        return this.y;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public LinkedList<Pair<String, String>> m() {
        return this.A;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int p() {
        return this.G;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int q() {
        return this.H;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean r() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public /* bridge */ /* synthetic */ Postcard s() {
        return this.f16062a;
    }
}
