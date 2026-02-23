package com.xunmeng.pinduoduo.sku.model;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.goods.model.ab;
import com.xunmeng.pinduoduo.sku.n.k;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements aa {
    private GroupEntity A;
    private GroupEntity B;
    private Map<Object, Object> C;
    private Map<String, String> D;
    private LinkedList<Pair<String, String>> E;

    /* renamed from: a  reason: collision with root package name */
    public Postcard f20959a;
    private GoodsResponse b;
    private boolean c;
    private boolean f;
    private int x = -1;
    private boolean y;
    private boolean z;

    private GroupEntity F() {
        GoodsResponse goodsResponse = this.b;
        if (goodsResponse == null) {
            return null;
        }
        if (this.A == null) {
            this.A = k.p(goodsResponse.getGroup(), true);
        }
        return this.A;
    }

    private GroupEntity G() {
        GoodsResponse goodsResponse = this.b;
        if (goodsResponse == null) {
            return null;
        }
        if (this.B == null) {
            this.B = k.p(goodsResponse.getGroup(), false);
        }
        return this.B;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean e() {
        GoodsResponse goodsResponse = this.b;
        if (goodsResponse == null) {
            return false;
        }
        if (!this.c) {
            this.f = k.o(goodsResponse);
            this.c = true;
        }
        return this.f;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public Object g(Object obj) {
        Map<Object, Object> map = this.C;
        if (map == null) {
            return null;
        }
        return l.h(map, obj);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int h() {
        if (this.x == -1) {
            this.x = k.r(this.b);
        }
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean i() {
        GoodsResponse goodsResponse = this.b;
        if (goodsResponse == null) {
            return false;
        }
        if (!this.y) {
            this.z = k.q(goodsResponse);
            this.y = true;
        }
        return this.z;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public GroupEntity j(boolean z) {
        if (z) {
            return F();
        }
        return G();
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public String k() {
        GoodsResponse goodsResponse = this.b;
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
        if (this.E == null) {
            this.E = new LinkedList<>();
        }
        Set<Map.Entry<String, SkuItem>> entrySet = map.entrySet();
        this.E.clear();
        for (Map.Entry<String, SkuItem> entry : entrySet) {
            String key = entry.getKey();
            SkuItem value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                this.E.add(new Pair<>(key, value.desc));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(GoodsResponse goodsResponse, Map<String, String> map, aa aaVar) {
        LinkedList<Pair<String, String>> linkedList;
        this.b = goodsResponse;
        this.D = map;
        if (aaVar != null) {
            linkedList = aaVar.m();
        } else {
            linkedList = null;
        }
        if (linkedList != null) {
            if (this.E == null) {
                this.E = new LinkedList<>();
            }
            this.E.clear();
            this.E.addAll(linkedList);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int p() {
        return ab.d(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public int q() {
        return ab.c(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public boolean r() {
        return ab.e(this);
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
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public LinkedList<Pair<String, String>> m() {
        return this.E;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public Map<String, String> n() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public void o() {
        ab.f(this);
    }

    @Override // com.xunmeng.pinduoduo.goods.model.aa
    public Postcard s() {
        return this.f20959a;
    }
}
