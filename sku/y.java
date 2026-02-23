package com.xunmeng.pinduoduo.sku;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Window;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.SkuSrvItem;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class y implements k {
    private Window I;
    private Context J;
    private aj K;
    private String L;
    private List<SkuEntity> N;
    private SkuEntity R;
    private boolean S;
    private List<String> T;
    private String U;
    private String V;
    private boolean W;
    private com.xunmeng.pinduoduo.goods.model.aa X;
    private List<SkuSrvItem> Y;
    private LinkedList<Pair<String, String>> aa;
    private com.xunmeng.pinduoduo.sku_service.entity.g ab;
    private List<SkuEntity> M = new ArrayList();
    private LinkedHashMap<String, SkuItem> O = new LinkedHashMap<>();
    private List<String> P = new ArrayList();
    private Map<String, List<SkuItem>> Q = new HashMap(16);
    private List<SkuSrvItem> Z = new ArrayList();
    private boolean ac = false;

    private void ah(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        this.ab = null;
        Object g = aaVar.g("require_extra_transmission");
        if (g instanceof JsonElement) {
            this.ab = (com.xunmeng.pinduoduo.sku_service.entity.g) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.sku_service.entity.f) JSONFormatUtils.fromJson(((JsonElement) g).getAsJsonObject(), com.xunmeng.pinduoduo.sku_service.entity.f.class)).h(aa.f20849a).j(null);
        }
        if (this.ab == null) {
            this.ab = (com.xunmeng.pinduoduo.sku_service.entity.g) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(aaVar)).h(ab.f20850a).j(null);
        }
        if (this.ab != null) {
            boolean n = com.xunmeng.pinduoduo.sku.a.a.n();
            this.ac = n;
            if (!n) {
                this.ab = null;
            }
        }
    }

    private void an() {
        List list;
        Map<String, SpecsEntity> specsMap;
        boolean z;
        boolean z2;
        SpecsEntity specsEntity;
        SkuItem skuItem;
        this.R = null;
        if (this.P.isEmpty()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Wi\u0005\u0007%s", "0", this.L);
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, str)) != null && !list.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    SkuItem skuItem2 = (SkuItem) V2.next();
                    if (skuItem2 != null) {
                        skuItem2.status = 2;
                    }
                }
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
                while (V3.hasNext()) {
                    SkuEntity skuEntity = (SkuEntity) V3.next();
                    if (skuEntity != null && (specsMap = skuEntity.getSpecsMap()) != null) {
                        if (skuEntity.getQuantity() > 0 && skuEntity.getIs_onsale() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
                        while (V4.hasNext()) {
                            String str2 = (String) V4.next();
                            if (!TextUtils.equals(str2, str) && (skuItem = this.O.get(str2)) != null && com.xunmeng.pinduoduo.aop_defensor.l.h(specsMap, str2) != null && (!TextUtils.equals(skuItem.desc, ((SpecsEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(specsMap, str2)).getValue()) || !z)) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2 && (specsEntity = (SpecsEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(specsMap, str)) != null) {
                            String value = specsEntity.getValue();
                            Iterator V5 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                            while (V5.hasNext()) {
                                SkuItem skuItem3 = (SkuItem) V5.next();
                                if (skuItem3 != null && z && TextUtils.equals(skuItem3.desc, value)) {
                                    if (ao(skuItem3)) {
                                        skuItem3.status = 1;
                                    } else {
                                        skuItem3.status = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public boolean a(GoodsEntity goodsEntity, Map<String, String> map) {
        boolean z;
        if (goodsEntity != null) {
            List<SkuEntity> sku = goodsEntity.getSku();
            if (sku != null) {
                this.M.clear();
                this.M.addAll(sku);
                this.N = null;
            }
            this.L = goodsEntity.getGoods_id();
            ai();
            z = true;
        } else {
            z = false;
        }
        af(map);
        an();
        ad();
        this.W = true;
        return z;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void d(SkuItem skuItem, Boolean bool, boolean z) {
        H(skuItem, bool, z, new SkuEntity[2]);
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public SkuEntity n(Map<String, SkuItem> map, boolean z) {
        List<SpecsEntity> specs;
        SkuItem skuItem;
        if (map == null || map.isEmpty() || this.M.isEmpty()) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && (specs = skuEntity.getSpecs()) != null && !specs.isEmpty()) {
                boolean z2 = true;
                if ((skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) || !z) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                    while (true) {
                        if (!V2.hasNext()) {
                            break;
                        }
                        SpecsEntity specsEntity = (SpecsEntity) V2.next();
                        if (specsEntity != null) {
                            String key = specsEntity.getKey();
                            if (!TextUtils.isEmpty(key) && (skuItem = (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.h(map, key)) != null && !TextUtils.equals(skuItem.desc, specsEntity.getValue())) {
                                z2 = false;
                                break;
                            }
                        }
                    }
                    if (z2) {
                        return skuEntity;
                    }
                }
            }
        }
        return null;
    }

    private void ad() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.P) > 0) {
            SkuItem skuItem = this.O.get((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.P, 0));
            if (skuItem != null) {
                com.xunmeng.pinduoduo.sku.e.a.a(skuItem, this.P, this.L);
            }
        }
    }

    private void af(Map<String, String> map) {
        List list;
        List list2;
        List list3;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && (list3 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, str)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list3) == 1) {
                d((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, 0), true, true);
            }
        }
        LinkedList<Pair<String, String>> linkedList = this.aa;
        if (linkedList != null) {
            ag();
            Iterator<Pair<String, String>> it = linkedList.iterator();
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                String str2 = (String) next.first;
                String str3 = (String) next.second;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && (list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, str2)) != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (true) {
                        if (!V2.hasNext()) {
                            break;
                        }
                        SkuItem skuItem = (SkuItem) V2.next();
                        if (skuItem != null && skuItem.status != 2 && com.xunmeng.pinduoduo.aop_defensor.l.R(skuItem.desc, str3)) {
                            this.O.put(str2, skuItem);
                            break;
                        }
                    }
                }
            }
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue()) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, entry.getKey())) != null) {
                    Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (true) {
                        if (!V3.hasNext()) {
                            break;
                        }
                        SkuItem skuItem2 = (SkuItem) V3.next();
                        if (skuItem2 != null && com.xunmeng.pinduoduo.aop_defensor.l.R(skuItem2.desc, entry.getValue())) {
                            if (skuItem2.status == 2) {
                                this.O.clear();
                            }
                            this.O.put(entry.getKey(), skuItem2);
                        }
                    }
                }
            }
        }
    }

    private void ag() {
        for (String str : this.O.keySet()) {
            this.O.put(str, null);
        }
    }

    private void ai() {
        boolean z;
        if (!this.O.isEmpty()) {
            this.O.clear();
        }
        if (!this.P.isEmpty()) {
            this.P.clear();
        }
        if (!this.Q.isEmpty()) {
            this.Q.clear();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null) {
                List<SpecsEntity> specs = skuEntity.getSpecs();
                if (specs != null && !specs.isEmpty()) {
                    HashMap hashMap = new HashMap(com.xunmeng.pinduoduo.aop_defensor.l.u(specs));
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                    while (V2.hasNext()) {
                        SpecsEntity specsEntity = (SpecsEntity) V2.next();
                        if (specsEntity == null) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vl\u0005\u0007%s", "0", skuEntity.getGoods_id());
                        } else {
                            String key = specsEntity.getKey();
                            String value = specsEntity.getValue();
                            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, key, specsEntity);
                                SkuItem skuItem = new SkuItem();
                                skuItem.key = key;
                                skuItem.desc = value;
                                skuItem.displayDesc = value;
                                skuItem.singleUnitPrice = skuEntity.getNormalSkuUnitPrice();
                                skuItem.groupUnitPrice = skuEntity.getGroupSkuUnitPrice();
                                skuItem.skuPrice = skuEntity.getSkuPrice();
                                if (!this.P.contains(key)) {
                                    this.O.put(key, null);
                                    this.P.add(key);
                                }
                                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, key);
                                if (list == null) {
                                    list = new LinkedList();
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.Q, key, list);
                                }
                                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                                while (true) {
                                    if (V3.hasNext()) {
                                        SkuItem skuItem2 = (SkuItem) V3.next();
                                        if (skuItem2 != null && TextUtils.equals(skuItem2.desc, value)) {
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                }
                                if (!z) {
                                    aj(skuItem, this.ab, skuEntity.getSku_id(), specsEntity);
                                    list.add(skuItem);
                                }
                            } else {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00074VQ\u0005\u0007%s\u0005\u0007%s", "0", skuEntity.getSku_id(), skuEntity.getGoods_id());
                            }
                        }
                    }
                    skuEntity.setSpecsMap(hashMap);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vl\u0005\u0007%s", "0", skuEntity.getGoods_id());
                }
            }
        }
        ak();
    }

    private void aj(SkuItem skuItem, com.xunmeng.pinduoduo.sku_service.entity.g gVar, String str, SpecsEntity specsEntity) {
        aj ajVar;
        if (gVar != null && (ajVar = this.K) != null && !ajVar.e && TextUtils.equals(str, gVar.c) && TextUtils.equals(specsEntity.getKey(), gVar.d)) {
            gVar.e = specsEntity.getSpec_value();
            skuItem.showContentList = gVar.h();
            skuItem.transData = gVar.g;
            skuItem.suffixType = gVar.b;
            if (gVar.i() != null) {
                skuItem.pageElSn = gVar.i().f21749a;
                skuItem.trackExtraInfo = gVar.i().b();
            }
        }
    }

    private void al(Map<String, List<String>> map) {
        List list;
        List list2;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && (list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, str)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                while (V2.hasNext()) {
                    SkuItem skuItem = (SkuItem) V2.next();
                    if (skuItem != null && list.contains(skuItem.desc)) {
                        skuItem.isHotItem = true;
                    }
                }
            }
        }
    }

    private boolean ao(SkuItem skuItem) {
        if (this.O.isEmpty()) {
            return false;
        }
        String str = skuItem.key;
        if (TextUtils.isEmpty(str) || !skuItem.equals(this.O.get(str))) {
            return false;
        }
        return true;
    }

    private void aq() {
        if (this.N != null) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.M);
        SkuEntity[] skuEntityArr = new SkuEntity[u];
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            int previewPriority = skuEntity.getPreviewPriority();
            if (previewPriority < com.xunmeng.pinduoduo.aop_defensor.l.u(this.M) && skuEntityArr[previewPriority] == null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) {
                skuEntityArr[previewPriority] = skuEntity;
            }
        }
        this.N = new ArrayList();
        for (int i = 0; i < u; i++) {
            SkuEntity skuEntity2 = skuEntityArr[i];
            if (skuEntity2 != null) {
                this.N.add(skuEntity2);
            }
        }
    }

    private List<String> ar() {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<String, SkuItem> entry : this.O.entrySet()) {
            if (entry != null && entry.getValue() != null) {
                linkedList.add(entry.getKey());
            }
        }
        return linkedList;
    }

    private String as(SkuEntity skuEntity, boolean z, SkuEntity skuEntity2) {
        List<SpecsEntity> specs;
        if (skuEntity == null || (specs = skuEntity.getSpecs()) == null || specs.isEmpty()) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
        while (V.hasNext()) {
            SpecsEntity specsEntity = (SpecsEntity) V.next();
            if (specsEntity != null && (!z || skuEntity2 != null || this.O.get(specsEntity.getKey()) != null)) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(specsEntity.getSpec_value());
            }
        }
        return sb.toString();
    }

    private boolean at(String str) {
        if (this.T != null && !TextUtils.isEmpty(str) && this.T.contains(str)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void A(SkuSrvItem skuSrvItem) {
        List<SkuSrvItem> list;
        if (skuSrvItem != null && (list = this.Z) != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.Z);
            while (V.hasNext()) {
                SkuSrvItem skuSrvItem2 = (SkuSrvItem) V.next();
                if (skuSrvItem.getType() == skuSrvItem2.getType()) {
                    skuSrvItem2.setStatus(skuSrvItem2.getStatus() ^ 1);
                } else {
                    skuSrvItem2.setStatus(0);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void B() {
        List<SkuSrvItem> list;
        if (this.Y != null && (list = this.Z) != null && !list.isEmpty()) {
            this.Z.clear();
            SkuEntity h = h();
            if (h == null) {
                List<SkuSrvItem> list2 = this.Y;
                if (list2 != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V.hasNext()) {
                        this.Z.add(((SkuSrvItem) V.next()).m22clone());
                    }
                    return;
                }
                return;
            }
            List<SkuSrvItem> srvItems = h.getSrvItems();
            if (srvItems != null && !srvItems.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(srvItems);
                while (V2.hasNext()) {
                    this.Z.add(((SkuSrvItem) V2.next()).m22clone());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void C(boolean z) {
        String str;
        for (List<SkuItem> list : this.Q.values()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (z) {
                    str = skuItem.singleUnitPrice;
                } else {
                    str = skuItem.groupUnitPrice;
                }
                if (!TextUtils.isEmpty(str)) {
                    skuItem.displayDesc = skuItem.desc + "｜" + str;
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public Map<String, String> E() {
        if (this.O.isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap(this.O.size() * 2);
        for (Map.Entry<String, SkuItem> entry : this.O.entrySet()) {
            String key = entry.getKey();
            SkuItem value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, key, value.desc);
            }
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void F(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        this.X = aaVar;
        if (com.xunmeng.pinduoduo.sku.a.a.o() && aaVar != null) {
            ah(aaVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public int G() {
        return com.xunmeng.pinduoduo.sku.n.k.L(this.Q);
    }

    public void H(SkuItem skuItem, Boolean bool, boolean z, SkuEntity[] skuEntityArr) {
        boolean g;
        SkuItem skuItem2;
        if (skuItem == null || skuItem.status == 2) {
            return;
        }
        if (bool == null) {
            if (skuItem.status == 0) {
                g = true;
            } else {
                g = false;
            }
        } else {
            g = com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
        }
        String str = skuItem.key;
        int i = skuItem.status;
        if (g) {
            skuItem.status = 1;
            if (this.O.containsKey(str)) {
                skuItem2 = this.O.get(str);
            } else {
                skuItem2 = null;
            }
            this.O.put(str, skuItem);
            this.R = null;
            SkuEntity h = h();
            if (h != null && at(h.getSku_id())) {
                skuEntityArr[0] = h;
                if (z) {
                    ActivityToastUtil.showActivityToastWithWindow(this.J, this.I, this.U);
                }
                if (skuItem2 != null) {
                    this.O.put(str, skuItem2);
                } else {
                    this.O.remove(str);
                }
                skuItem.status = i;
            }
        } else {
            skuItem.status = 0;
            this.O.put(str, null);
        }
        com.xunmeng.pinduoduo.sku.e.a.a(skuItem, this.P, this.L);
        an();
        ae();
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void c(List<SkuItem> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            HashMap hashMap = new HashMap(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, skuItem.key, skuItem);
                }
            }
            SkuEntity n = n(hashMap, true);
            if (n != null && n.getIs_onsale() == 1 && n.getQuantity() > 0) {
                if (at(n.getSku_id())) {
                    if (z) {
                        ActivityToastUtil.showActivityToastWithWindow(this.J, this.I, this.U);
                        return;
                    }
                    return;
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    SkuItem skuItem2 = (SkuItem) V2.next();
                    if (skuItem2 != null) {
                        this.O.put(skuItem2.key, skuItem2);
                    }
                }
            } else {
                return;
            }
        } else {
            for (Map.Entry<String, SkuItem> entry : this.O.entrySet()) {
                entry.setValue(null);
            }
        }
        an();
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public SkuEntity h() {
        List<SpecsEntity> specs;
        SkuEntity skuEntity = this.R;
        if (skuEntity != null) {
            return skuEntity;
        }
        if (this.O.isEmpty() && this.P.isEmpty()) {
            if (!this.W) {
                return null;
            }
            return t();
        } else if (!this.O.isEmpty() && !this.P.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str) && this.O.get(str) == null) {
                    return null;
                }
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
            while (true) {
                if (!V2.hasNext()) {
                    break;
                }
                SkuEntity skuEntity2 = (SkuEntity) V2.next();
                if (skuEntity2 != null && (specs = skuEntity2.getSpecs()) != null) {
                    Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                    boolean z = false;
                    boolean z2 = false;
                    while (V3.hasNext()) {
                        SpecsEntity specsEntity = (SpecsEntity) V3.next();
                        if (specsEntity != null) {
                            String key = specsEntity.getKey();
                            SkuItem skuItem = this.O.get(key);
                            if (!TextUtils.isEmpty(key) && skuItem != null) {
                                z2 = TextUtils.equals(specsEntity.getValue(), skuItem.desc);
                                if (!z2) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    z = z2;
                    if (z) {
                        this.R = skuEntity2;
                        break;
                    }
                }
            }
            return this.R;
        } else if (!this.W) {
            return null;
        } else {
            return t();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public boolean i() {
        if (this.O.isEmpty()) {
            return false;
        }
        for (Map.Entry<String, SkuItem> entry : this.O.entrySet()) {
            if (entry != null && !TextUtils.isEmpty(entry.getKey()) && entry.getValue() == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public int j() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
        int i = 0;
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str)) {
                if (this.O.get(str) == null) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public List<String> k(boolean z) {
        LinkedList linkedList = new LinkedList();
        if (this.O.isEmpty()) {
            return linkedList;
        }
        for (Map.Entry<String, SkuItem> entry : this.O.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    SkuItem value = entry.getValue();
                    if (z && value != null) {
                        linkedList.add(value.desc);
                    } else if (!z && value == null) {
                        linkedList.add(key);
                    }
                }
            }
        }
        return linkedList;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public Set<String> l() {
        HashSet hashSet = new HashSet(com.xunmeng.pinduoduo.aop_defensor.l.u(this.M));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
        int i = 0;
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && !TextUtils.isEmpty(skuEntity.getThumb_url())) {
                hashSet.add(skuEntity.getThumb_url());
                int i2 = i + 1;
                if (i >= 10) {
                    break;
                }
                i = i2;
            }
        }
        return hashSet;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public int m(List<com.xunmeng.pinduoduo.sku.c.b> list, String str, boolean z) {
        boolean z2;
        if (this.M.isEmpty()) {
            list.add(new com.xunmeng.pinduoduo.sku.c.b(str, com.pushsdk.a.d, null));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wo", "0");
            return 0;
        }
        List<String> ar = ar();
        if (ar.isEmpty()) {
            ar = e();
            z2 = !z;
            if (ar == null || ar.isEmpty()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074WU\u0005\u0007%s", "0", ar);
                return -1;
            }
        } else {
            z2 = false;
        }
        SkuEntity[] skuEntityArr = new SkuEntity[2];
        if (!z2) {
            LinkedList linkedList = new LinkedList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (!ar.contains(str2)) {
                    linkedList.add(str2);
                }
            }
            if (!linkedList.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(linkedList);
                while (V2.hasNext()) {
                    List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, (String) V2.next());
                    if (list2 != null && !list2.isEmpty()) {
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                        while (true) {
                            if (!V3.hasNext()) {
                                break;
                            }
                            SkuItem skuItem = (SkuItem) V3.next();
                            if (skuItem.status == 0) {
                                H(skuItem, true, false, skuEntityArr);
                                break;
                            }
                        }
                    }
                    if (skuEntityArr[0] != null) {
                        break;
                    }
                }
            }
            ar();
        }
        aq();
        List list3 = this.N;
        if (list3 == null) {
            if (this.M != null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074WZ", "0");
                list3 = this.M;
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Xn", "0");
                list3 = new ArrayList();
            }
        }
        int i = 0;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list3); i2++) {
            SkuEntity skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, i2);
            if (skuEntity != null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) {
                list.add(new com.xunmeng.pinduoduo.sku.c.b(ap(skuEntity, str), as(skuEntity, !z2, skuEntityArr[0]), skuEntity));
                if (h() == skuEntity || (skuEntityArr[0] != null && skuEntityArr[0] == skuEntity)) {
                    i = i2;
                }
            }
        }
        if (z2) {
            return -1;
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public List<SkuItem> o(int i, boolean z) {
        List<String> ar;
        List<SkuEntity> list;
        SkuEntity skuEntity;
        if (z) {
            ar = e();
        } else {
            ar = ar();
        }
        if (ar == null || ar.isEmpty() || (list = this.N) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= i || i < 0 || (skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.N, i)) == null) {
            return null;
        }
        this.V = skuEntity.getSku_id();
        return p(skuEntity.getSku_id());
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public List<SkuItem> q() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
        boolean z = false;
        SkuEntity skuEntity = null;
        while (V.hasNext()) {
            SkuEntity skuEntity2 = (SkuEntity) V.next();
            if (skuEntity2 != null && skuEntity2.getQuantity() > 0 && skuEntity2.getIs_onsale() == 1) {
                if (z) {
                    return null;
                }
                skuEntity = skuEntity2;
                z = true;
            }
        }
        if (skuEntity == null || skuEntity.getSku_id() == null) {
            return null;
        }
        return p(skuEntity.getSku_id());
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public boolean s() {
        if (this.S && com.xunmeng.pinduoduo.aop_defensor.l.u(this.M) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void u(List<String> list, String str) {
        this.T = list;
        this.U = str;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void v() {
        if (at(this.V)) {
            ActivityToastUtil.showActivityToastWithWindow(this.J, this.I, this.U);
        }
        this.V = null;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public SkuSrvItem x() {
        List<SkuSrvItem> list = this.Z;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.Z);
            while (V.hasNext()) {
                SkuSrvItem skuSrvItem = (SkuSrvItem) V.next();
                if (skuSrvItem != null && skuSrvItem.getStatus() == 1) {
                    return skuSrvItem;
                }
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public List<SkuSrvItem> z(List<SkuSrvItem> list) {
        this.Y = list;
        List<SkuSrvItem> list2 = this.Z;
        if (list2 != null) {
            list2.clear();
        }
        List<SkuSrvItem> list3 = this.Y;
        if (list3 != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list3);
            while (V.hasNext()) {
                this.Z.add(((SkuSrvItem) V.next()).m22clone());
            }
        }
        return this.Z;
    }

    public y(Context context, Window window, aj ajVar) {
        this.J = context;
        this.I = window;
        this.K = ajVar;
    }

    private void ae() {
        if (!com.xunmeng.pinduoduo.sku_service.util.a.j()) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(h()).h(z.f21005a).j(null);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuModelImpl", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "普通本地缓存sku数据：goodsId=%s,当前已选择sku为：%s", this.L, str));
        com.xunmeng.pinduoduo.sku.cache.a.c().e(this.L, str);
    }

    private void ak() {
        Map<String, List<String>> map;
        if (com.xunmeng.pinduoduo.sku_service.util.a.n() && (map = (Map) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(this.X)).h(ac.f20851a).h(ad.f20852a).j(null)) != null) {
            al(map);
        } else {
            am();
        }
    }

    private void am() {
        Map<String, SpecsEntity> specsMap;
        SpecsEntity specsEntity;
        an();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && skuEntity.getHotSale() == 1 && (specsMap = skuEntity.getSpecsMap()) != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.P);
                while (true) {
                    if (V2.hasNext()) {
                        String str = (String) V2.next();
                        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, str);
                        if (list != null && !list.isEmpty() && (specsEntity = (SpecsEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(specsMap, str)) != null) {
                            int i = 0;
                            Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                            while (V3.hasNext()) {
                                SkuItem skuItem = (SkuItem) V3.next();
                                if (skuItem != null && skuItem.status != 2) {
                                    i++;
                                }
                            }
                            if (i > 1) {
                                Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                                while (true) {
                                    if (!V4.hasNext()) {
                                        break;
                                    }
                                    SkuItem skuItem2 = (SkuItem) V4.next();
                                    if (skuItem2 != null && skuItem2.status != 2 && TextUtils.equals(skuItem2.desc, specsEntity.getSpec_value())) {
                                        skuItem2.setHotItem(true);
                                        EventTrackSafetyUtils.with(this.J).pageElSn(4699537).append("spec_text", skuItem2.desc).impr().track();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private String ap(SkuEntity skuEntity, String str) {
        if (!TextUtils.isEmpty(skuEntity.getThumb_url())) {
            return skuEntity.getThumb_url();
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public SkuItem b(String str, String str2) {
        List list;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, str)) != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem != null && TextUtils.equals(skuItem.key, str) && TextUtils.equals(skuItem.desc, str2)) {
                    return skuItem;
                }
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public List<SkuItem> p(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M);
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && TextUtils.equals(str, skuEntity.getSku_id())) {
                List<SpecsEntity> specs = skuEntity.getSpecs();
                if (specs == null || specs.isEmpty()) {
                    return null;
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                while (V2.hasNext()) {
                    SpecsEntity specsEntity = (SpecsEntity) V2.next();
                    if (specsEntity != null) {
                        String key = specsEntity.getKey();
                        String value = specsEntity.getValue();
                        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Q, key);
                        if (list == null) {
                            break;
                        }
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                        while (true) {
                            if (!V3.hasNext()) {
                                break;
                            }
                            SkuItem skuItem = (SkuItem) V3.next();
                            if (skuItem != null && TextUtils.equals(skuItem.desc, value)) {
                                linkedList.add(skuItem);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return linkedList;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public SkuEntity t() {
        if (s()) {
            return (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, 0);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void D(LinkedList<Pair<String, String>> linkedList) {
        this.aa = linkedList;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public void r(boolean z) {
        this.S = z;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public List<String> e() {
        return this.P;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public Map<String, List<SkuItem>> f() {
        return this.Q;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public Map<String, SkuItem> g() {
        return this.O;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public boolean w() {
        return this.W;
    }

    @Override // com.xunmeng.pinduoduo.sku.k
    public List<SkuSrvItem> y() {
        return this.Z;
    }
}
