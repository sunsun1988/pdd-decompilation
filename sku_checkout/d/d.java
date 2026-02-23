package com.xunmeng.pinduoduo.sku_checkout.d;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.entity.SkuSrvItem;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.entity.order.OrderResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.sku.oldForNew.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.CreateOrderRequest;
import com.xunmeng.pinduoduo.sku_checkout.entity.FavMallResponse;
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
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21580a;
    private static String am;
    private List<SkuEntity> ao;
    private SkuEntity at;
    private boolean au;
    private LinkedList<Pair<String, String>> aw;
    private final com.xunmeng.pinduoduo.sku_checkout.g.a ax;
    private Postcard ay;
    public boolean b;
    public long c;
    public boolean d;
    public com.xunmeng.pinduoduo.sku_service.entity.f f;
    public GoodsDetailTransition g;
    public com.xunmeng.pinduoduo.goods.model.aa h;
    public com.xunmeng.pinduoduo.goods.model.z i;
    private final List<SkuEntity> an = new ArrayList();
    private final LinkedHashMap<String, SkuItem> ap = new LinkedHashMap<>();
    private final List<String> aq = new ArrayList();
    private final Map<String, List<SkuItem>> ar = new HashMap(16);
    private final Map<String, List<SkuItem>> as = new HashMap(16);
    private final List<SkuSrvItem> av = new ArrayList();
    public final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b e = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b();

    public static void S(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.c cVar) {
        if (!com.android.efix.d.c(new Object[]{aVar, cVar}, null, f21580a, true, 13378).f1422a && aVar != null && aVar.h()) {
            cVar.e = "41";
            cVar.l("trade_in_record_id", aVar.c);
        }
    }

    private void aA() {
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13198).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.T()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XR", "0");
            return;
        }
        com.xunmeng.pinduoduo.goods.entity.a.b i = com.xunmeng.pinduoduo.sku.n.t.i(this.h);
        if (i == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XS", "0");
            return;
        }
        SkuEntity skuEntity = null;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            SkuEntity skuEntity2 = (SkuEntity) V.next();
            if (skuEntity2 != null && !TextUtils.isEmpty(skuEntity2.getSku_id()) && TextUtils.equals(skuEntity2.getSku_id(), i.f15787a)) {
                skuEntity = skuEntity2;
                break;
            }
        }
        if (skuEntity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XU", "0");
            return;
        }
        List<SpecsEntity> specs = skuEntity.getSpecs();
        if (specs == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XV", "0");
            return;
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V2.hasNext()) {
            String str = (String) V2.next();
            if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.aop_defensor.l.R(str, i.b)) {
                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, str);
                if (list != null && !list.isEmpty()) {
                    Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V3.hasNext()) {
                        SkuItem skuItem = (SkuItem) V3.next();
                        if (skuItem != null) {
                            Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                            while (V4.hasNext()) {
                                SpecsEntity specsEntity = (SpecsEntity) V4.next();
                                if (specsEntity != null && TextUtils.equals(specsEntity.getKey(), str) && TextUtils.equals(specsEntity.getValue(), skuItem.desc)) {
                                    skuItem.matchSkuText = i.c;
                                    return;
                                }
                            }
                            continue;
                        }
                    }
                    continue;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Yn", "0");
                    return;
                }
            }
        }
    }

    private boolean aB(com.xunmeng.pinduoduo.goods.model.aa aaVar, GoodsDetailTransition goodsDetailTransition) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar, goodsDetailTransition}, this, f21580a, false, 13199);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.sku.n.t.a(aaVar) == null) {
            return false;
        }
        this.ay = aaVar.s();
        this.d = goodsDetailTransition.isSingle();
        aC(aaVar);
        this.e.k = com.xunmeng.pinduoduo.sku.n.t.m(aaVar);
        List<SkuEntity> o = com.xunmeng.pinduoduo.sku.n.t.o(aaVar);
        if (o == null) {
            return false;
        }
        if (!this.an.isEmpty()) {
            this.an.clear();
        }
        this.an.addAll(o);
        bc(true);
        aU();
        return true;
    }

    private void aC(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        if (com.android.efix.d.c(new Object[]{aaVar}, this, f21580a, false, 13200).f1422a) {
            return;
        }
        Object g = aaVar.g("require_extra_transmission");
        if (g instanceof JsonElement) {
            this.f = (com.xunmeng.pinduoduo.sku_service.entity.f) JSONFormatUtils.fromJson(((JsonElement) g).getAsJsonObject(), com.xunmeng.pinduoduo.sku_service.entity.f.class);
        }
    }

    private void aD() {
        if (!com.android.efix.d.c(new Object[0], this, f21580a, false, 13201).f1422a && !this.e.k && com.xunmeng.pinduoduo.aop_defensor.l.u(this.aq) > 0) {
            SkuItem skuItem = this.ap.get((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aq, 0));
            if (skuItem != null) {
                com.xunmeng.pinduoduo.sku.e.a.a(skuItem, this.aq, this.e.d);
            } else {
                com.xunmeng.pinduoduo.sku.e.a.b(this.e.d);
            }
        }
    }

    private void aE() {
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13205).f1422a || !com.xunmeng.pinduoduo.sku_checkout.i.a.aM() || this.ax.aZ().k) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(y()).h(e.f21581a).j(null);
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(y()).h(f.f21582a).j(null);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "本地缓存sku数据：goodsId=%s,当前已选择sku为：%s", str2, str));
        com.xunmeng.pinduoduo.sku.cache.a.c().e(str2, str);
    }

    private boolean aF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13206);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku_checkout.i.a.D() && com.xunmeng.pinduoduo.aop_defensor.l.R("1", this.ax.cg("forceUseDefSku"));
    }

    private String aG() {
        SkuItem skuItem;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13207);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, SkuItem> entry : this.ap.entrySet()) {
            if (entry != null) {
                skuItem = entry.getValue();
            } else {
                skuItem = null;
            }
            if (skuItem != null) {
                sb.append("(");
                sb.append(skuItem.key);
                sb.append(",");
                sb.append(skuItem.desc);
                sb.append(") ");
            }
        }
        return sb.toString();
    }

    private void aH(Map<String, String> map) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{map}, this, f21580a, false, 13208).f1422a) {
            return;
        }
        boolean aI = aI();
        if (aI) {
            aJ();
            aK();
            aN();
        } else {
            if (this.ax.n) {
                aJ();
                aK();
                aN();
            } else {
                aO();
            }
            aQ(map);
        }
        if (!this.au && !aI) {
            z = false;
        }
        aT(z);
    }

    private boolean aI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13209);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", this.ax.cg("use_def_sku_type"));
    }

    private void aJ() {
        int i;
        Postcard postcard;
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13210).f1422a) {
            return;
        }
        Postcard postcard2 = this.ay;
        if (postcard2 != null) {
            i = (int) postcard2.getGoodsNumber();
        } else {
            i = -1;
        }
        Logger.logI("SkuCheckModel", "[defaultGoodsNumber] goodsNumber:" + i, "0");
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aG() && (postcard = this.ay) != null && i <= 1) {
            int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(postcard.getOcValue("_oc_goods_number"), 0);
            Logger.logI("SkuCheckModel", "[defaultGoodsNumber] ocGoodsNumber:" + e, "0");
            if (e > 1) {
                i = e;
            }
        }
        K(i);
        this.ax.aJ(i);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "默认选中的商品数量为：" + i);
    }

    private void aK() {
        String str;
        GoodsResponse a2;
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13212).f1422a) {
            return;
        }
        String aL = aL();
        if (!TextUtils.isEmpty(aL)) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "（首次打开面板默认选中）postCard默认选中sku，sku_id:" + aL);
            aM(aL);
            return;
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.h;
        if (aaVar != null) {
            str = aaVar.u();
        } else {
            str = com.pushsdk.a.d;
        }
        String d = com.xunmeng.pinduoduo.sku.cache.a.c().d(str);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aM() && com.xunmeng.pinduoduo.sku_checkout.i.a.aN() && !TextUtils.isEmpty(d)) {
            z = true;
        }
        if (!this.ax.aZ().k && z) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "（首次打开面板默认选中）本地缓存默认选中sku，sku_id:" + d);
            aM(d);
            return;
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar2 = this.h;
        if (aaVar2 != null && (a2 = com.xunmeng.pinduoduo.sku.n.t.a(aaVar2)) != null && a2.getSkuDirectOrderSelectSkuId() != 0) {
            String valueOf = String.valueOf(a2.getSkuDirectOrderSelectSkuId());
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "（首次打开面板默认选中）商详后端下发默认选中sku，sku_id:" + valueOf);
            if (!TextUtils.isEmpty(valueOf)) {
                aM(valueOf);
            }
        }
    }

    private String aL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13213);
        if (c.f1422a) {
            return (String) c.b;
        }
        String cg = this.ax.cg("sku_id");
        if (!TextUtils.isEmpty(cg)) {
            return cg;
        }
        Postcard postcard = this.ay;
        if (postcard != null) {
            return postcard.getSkuId();
        }
        return null;
    }

    private void aM(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f21580a, false, 13214).f1422a) {
            return;
        }
        if (!q(str)) {
            String cg = this.ax.cg("sku_not_exit_toast");
            com.xunmeng.pinduoduo.app_toast.a aVar = m.b;
            if (!TextUtils.isEmpty(cg)) {
                ActivityToastUtil.showToastWithWindow(this.ax.bq(), this.ax.O(), (CharSequence) cg, 17, (int) VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS, new ToastUtil.a(0, 0, 0, 0), aVar);
                return;
            }
            return;
        }
        List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.as, str);
        if (list != null && !list.isEmpty()) {
            this.ap.clear();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem != null && skuItem.status != 3) {
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "（首次打开面板默认选中）默认选中的sku规格：(%s,%s", skuItem.key, skuItem.desc));
                    this.ap.put(skuItem.key, skuItem);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074YT\u0005\u0007%s", "0", str);
                    this.ap.clear();
                    return;
                }
            }
        }
    }

    private void aN() {
        List list;
        if (!com.android.efix.d.c(new Object[0], this, f21580a, false, 13215).f1422a && this.ap.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, str)) != null && !list.isEmpty()) {
                    SkuItem skuItem = null;
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    int i = 0;
                    while (V2.hasNext()) {
                        SkuItem skuItem2 = (SkuItem) V2.next();
                        if (skuItem2 != null && skuItem2.status != 3) {
                            i++;
                            skuItem = skuItem2;
                        }
                    }
                    if (i == 1) {
                        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "（首次打开面板默认选中）默认选中单sku规格：(%s,%s)", skuItem.key, skuItem.desc));
                        this.ap.put(str, skuItem);
                    }
                }
            }
        }
    }

    private void aO() {
        List list;
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13216).f1422a) {
            return;
        }
        LinkedList<Pair<String, String>> linkedList = this.aw;
        if (linkedList != null && !linkedList.isEmpty() && aP(linkedList)) {
            this.ap.clear();
            Iterator<Pair<String, String>> it = linkedList.iterator();
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                if (next != null) {
                    String str = (String) next.first;
                    String str2 = (String) next.second;
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, str)) != null) {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                        while (true) {
                            if (!V.hasNext()) {
                                break;
                            }
                            SkuItem skuItem = (SkuItem) V.next();
                            if (skuItem != null && skuItem.status != 3 && TextUtils.equals(skuItem.desc, str2)) {
                                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "（非首次打开面板恢复用户选中状态）恢复选中的sku规格：(%s,%s)", skuItem.key, skuItem.desc));
                                this.ap.put(str, skuItem);
                                break;
                            }
                        }
                    }
                }
            }
            return;
        }
        this.ap.clear();
    }

    private boolean aP(LinkedList<Pair<String, String>> linkedList) {
        Map<String, SpecsEntity> specsMap;
        SpecsEntity specsEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{linkedList}, this, f21580a, false, 13217);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && p(skuEntity) && (specsMap = skuEntity.getSpecsMap()) != null) {
                Iterator<Pair<String, String>> it = linkedList.iterator();
                boolean z = true;
                while (it.hasNext()) {
                    Pair<String, String> next = it.next();
                    if (next != null) {
                        String str = (String) next.first;
                        String str2 = (String) next.second;
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && ((specsEntity = (SpecsEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(specsMap, str)) == null || !TextUtils.equals(specsEntity.getValue(), str2))) {
                            z = false;
                        }
                    }
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    private void aQ(Map<String, String> map) {
        String str;
        List list;
        if (!com.android.efix.d.c(new Object[]{map}, this, f21580a, false, 13218).f1422a && map != null && !map.isEmpty()) {
            if (this.ax.n) {
                this.au = true;
            } else if (aR(map)) {
                return;
            } else {
                this.au = true;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aq) >= 1) {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aq, 0);
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (TextUtils.equals(key, str) && !TextUtils.isEmpty(value) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, key)) != null && !list.isEmpty()) {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                        while (true) {
                            if (!V.hasNext()) {
                                break;
                            }
                            SkuItem skuItem = (SkuItem) V.next();
                            if (skuItem != null && skuItem.status != 3 && TextUtils.equals(skuItem.desc, value)) {
                                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "商详sku外露大图选中sku规格：(%s,%s)", skuItem.key, skuItem.desc));
                                this.ap.put(entry.getKey(), skuItem);
                                if (!ba()) {
                                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "商详sku外露大图选中sku规格触发部分售罄");
                                    this.ap.clear();
                                    this.ap.put(entry.getKey(), skuItem);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean aR(Map<String, String> map) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, f21580a, false, 13219);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String str2 = null;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aq) >= 1) {
            str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aq, 0);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        LinkedList<Pair<String, String>> linkedList = this.aw;
        if (linkedList != null) {
            Iterator<Pair<String, String>> it = linkedList.iterator();
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                if (next != null) {
                    String str4 = (String) next.first;
                    String str5 = (String) next.second;
                    if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && TextUtils.equals(str, str4)) {
                        str2 = str5;
                    }
                }
            }
        }
        return TextUtils.equals(str3, str2);
    }

    private void aS() {
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13221).f1422a) {
            return;
        }
        aT(true);
    }

    private void aT(boolean z) {
        SkuItem value;
        List list;
        int i;
        Map<String, SpecsEntity> specsMap;
        SpecsEntity specsEntity;
        SkuItem value2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13223).f1422a) {
            return;
        }
        if (!ba()) {
            this.ap.clear();
        }
        if (z) {
            this.at = null;
            this.au = true;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, str)) != null && !list.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, SkuItem> entry : this.ap.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key) && !TextUtils.equals(key, str) && (value2 = entry.getValue()) != null) {
                        linkedHashMap.put(key, value2);
                    }
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    SkuItem skuItem = (SkuItem) V2.next();
                    if (skuItem != null && skuItem.status != 3) {
                        linkedHashMap.put(str, skuItem);
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
                        boolean z2 = false;
                        while (true) {
                            if (!V3.hasNext()) {
                                break;
                            }
                            SkuEntity skuEntity = (SkuEntity) V3.next();
                            if (p(skuEntity) && (specsMap = skuEntity.getSpecsMap()) != null && !specsMap.isEmpty()) {
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    if (entry2 != null) {
                                        String str2 = (String) entry2.getKey();
                                        SkuItem skuItem2 = (SkuItem) entry2.getValue();
                                        if (!TextUtils.isEmpty(str2) && skuItem2 != null && ((specsEntity = (SpecsEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(specsMap, str2)) == null || !TextUtils.equals(specsEntity.getValue(), skuItem2.desc))) {
                                            z2 = false;
                                            break;
                                        }
                                    }
                                }
                                z2 = true;
                                if (z2) {
                                    skuItem.skuPrice = skuEntity.getSkuPrice();
                                    break;
                                }
                            }
                        }
                        if (z) {
                            if (z2) {
                                i = 0;
                            } else {
                                i = 2;
                            }
                            skuItem.status = i;
                        }
                    }
                }
            }
        }
        for (Map.Entry<String, SkuItem> entry3 : this.ap.entrySet()) {
            if (entry3 != null && (value = entry3.getValue()) != null) {
                value.status = 1;
            }
        }
        aD();
    }

    private void aV(SkuItem skuItem, com.xunmeng.pinduoduo.sku_service.entity.g gVar, String str, SpecsEntity specsEntity) {
        if (!com.android.efix.d.c(new Object[]{skuItem, gVar, str, specsEntity}, this, f21580a, false, 13236).f1422a && gVar != null && !this.d && TextUtils.equals(str, gVar.c) && TextUtils.equals(specsEntity.getKey(), gVar.d)) {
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

    private void aW() {
        Map<String, List<String>> map;
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13245).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bu() && (map = (Map) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(this.h)).h(o.f21590a).h(p.f21591a).j(null)) != null) {
            aX(map);
        } else {
            aY();
        }
    }

    private void aX(Map<String, List<String>> map) {
        List list;
        List list2;
        if (com.android.efix.d.c(new Object[]{map}, this, f21580a, false, 13249).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && (list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, str)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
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

    private void aY() {
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13254).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (p(skuEntity) && skuEntity.getHotSale() == 1 && !TextUtils.isEmpty(skuEntity.getSku_id())) {
                arrayList.add(skuEntity.getSku_id());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String str = null;
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V2.hasNext()) {
            String str2 = (String) V2.next();
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, str2);
            if (list != null && !list.isEmpty()) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                int i = 0;
                while (V3.hasNext()) {
                    SkuItem skuItem = (SkuItem) V3.next();
                    if (skuItem != null && skuItem.status != 3) {
                        i++;
                    }
                }
                if (i > 1 || (com.xunmeng.pinduoduo.sku_checkout.i.a.bg() && com.xunmeng.pinduoduo.aop_defensor.l.u(this.an) == 1)) {
                    str = str2;
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V4.hasNext()) {
            aZ(str, (String) V4.next());
        }
    }

    private void aZ(String str, String str2) {
        List list;
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f21580a, false, 13267).f1422a && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.as, str2)) != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem != null && TextUtils.equals(skuItem.key, str)) {
                    skuItem.setHotItem(true);
                    EventTrackSafetyUtils.with(this.ax.bq()).pageElSn(4699537).append("spec_text", skuItem.desc).impr().track();
                    return;
                }
            }
        }
    }

    private void az() {
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13197).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.entity.a.g j = com.xunmeng.pinduoduo.sku.n.t.j(this.h);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ae() && j != null && !TextUtils.isEmpty(j.f15793a)) {
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, j.f15793a);
            if (list != null && !list.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    SkuItem skuItem = (SkuItem) V.next();
                    if (skuItem != null) {
                        skuItem.isAfterDisCountPriceShow = true;
                    }
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xr", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xp", "0");
    }

    private boolean ba() {
        List list;
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13276);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator<Map.Entry<String, SkuItem>> it = this.ap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, SkuItem> next = it.next();
            SkuItem value = next.getValue();
            if (TextUtils.isEmpty(next.getKey()) || value == null || value.status == 3) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Zn", "0");
                it.remove();
            }
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (p(skuEntity)) {
                String sku_id = skuEntity.getSku_id();
                if (!TextUtils.isEmpty(sku_id) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.as, sku_id)) != null && !list.isEmpty()) {
                    Iterator<Map.Entry<String, SkuItem>> it2 = this.ap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!list.contains(it2.next().getValue())) {
                                z = false;
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Zt", "0");
        return false;
    }

    private String bb(SkuEntity skuEntity, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, str}, this, f21580a, false, 13323);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(skuEntity.getThumb_url())) {
            return skuEntity.getThumb_url();
        }
        return str;
    }

    private void bc(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13326).f1422a) {
            return;
        }
        if (!z && this.ao != null) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.an);
        SkuEntity[] skuEntityArr = new SkuEntity[u];
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            int previewPriority = skuEntity.getPreviewPriority();
            if (previewPriority < com.xunmeng.pinduoduo.aop_defensor.l.u(this.an) && skuEntityArr[previewPriority] == null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) {
                skuEntityArr[previewPriority] = skuEntity;
            }
        }
        this.ao = new ArrayList();
        for (int i = 0; i < u; i++) {
            SkuEntity skuEntity2 = skuEntityArr[i];
            if (skuEntity2 != null) {
                this.ao.add(skuEntity2);
            }
        }
    }

    private List<String> bd() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13328);
        if (c.f1422a) {
            return (List) c.b;
        }
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<String, SkuItem> entry : this.ap.entrySet()) {
            if (entry != null && !TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null) {
                linkedList.add(entry.getKey());
            }
        }
        return linkedList;
    }

    private String be(SkuEntity skuEntity, boolean z, SkuEntity skuEntity2) {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, new Byte(z ? (byte) 1 : (byte) 0), skuEntity2}, this, f21580a, false, 13329);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (skuEntity == null || (specs = skuEntity.getSpecs()) == null || specs.isEmpty()) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
        while (V.hasNext()) {
            SpecsEntity specsEntity = (SpecsEntity) V.next();
            if (specsEntity != null && (!z || skuEntity2 != null || this.ap.get(specsEntity.getKey()) != null)) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(specsEntity.getSpec_value());
            }
        }
        return sb.toString();
    }

    private JSONObject bf(CreateOrderRequest createOrderRequest) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{createOrderRequest}, this, f21580a, false, 13369);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(createOrderRequest));
            if (this.e.au("receive_method_none", 0) != 1 && (aVar = this.e.z) != null) {
                String str = aVar.e;
                String str2 = aVar.d;
                if (str2 != null && com.xunmeng.pinduoduo.aop_defensor.l.m(com.xunmeng.pinduoduo.aop_defensor.l.l(str2)) != 0) {
                    jSONObject.put(str, com.xunmeng.pinduoduo.aop_defensor.l.l(str2));
                }
            }
        } catch (JSONException e) {
            Logger.e("SkuCheckModel", e);
        }
        return jSONObject;
    }

    private void bg(com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.c cVar) {
        if (com.android.efix.d.c(new Object[]{bVar, cVar}, this, f21580a, false, 13376).f1422a) {
            return;
        }
        cVar.i = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(q.f21592a).h(r.f21593a).j(null);
    }

    private void bh(com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g gVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.c cVar) {
        if (com.android.efix.d.c(new Object[]{gVar, cVar}, this, f21580a, false, 13377).f1422a) {
            return;
        }
        cVar.j = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(gVar).h(s.f21594a).j(null);
    }

    private static void bi(com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.c cVar) {
        if (com.android.efix.d.c(new Object[]{aVar, cVar}, null, f21580a, true, 13379).f1422a || aVar == null) {
            return;
        }
        cVar.l("lite_contract_code", aVar.b);
    }

    private JsonObject bj() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13388);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        JsonObject jsonObject = new JsonObject();
        if (this.e.M) {
            str = "1";
        } else {
            str = "0";
        }
        jsonObject.addProperty("hmt_conso_tip_not_use", str);
        return jsonObject;
    }

    private String bl() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13394);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = this.e.F;
        if (TextUtils.isEmpty(str)) {
            return com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.e();
        }
        return str;
    }

    private String bm(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, f21580a, false, 13403);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("encrypt_entity", str);
            jSONObject.put("encrypt_token", str2);
            jSONObject.put("action_type", 0);
            return jSONObject.toString();
        } catch (Exception e) {
            Logger.logE("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            return com.pushsdk.a.d;
        }
    }

    public Set<String> A() {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13316);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet(com.xunmeng.pinduoduo.aop_defensor.l.u(this.an));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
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

    public SkuEntity C(Map<String, SkuItem> map, boolean z) {
        List<SpecsEntity> specs;
        boolean z2;
        SkuItem skuItem;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13332);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        if (map == null || map.isEmpty() || this.an.isEmpty()) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && (specs = skuEntity.getSpecs()) != null && !specs.isEmpty() && ((skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) || !z)) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                while (true) {
                    if (V2.hasNext()) {
                        SpecsEntity specsEntity = (SpecsEntity) V2.next();
                        if (specsEntity != null) {
                            String key = specsEntity.getKey();
                            if (!TextUtils.isEmpty(key) && (skuItem = (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.h(map, key)) != null && !TextUtils.equals(skuItem.desc, specsEntity.getValue())) {
                                z2 = false;
                                break;
                            }
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
                if (z2) {
                    return skuEntity;
                }
            }
        }
        return null;
    }

    public List<SkuItem> D(int i, boolean z) {
        List<String> bd;
        List<SkuEntity> list;
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13335);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (z) {
            bd = s();
        } else {
            bd = bd();
        }
        if (bd == null || bd.isEmpty() || (list = this.ao) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= i || i < 0 || (skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ao, i)) == null) {
            return null;
        }
        return (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.as, skuEntity.getSku_id());
    }

    public boolean E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13336);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.ap.isEmpty()) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.an) == 1 && this.aq.isEmpty();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && this.ap.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    public int F() {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13338);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str)) {
                if (this.ap.get(str) == null) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public SkuEntity G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13348);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && skuEntity.getQuantity() > 0 && skuEntity.getIs_onsale() == 1) {
                return skuEntity;
            }
        }
        return null;
    }

    public boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13352);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.b && com.xunmeng.pinduoduo.aop_defensor.l.u(this.an) == 1;
    }

    public SkuEntity I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13353);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        if (H()) {
            return (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.an, 0);
        }
        return null;
    }

    public SkuSrvItem J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13356);
        if (c.f1422a) {
            return (SkuSrvItem) c.b;
        }
        List<SkuSrvItem> list = this.av;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.av);
            while (V.hasNext()) {
                SkuSrvItem skuSrvItem = (SkuSrvItem) V.next();
                if (skuSrvItem != null && skuSrvItem.getStatus() == 1) {
                    return skuSrvItem;
                }
            }
        }
        return null;
    }

    public void K(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f21580a, false, 13359).f1422a) {
            return;
        }
        this.c = j;
        if (!TextUtils.isEmpty(this.e.e) && this.e.i != j) {
            this.e.i = j;
            this.e.aO(1004);
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "用户更新商品数量刷新，当前数量为:" + j);
            this.ax.H();
        }
    }

    public void L(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f21580a, false, 13360).f1422a) {
            return;
        }
        this.c = j;
        if (!TextUtils.isEmpty(this.e.e) && this.e.i != j) {
            this.e.i = j;
            this.e.aO(1004);
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "用户更新商品数量，不刷新，当前数量为:" + j);
        }
    }

    public void M(com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.b> hVar) {
        if (com.android.efix.d.c(new Object[]{hVar}, this, f21580a, false, 13362).f1422a) {
            return;
        }
        String json = JSONFormatUtils.toJson(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.y(this.e));
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.r()).params(json).header(com.xunmeng.pinduoduo.aj.c.b()).callback(hVar).build().execute();
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "以旧换新创单相关参数:" + json);
    }

    public void N(com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.c> hVar) {
        if (com.android.efix.d.c(new Object[]{hVar}, this, f21580a, false, 13365).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>(4);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = this.e.B;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000750v", "0");
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "evaluation_id", aVar.d);
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.s()).params(hashMap).header(com.xunmeng.pinduoduo.aj.c.b()).callback(hVar).build().execute();
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "开始查询以旧换新订单状态 evaluation_id:" + aVar.d);
    }

    public void O(com.xunmeng.pinduoduo.pay_core.error.h<OrderResponse> hVar) {
        if (com.android.efix.d.c(new Object[]{hVar}, this, f21580a, false, 13368).f1422a) {
            return;
        }
        JSONObject bf = bf(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.z(this, this.e));
        HttpCall.get().method("post").url(bl()).params(bf.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(hVar).build().execute();
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "创单相关参数:" + bf);
    }

    public void P(Boolean bool, JSONObject jSONObject, com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.checkout_core.data.d.a> hVar) {
        if (com.android.efix.d.c(new Object[]{bool, jSONObject, hVar}, this, f21580a, false, 13371).f1422a) {
            return;
        }
        CreateOrderRequest z = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.z(this, this.e);
        z.setPrepayRequest((JsonElement) JSONFormatUtils.fromJson(jSONObject, JsonElement.class));
        z.setNeedExecutePrepay(bool);
        JSONObject bf = bf(z);
        HttpCall.get().method("post").url(bk()).params(bf.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(hVar).build().execute();
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "创单相关参数:" + bf);
    }

    public void Q(CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> commonCallback, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar) {
        if (com.android.efix.d.c(new Object[]{commonCallback, bVar}, this, f21580a, false, 13373).f1422a) {
            return;
        }
        String c = com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.c();
        bVar.k = this.e.I;
        this.e.aO(0);
        HttpCall.get().method("post").url(c).params(JSONFormatUtils.toJson(bVar)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(commonCallback).build().execute();
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "创单前刷新请求morgan接口(url:" + c + ")");
    }

    public void R(com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> hVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.a aVar) {
        if (com.android.efix.d.c(new Object[]{hVar, aVar}, this, f21580a, false, 13375).f1422a) {
            return;
        }
        String d = com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.d();
        this.e.aO(0);
        HttpCall.get().method("post").url(d).params(JSONFormatUtils.toJson(aVar)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(hVar).build().execute();
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "创单后刷新请求morgan接口(url:" + d + ")");
    }

    public void U(Bundle bundle, CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> commonCallback, boolean z) {
        if (com.android.efix.d.c(new Object[]{bundle, commonCallback, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13381).f1422a) {
            return;
        }
        String X = X();
        V(X, bundle, commonCallback, z);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ar() && !TextUtils.isEmpty(am) && !com.xunmeng.pinduoduo.aop_defensor.l.R(am, X)) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "极速付sku面板渲染请求morgan请求与请求比对不一致 params:" + X + " preParams:" + am);
            com.xunmeng.pinduoduo.sku.n.u.L(X, am);
        }
        T(null);
        this.e.O = null;
    }

    public void V(String str, Bundle bundle, CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> commonCallback, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, bundle, commonCallback, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13383).f1422a) {
            return;
        }
        String c = com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.c();
        long j = -1;
        if (z) {
            j = com.xunmeng.pinduoduo.sku_checkout.i.c.a();
        }
        HttpCall.Builder callback = HttpCall.get().method("post").url(c).requestTimeout(j).params(str).header(com.xunmeng.pinduoduo.aj.c.b()).callback(commonCallback);
        if (bundle != null) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "极速付sku面板渲染发起接口，使用预请求");
            com.xunmeng.pinduoduo.router.preload.d.b(bundle, callback);
        } else {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "极速付sku面板渲染发起接口");
            callback.build().execute();
        }
        if (this.ax.j != null) {
            this.ax.j.h();
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "极速付sku面板渲染请求morgan接口(url:" + c + ", params:" + str + ")");
    }

    public String W(JsonObject jsonObject, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonObject, str}, this, f21580a, false, 13384);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (jsonObject == null) {
            return null;
        }
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                return jsonElement.getAsString();
            }
        } catch (Exception e) {
            Logger.e("SkuCheckModel", e);
        }
        return null;
    }

    public String Y(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f21580a, false, 13386);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.ax.cg(str);
    }

    public void Z() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13390).f1422a) {
            return;
        }
        SkuEntity y = y();
        if (y == null) {
            this.ax.bn();
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "用户选中sku刷新（重复选中相同sku仍然刷新）");
        this.e.e = y.getSku_id();
        boolean equals = TextUtils.equals(y.getGoods_id(), this.e.d);
        if (!equals) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.h("商详穿越选取了不同的goods：last %s,cur %s", this.e.d, y.getGoods_id()));
        }
        this.e.d = y.getGoods_id();
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.e;
        if (equals) {
            i = 1003;
        } else {
            i = 1027;
        }
        bVar.aO(i);
        this.ax.H();
    }

    public void aa(CMTCallback<FavMallResponse> cMTCallback, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{cMTCallback, str, str2, str3, str4}, this, f21580a, false, 13392).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", str).put("like_from", str2).put("batch_sn", str3).put("merchant_tag", str4);
        } catch (JSONException e) {
            Logger.e("SkuCheckModel", e);
        }
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.i()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    public LinkedList<Pair<String, String>> ab() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13396);
        if (c.f1422a) {
            return (LinkedList) c.b;
        }
        if (this.ap.isEmpty()) {
            return null;
        }
        LinkedList<Pair<String, String>> linkedList = new LinkedList<>();
        for (Map.Entry<String, SkuItem> entry : this.ap.entrySet()) {
            String key = entry.getKey();
            SkuItem value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null && !TextUtils.isEmpty(value.desc)) {
                linkedList.add(new Pair<>(key, value.desc));
            }
        }
        return linkedList;
    }

    public void ac(CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.c> commonCallback) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.d dVar;
        String str;
        if (!com.android.efix.d.c(new Object[]{commonCallback}, this, f21580a, false, 13399).f1422a && (dVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.d) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(g.f21583a).h(h.f21584a).j(null)) != null) {
            String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.b(dVar).h(i.f21585a).h(j.f21586a).h(k.f21587a).j(null);
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.a aVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dVar).h(l.f21588a).j(null);
            String str3 = com.pushsdk.a.d;
            if (aVar != null) {
                str3 = aVar.b;
                str = aVar.c;
            } else {
                str = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String bm = bm(str3, str);
                HttpCall.get().method("post").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.b() + str2).params(bm).header(com.xunmeng.pinduoduo.aj.c.b()).callback(commonCallback).build().execute();
            }
        }
    }

    public void ad(AddressEntity addressEntity, com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.checkout_core.data.address.c> hVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{addressEntity, hVar}, this, f21580a, false, 13405).f1422a) {
            return;
        }
        String n = com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.n();
        OrderResponse orderResponse = this.e.o;
        if (orderResponse != null) {
            str = orderResponse.order_sn;
        } else {
            str = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("address_id", addressEntity.getAddress_id());
            jSONObject.put("address_snapshot_id", addressEntity.getAddressSnapshotId());
            jSONObject.put("order_sn", str);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").url(n).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(hVar).build().execute();
    }

    public String ae() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13407);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsMallEntity l = com.xunmeng.pinduoduo.sku.n.t.l(this.h);
        if (l == null) {
            return null;
        }
        return l.getMallName();
    }

    public SkuEntity aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13409);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        if (this.e.k) {
            if (y() != null) {
                return y();
            }
            String str = this.e.e;
            if (!TextUtils.isEmpty(str)) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(af());
                while (V.hasNext()) {
                    SkuEntity skuEntity = (SkuEntity) V.next();
                    if (skuEntity != null && !TextUtils.isEmpty(skuEntity.getSku_id()) && TextUtils.equals(str, skuEntity.getSku_id())) {
                        return skuEntity;
                    }
                }
            }
        }
        return y();
    }

    public String ak() {
        SkuEntity aj;
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13411);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.ax.cn() && (aj = aj()) != null) {
            if (this.d) {
                i = 1;
            } else {
                i = 2;
            }
            List<com.xunmeng.pinduoduo.sku_service.entity.m> skuGroupEntity = aj.getSkuGroupEntity();
            if (skuGroupEntity != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(skuGroupEntity);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.sku_service.entity.m mVar = (com.xunmeng.pinduoduo.sku_service.entity.m) V.next();
                    if (mVar != null && i == mVar.b) {
                        return String.valueOf(mVar.f21753a);
                    }
                }
            }
        }
        return this.e.f;
    }

    public boolean j(com.xunmeng.pinduoduo.goods.model.aa aaVar, GoodsDetailTransition goodsDetailTransition, Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar, goodsDetailTransition, map}, this, f21580a, false, 13196);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        this.g = goodsDetailTransition;
        this.h = aaVar;
        boolean aB = aB(aaVar, goodsDetailTransition);
        aH(map);
        aA();
        az();
        return aB;
    }

    public void k(boolean z, a.C0860a c0860a) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), c0860a}, this, f21580a, false, 13202).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = this.e.B;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Yp", "0");
            return;
        }
        if (z) {
            aVar.b = c0860a;
        } else {
            aVar.b = null;
        }
        SkuEntity y = y();
        a.C0860a c0860a2 = aVar.b;
        if (!aVar.i()) {
            if (y == null) {
                com.xunmeng.pinduoduo.sku_checkout.g.a aVar2 = this.ax;
                aVar2.bK(com.xunmeng.pinduoduo.sku_checkout.i.d.a(aVar2.aZ()));
            } else {
                this.ax.bL(this.e.ax());
            }
        } else if (c0860a2 != null && !TextUtils.isEmpty(c0860a2.c)) {
            EventTrackSafetyUtils.with(this.ax.bq()).pageElSn(5881525).click().track();
            this.ax.bK(c0860a2.c);
        } else {
            this.ax.bL(this.e.ax());
        }
        this.ax.bX(aVar);
    }

    public void l(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f21580a, false, 13203).f1422a && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, str);
            SkuItem skuItem = null;
            if (list != null && !list.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (true) {
                    if (!V.hasNext()) {
                        break;
                    }
                    SkuItem skuItem2 = (SkuItem) V.next();
                    if (skuItem2 != null && TextUtils.equals(skuItem2.key, str) && TextUtils.equals(skuItem2.desc, str2)) {
                        skuItem = skuItem2;
                        break;
                    }
                }
            }
            if (skuItem != null && skuItem.status != 1 && skuItem.status != 3 && skuItem.status == 0) {
                this.ap.put(skuItem.key, skuItem);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "强制选中了推荐的sku规格：(%s,%s),当前已选择规格为：%s", skuItem.key, skuItem.desc, aG()));
                if (!ba()) {
                    this.ap.clear();
                    this.ap.put(skuItem.key, skuItem);
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "强制选中了推荐的sku规格：(%s,%s),当前已选择规格为：%s（触发部分售罄逻辑，清空其他已选中的状态）", skuItem.key, skuItem.desc, aG()));
                }
                aS();
            }
        }
    }

    public void m(SkuItem skuItem, Boolean bool) {
        if (!com.android.efix.d.c(new Object[]{skuItem, bool}, this, f21580a, false, 13204).f1422a && skuItem != null && skuItem.status != 2 && skuItem.status != 3) {
            if (bool == null) {
                if (skuItem.status == 0) {
                    this.ap.put(skuItem.key, skuItem);
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "用户选中了sku规格：(%s,%s),当前已选择规格为：%s", skuItem.key, skuItem.desc, aG()));
                    if (!ba()) {
                        this.ap.clear();
                        this.ap.put(skuItem.key, skuItem);
                        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "用户选中了sku规格：(%s,%s),当前已选择规格为：%s（触发部分售罄逻辑，清空其他已选中的状态）", skuItem.key, skuItem.desc, aG()));
                    }
                } else if (skuItem.status == 1) {
                    if (!aF()) {
                        this.ap.remove(skuItem.key);
                        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "用户取消选中了sku规格：(%s,%s),当前已选择规格为：%s", skuItem.key, skuItem.desc, aG()));
                    } else {
                        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "【屏蔽操作】用户取消选中了sku规格：(%s,%s),当前已选择规格为：%s", skuItem.key, skuItem.desc, aG()));
                    }
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                this.ap.put(skuItem.key, skuItem);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "强制选中了sku规格：(%s,%s),当前已选择规格为：%s", skuItem.key, skuItem.desc, aG()));
                if (!ba()) {
                    this.ap.clear();
                    this.ap.put(skuItem.key, skuItem);
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "强制选中了sku规格：(%s,%s),当前已选择规格为：%s（触发部分售罄逻辑，清空其他已选中的状态）", skuItem.key, skuItem.desc, aG()));
                }
            } else if (!aF()) {
                this.ap.remove(skuItem.key);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "强制取消选中了sku规格：(%s,%s),当前已选择规格为：%s", skuItem.key, skuItem.desc, aG()));
            } else {
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "【屏蔽操作】强制取消选中了sku规格：(%s,%s),当前已选择规格为：%s", skuItem.key, skuItem.desc, aG()));
            }
            aS();
            aE();
        }
    }

    public String n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13211);
        if (c.f1422a) {
            return (String) c.b;
        }
        Postcard postcard = this.ay;
        if (postcard != null) {
            return postcard.getOcValue("_oc_locationId");
        }
        return null;
    }

    public void o() {
        List list;
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13242).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (p(skuEntity) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.as, skuEntity.getSku_id())) != null && !list.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    SkuItem skuItem = (SkuItem) V2.next();
                    if (skuItem != null) {
                        skuItem.status = 0;
                    }
                }
            }
        }
    }

    public boolean p(SkuEntity skuEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, f21580a, false, 13282);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return skuEntity != null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0;
    }

    public boolean q(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f21580a, false, 13287);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null && TextUtils.equals(str, skuEntity.getSku_id()) && p(skuEntity)) {
                return true;
            }
        }
        return false;
    }

    public void r(List<SkuItem> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f21580a, false, 13292).f1422a) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            this.ap.clear();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem != null && !TextUtils.isEmpty(skuItem.key)) {
                    this.ap.put(skuItem.key, skuItem);
                }
            }
        } else {
            this.ap.clear();
        }
        aS();
    }

    public void u(boolean z) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13296).f1422a) {
            return;
        }
        for (List<SkuItem> list : this.ar.values()) {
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

    public int v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13300);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.sku.n.k.L(this.ar);
    }

    public SkuEntity y() {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13308);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        SkuEntity skuEntity = this.at;
        if (skuEntity != null) {
            return skuEntity;
        }
        if (this.ap.isEmpty() && this.aq.isEmpty()) {
            return I();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && this.ap.get(str) == null) {
                return null;
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (true) {
            if (!V2.hasNext()) {
                break;
            }
            SkuEntity skuEntity2 = (SkuEntity) V2.next();
            if (skuEntity2 != null && (specs = skuEntity2.getSpecs()) != null) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                boolean z = false;
                while (V3.hasNext()) {
                    SpecsEntity specsEntity = (SpecsEntity) V3.next();
                    if (specsEntity != null) {
                        String key = specsEntity.getKey();
                        SkuItem skuItem = this.ap.get(key);
                        if (!TextUtils.isEmpty(key) && skuItem != null) {
                            z = TextUtils.equals(specsEntity.getValue(), skuItem.desc);
                            if (!z) {
                                break;
                            }
                        }
                    }
                    z = false;
                }
                if (z) {
                    this.at = skuEntity2;
                    break;
                }
            }
        }
        return this.at;
    }

    public List<String> z(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13312);
        if (c.f1422a) {
            return (List) c.b;
        }
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str)) {
                SkuItem skuItem = this.ap.get(str);
                if (z) {
                    if (skuItem != null) {
                        linkedList.add(skuItem.desc);
                    }
                } else if (skuItem == null) {
                    linkedList.add(str);
                }
            }
        }
        return linkedList;
    }

    private void aU() {
        boolean z;
        char c = 0;
        if (com.android.efix.d.c(new Object[0], this, f21580a, false, 13229).f1422a) {
            return;
        }
        if (!this.ap.isEmpty()) {
            this.ap.clear();
        }
        if (!this.aq.isEmpty()) {
            this.aq.clear();
        }
        if (!this.ar.isEmpty()) {
            this.ar.clear();
        }
        if (!this.as.isEmpty()) {
            this.as.clear();
        }
        com.xunmeng.pinduoduo.sku_service.entity.g gVar = null;
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aZ()) {
            gVar = (com.xunmeng.pinduoduo.sku_service.entity.g) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).h(n.f21589a).j(null);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.an);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (skuEntity != null) {
                List<SpecsEntity> specs = skuEntity.getSpecs();
                String sku_id = skuEntity.getSku_id();
                int i = 2;
                char c2 = 1;
                if (specs != null && !specs.isEmpty() && !TextUtils.isEmpty(sku_id)) {
                    LinkedList linkedList = new LinkedList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.as, sku_id, linkedList);
                    HashMap hashMap = new HashMap(com.xunmeng.pinduoduo.aop_defensor.l.u(specs));
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                    while (V2.hasNext()) {
                        SpecsEntity specsEntity = (SpecsEntity) V2.next();
                        if (specsEntity == null) {
                            Object[] objArr = new Object[i];
                            objArr[c] = sku_id;
                            objArr[c2] = skuEntity.getGoods_id();
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074YX\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                        } else {
                            String key = specsEntity.getKey();
                            String value = specsEntity.getValue();
                            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, key, specsEntity);
                                if (!this.aq.contains(key)) {
                                    this.aq.add(key);
                                }
                                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, key);
                                if (list == null) {
                                    list = new LinkedList();
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.ar, key, list);
                                }
                                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                                while (true) {
                                    if (V3.hasNext()) {
                                        SkuItem skuItem = (SkuItem) V3.next();
                                        if (skuItem != null) {
                                            Iterator it = V3;
                                            if (TextUtils.equals(skuItem.desc, value)) {
                                                aV(skuItem, gVar, sku_id, specsEntity);
                                                linkedList.add(skuItem);
                                                z = true;
                                                break;
                                            }
                                            V3 = it;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                }
                                if (!z) {
                                    SkuItem skuItem2 = new SkuItem();
                                    skuItem2.key = key;
                                    skuItem2.desc = value;
                                    skuItem2.displayDesc = value;
                                    skuItem2.status = 3;
                                    skuItem2.singleUnitPrice = skuEntity.getNormalSkuUnitPrice();
                                    skuItem2.groupUnitPrice = skuEntity.getGroupSkuUnitPrice();
                                    skuItem2.skuPrice = skuEntity.getSkuPrice();
                                    aV(skuItem2, gVar, sku_id, specsEntity);
                                    list.add(skuItem2);
                                    linkedList.add(skuItem2);
                                }
                            } else {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00074YY\u0005\u0007%s\u0005\u0007%s", "0", sku_id, skuEntity.getGoods_id());
                            }
                            c = 0;
                            i = 2;
                            c2 = 1;
                        }
                    }
                    skuEntity.setSpecsMap(hashMap);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074YW\u0005\u0007%s\u0005\u0007%s", "0", sku_id, skuEntity.getGoods_id());
                }
                c = 0;
            }
        }
        o();
        aW();
    }

    private String bk() {
        return this.e.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int B(List<com.xunmeng.pinduoduo.sku_checkout.entity.r> list, String str, boolean z) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21580a, false, 13319);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.an.isEmpty()) {
            list.add(new com.xunmeng.pinduoduo.sku_checkout.entity.r(str, com.pushsdk.a.d, null));
            return 0;
        }
        List<String> bd = bd();
        if (bd.isEmpty()) {
            bd = s();
            i = !z ? 1 : 0;
            if (bd.isEmpty()) {
                return -1;
            }
        } else {
            i = 0;
        }
        SkuEntity[] skuEntityArr = new SkuEntity[2];
        if (i == 0) {
            LinkedList linkedList = new LinkedList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aq);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (!bd.contains(str2)) {
                    linkedList.add(str2);
                }
            }
            if (!linkedList.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(linkedList);
                while (V2.hasNext()) {
                    List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ar, (String) V2.next());
                    if (list2 != null && !list2.isEmpty()) {
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                        while (true) {
                            if (!V3.hasNext()) {
                                break;
                            }
                            SkuItem skuItem = (SkuItem) V3.next();
                            if (skuItem.status == 0) {
                                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckModel", "点击sku大图模式进行选中之后强制选中其他规格,当前选中规格:" + skuItem.desc);
                                m(skuItem, true);
                                break;
                            }
                        }
                    }
                    if (skuEntityArr[0] != null) {
                        break;
                    }
                }
            }
            bd();
        }
        bc(false);
        List<SkuEntity> list3 = this.ao;
        if (list3 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074ZX", "0");
            list3 = this.an;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list3); i3++) {
            SkuEntity skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, i3);
            if (skuEntity != null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) {
                list.add(new com.xunmeng.pinduoduo.sku_checkout.entity.r(bb(skuEntity, str), be(skuEntity, i ^ 1, skuEntityArr[0]), skuEntity));
                if (y() == skuEntity || (skuEntityArr[0] != null && skuEntityArr[0] == skuEntity)) {
                    i2 = i3;
                }
            }
        }
        if (i != 0) {
            return -1;
        }
        return i2;
    }

    public String X() {
        String str;
        String str2;
        boolean z;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String str3;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21580a, false, 13385);
        if (c.f1422a) {
            return (String) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar = this.e.p;
        String str4 = null;
        if (aVar != null) {
            str = aVar.f;
        } else {
            str = null;
        }
        if (aVar != null) {
            str2 = aVar.g;
        } else {
            str2 = null;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aQ()) {
            JsonObject aL = this.e.aL();
            if (TextUtils.isEmpty(str)) {
                str = W(aL, "address_id");
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = W(aL, "address_snapshot_id");
            }
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.c cVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.c(this.e.k, com.aimi.android.common.auth.b.g(), this.e.d, ak(), this.e.e, this.e.i, 1, str, str2, this.e.h, this.e.az(), this.e.aA(), this.e.aB(), this.e.aI(), com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.F(), this.e.aJ(), this.e.aD(), this.e.aL(), com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.t(this.e.aP()));
        cVar.f = 1021;
        cVar.g = Build.MODEL;
        cVar.k(bj());
        if (y() != null) {
            z = true;
        } else {
            z = false;
        }
        cVar.c = z;
        bg(this.e.x, cVar);
        bh(this.e.y, cVar);
        S(this.e.B, cVar);
        bi(this.e.C, cVar);
        cVar.d = com.xunmeng.pinduoduo.sku_checkout.checkout.b.az.e(this.e, this, false);
        cVar.e = this.e.K;
        cVar.f = this.e.I;
        if (this.e.k && this.h != null) {
            SkuEntity aj = aj();
            if (this.h.v() != null) {
                str3 = String.valueOf(this.h.v().d);
            } else {
                str3 = null;
            }
            if (aj != null && aj.getTransmission() != null) {
                JsonElement jsonElement3 = aj.getTransmission().f21752a;
                jsonElement = aj.getTransmission().b;
                String str5 = str3;
                jsonElement2 = jsonElement3;
                str4 = str5;
            } else {
                jsonElement = null;
                str4 = str3;
                jsonElement2 = jsonElement;
            }
        } else {
            GoodsEntity goodsEntity = (GoodsEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).h(t.f21595a).j(null);
            if (goodsEntity != null) {
                jsonElement2 = null;
                str4 = String.valueOf(goodsEntity.getMin_on_sale_group_price());
                jsonElement = null;
            } else {
                jsonElement = null;
                jsonElement2 = jsonElement;
            }
        }
        cVar.m("min_on_sale_group_price", str4);
        if (!this.e.k) {
            jsonElement = this.e.aR();
        }
        cVar.n(jsonElement);
        if (!this.e.k) {
            jsonElement2 = this.e.aQ();
        }
        cVar.b = jsonElement2;
        cVar.h = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.k(this.e);
        this.e.aO(0);
        return JSONFormatUtils.toJson(cVar);
    }

    public d(com.xunmeng.pinduoduo.sku_checkout.g.a aVar) {
        this.ax = aVar;
    }

    public static void T(String str) {
        am = str;
    }

    public void w(LinkedList<Pair<String, String>> linkedList) {
        this.aw = linkedList;
    }

    public List<SkuEntity> af() {
        return this.an;
    }

    public List<SkuEntity> ag() {
        return this.ao;
    }

    public LinkedHashMap<String, SkuItem> ah() {
        return this.ap;
    }

    public Map<String, List<SkuItem>> ai() {
        return this.as;
    }

    public List<String> s() {
        return this.aq;
    }

    public Map<String, List<SkuItem>> t() {
        return this.ar;
    }

    public Map<String, SkuItem> x() {
        return this.ap;
    }
}
