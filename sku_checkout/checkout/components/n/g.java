package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import android.app.Activity;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.goods.model.z;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.b;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21377a;
    private List<SkuEntity> ai;
    private SkuSection.NewMultiChoose ao;
    public q b;
    public Activity c;
    public SkuEntity d;
    public aa e;
    public CharSequence f;
    public z n;
    private List<SkuEntity> ah = new ArrayList();
    private LinkedHashMap<String, SkuItem> aj = new LinkedHashMap<>();
    private List<String> ak = new ArrayList();
    private Map<String, List<SkuItem>> al = new HashMap(16);
    private Map<String, List<SkuItem>> am = new HashMap(16);
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b an = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b();
    public long g = 1;
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;
    public long k = -1;
    public int l = 0;
    public boolean m = false;
    private List<a> ap = new LinkedList();

    private String aA(SkuEntity skuEntity, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, str}, this, f21377a, false, 13109);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(skuEntity.getThumb_url())) {
            return skuEntity.getThumb_url();
        }
        return str;
    }

    private String aB(SkuEntity skuEntity, boolean z, SkuEntity skuEntity2) {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, new Byte(z ? (byte) 1 : (byte) 0), skuEntity2}, this, f21377a, false, 13112);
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
            if (specsEntity != null && (!z || skuEntity2 != null || this.aj.get(specsEntity.getKey()) != null)) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(specsEntity.getSpec_value());
            }
        }
        return sb.toString();
    }

    private String aC(SkuEntity skuEntity) {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, f21377a, false, 13121);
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
            if (specsEntity != null) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(specsEntity.getSpec_key());
                sb.append(":");
                sb.append(specsEntity.getSpec_value());
            }
        }
        return sb.toString();
    }

    private CharSequence aD(SkuEntity skuEntity, boolean z, boolean z2) {
        long group_price;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f21377a, false, 13122);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (skuEntity == null) {
            return com.pushsdk.a.d;
        }
        if (z) {
            group_price = skuEntity.getOld_group_price();
        } else {
            group_price = skuEntity.getGroup_price();
        }
        if (z2) {
            group_price *= this.g;
        }
        return SourceReFormat.regularFormatPrice(group_price);
    }

    private String aF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13140);
        if (c.f1422a) {
            return (String) c.b;
        }
        GroupEntity b = com.xunmeng.pinduoduo.sku.n.t.b(this.e, false);
        if (b == null) {
            return com.pushsdk.a.d;
        }
        return b.getGroup_id();
    }

    private String aG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13141);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.an.aI();
    }

    private int aH() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13142);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.an.aA();
    }

    private List<JSONObject> aI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13143);
        if (c.f1422a) {
            return (List) c.b;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (a aVar : this.ap) {
                JSONObject jSONObject = new JSONObject(JSONFormatUtils.toJson(aVar.f21380a));
                jSONObject.put("select_number", aVar.b);
                arrayList.add(jSONObject);
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    private String aJ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13144);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 != null) {
            return a2.getDetailToOrderUrl();
        }
        return null;
    }

    private int aK() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13145);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 != null) {
            return a2.getCheckQuantity();
        }
        return 0;
    }

    private void aq(com.xunmeng.pinduoduo.sku_checkout.d.d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, f21377a, false, 12952).f1422a) {
            return;
        }
        this.ah = dVar.af();
        this.ai = dVar.ag();
        this.aj = dVar.ah();
        this.ak = dVar.s();
        this.al = dVar.t();
        this.am = dVar.ai();
        this.e = dVar.h;
        this.an = dVar.e;
        this.n = dVar.i;
        this.ao = o();
        this.f = ar();
    }

    private CharSequence ar() {
        List<SkuSection.DefaultBottomDisplayItem> list;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 12959);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        SkuSection.NewMultiChoose newMultiChoose = this.ao;
        if (newMultiChoose != null) {
            list = newMultiChoose.getDefaultBottomDisplayItems();
        } else {
            list = null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuSection.DefaultBottomDisplayItem defaultBottomDisplayItem = (SkuSection.DefaultBottomDisplayItem) V.next();
                SpannableString spannableString = new SpannableString(defaultBottomDisplayItem.getTxt());
                spannableString.setSpan(new v.a(ScreenUtil.dip2px(defaultBottomDisplayItem.getFont()), com.xunmeng.pinduoduo.util.r.b(defaultBottomDisplayItem.getColor(), -15395562), false), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
        }
        return spannableStringBuilder;
    }

    private void as(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{spannableStringBuilder, new Integer(i), new Integer(i2)}, this, f21377a, false, 12990).f1422a) {
            return;
        }
        while (i < i2) {
            int b = com.xunmeng.pinduoduo.util.r.b("#151516", -15395562);
            int i3 = i + 1;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(b), i, i3, 33);
            spannableStringBuilder.setSpan(new v.a(ScreenUtil.dip2px(14.0f), b, false), i, i3, 33);
            i = i3;
        }
    }

    private boolean at() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13014);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.aj.isEmpty()) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah) == 1 && this.ak.isEmpty();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ak);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && this.aj.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    private List<String> au(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21377a, false, 13018);
        if (c.f1422a) {
            return (List) c.b;
        }
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ak);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str)) {
                SkuItem skuItem = this.aj.get(str);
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

    private void av(CMTCallback<com.xunmeng.pinduoduo.sku.c.d> cMTCallback) {
        aa aaVar;
        GoodsResponse d;
        if (com.android.efix.d.c(new Object[]{cMTCallback}, this, f21377a, false, 13046).f1422a || (aaVar = this.e) == null || (d = aaVar.d()) == null) {
            return;
        }
        SkuEntity E = E();
        this.d = E;
        if (E == null) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>(8);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goods_id", d.getGoods_id());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "sku_id", this.d.getSku_id());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_id", X());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "detail_id", com.xunmeng.pinduoduo.sku.n.c.i(this.e));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "select_quantity", String.valueOf(this.g));
        HttpCall.get().url(com.xunmeng.pinduoduo.sku.i.a.c()).method("POST").params(hashMap).callback(cMTCallback).build().execute();
    }

    private boolean aw() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13066);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        return a2 != null && a2.getCheckQuantity() == 1;
    }

    private boolean ax() {
        List list;
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13096);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator<Map.Entry<String, SkuItem>> it = this.aj.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, SkuItem> next = it.next();
            SkuItem value = next.getValue();
            if (TextUtils.isEmpty(next.getKey()) || value == null || value.status == 3) {
                it.remove();
            }
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ah);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            if (R(skuEntity)) {
                String sku_id = skuEntity.getSku_id();
                if (!TextUtils.isEmpty(sku_id) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.am, sku_id)) != null && !list.isEmpty()) {
                    Iterator<Map.Entry<String, SkuItem>> it2 = this.aj.entrySet().iterator();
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
        return false;
    }

    private List<String> ay() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13105);
        if (c.f1422a) {
            return (List) c.b;
        }
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<String, SkuItem> entry : this.aj.entrySet()) {
            if (entry != null && !TextUtils.isEmpty(entry.getKey()) && entry.getValue() != null) {
                linkedList.add(entry.getKey());
            }
        }
        return linkedList;
    }

    private void az(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21377a, false, 13107).f1422a) {
            return;
        }
        if (!z && this.ai != null) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah);
        SkuEntity[] skuEntityArr = new SkuEntity[u];
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ah);
        while (V.hasNext()) {
            SkuEntity skuEntity = (SkuEntity) V.next();
            int previewPriority = skuEntity.getPreviewPriority();
            if (previewPriority < com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah) && skuEntityArr[previewPriority] == null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) {
                skuEntityArr[previewPriority] = skuEntity;
            }
        }
        this.ai = new ArrayList();
        for (int i = 0; i < u; i++) {
            SkuEntity skuEntity2 = skuEntityArr[i];
            if (skuEntity2 != null) {
                this.ai.add(skuEntity2);
            }
        }
    }

    public int A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13009);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.ap);
    }

    public String D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13012);
        if (c.f1422a) {
            return (String) c.b;
        }
        boolean at = at();
        List<String> au = au(at);
        if (au.isEmpty()) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        if (at) {
            sb.append(ImString.get(R.string.app_sku_checkout_selection_text_selected));
        } else {
            sb.append(ImString.get(R.string.app_sku_checkout_selection_text_selecting));
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(au);
        while (V.hasNext()) {
            sb.append(' ');
            sb.append((String) V.next());
        }
        return sb.toString();
    }

    public SkuEntity E() {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13022);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        SkuEntity skuEntity = this.d;
        if (skuEntity != null) {
            return skuEntity;
        }
        if (this.aj.isEmpty() && this.ak.isEmpty()) {
            return F();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ak);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && this.aj.get(str) == null) {
                return null;
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ah);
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
                        SkuItem skuItem = this.aj.get(key);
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
                    this.d = skuEntity2;
                    break;
                }
            }
        }
        return this.d;
    }

    public SkuEntity F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13027);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah) == 1) {
            return (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ah, 0);
        }
        return null;
    }

    public SkuEntity G(Map<String, SkuItem> map, boolean z) {
        List<SpecsEntity> specs;
        boolean z2;
        SkuItem skuItem;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21377a, false, 13030);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        if (map == null || map.isEmpty() || this.ah.isEmpty()) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ah);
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

    public String H() {
        String k;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13035);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        aa aaVar = this.e;
        if (aaVar == null) {
            k = null;
        } else {
            k = aaVar.k();
        }
        if (TextUtils.isEmpty(k)) {
            k = a2.getHd_thumb_url();
        }
        if (TextUtils.isEmpty(k)) {
            return a2.getThumb_url();
        }
        return k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        if (!com.android.efix.d.c(new Object[0], this, f21377a, false, 13040).f1422a && this.h && !this.j && !this.i && this.g >= this.k) {
            this.i = true;
            av(new CMTCallback<com.xunmeng.pinduoduo.sku.c.d>() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.g.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21378a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku.c.d dVar) {
                    boolean z = true;
                    if (com.android.efix.d.c(new Object[]{new Integer(i), dVar}, this, f21378a, false, 23174).f1422a || !com.xunmeng.pinduoduo.util.x.a(g.this.c)) {
                        return;
                    }
                    g.this.i = false;
                    if (dVar == null) {
                        return;
                    }
                    g gVar = g.this;
                    gVar.d = gVar.E();
                    if (g.this.d != null && TextUtils.equals(dVar.d, g.this.d.getSku_id())) {
                        g gVar2 = g.this;
                        if (dVar.f20911a != 0) {
                            z = false;
                        }
                        gVar2.j = z;
                        g.this.k = dVar.b;
                        if (g.this.g > g.this.k) {
                            g gVar3 = g.this;
                            gVar3.g = gVar3.k;
                        }
                        g.this.b.e(false);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f21378a, false, 12912).f1422a || !com.xunmeng.pinduoduo.util.x.a(g.this.c)) {
                        return;
                    }
                    g.this.i = false;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f21378a, false, 12911).f1422a || !com.xunmeng.pinduoduo.util.x.a(g.this.c)) {
                        return;
                    }
                    g.this.i = false;
                }
            });
        }
    }

    public void J() {
        if (com.android.efix.d.c(new Object[0], this, f21377a, false, 13042).f1422a || !this.h) {
            return;
        }
        av(new CMTCallback<com.xunmeng.pinduoduo.sku.c.d>() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.g.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21379a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku.c.d dVar) {
                boolean z = true;
                if (com.android.efix.d.c(new Object[]{new Integer(i), dVar}, this, f21379a, false, 23175).f1422a || !com.xunmeng.pinduoduo.util.x.a(g.this.c) || dVar == null) {
                    return;
                }
                g gVar = g.this;
                gVar.d = gVar.E();
                if (g.this.d != null && TextUtils.equals(dVar.d, g.this.d.getSku_id())) {
                    g gVar2 = g.this;
                    if (dVar.f20911a != 0) {
                        z = false;
                    }
                    gVar2.j = z;
                    g.this.k = dVar.b;
                    if (g.this.g > g.this.k) {
                        g gVar3 = g.this;
                        gVar3.g = gVar3.k;
                    }
                    g.this.b.e(false);
                }
            }
        });
    }

    public long K() {
        GroupEntity j;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13059);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j2 = 100000;
        SkuEntity E = E();
        this.d = E;
        if (E != null) {
            long staticLimitQuantity = E.getStaticLimitQuantity();
            if (100000 > staticLimitQuantity && staticLimitQuantity > 0) {
                j2 = staticLimitQuantity;
            }
            if (aw()) {
                long defaultQuantity = this.d.getDefaultQuantity();
                if (j2 > defaultQuantity && defaultQuantity > 0) {
                    long max = Math.max(this.d.getDefaultQuantity(), this.k);
                    this.k = max;
                    this.h = true;
                    if (this.j) {
                        return max;
                    }
                    return j2;
                }
                return j2;
            } else if (j2 > this.d.getQuantity() && this.d.getQuantity() > 0) {
                return this.d.getQuantity();
            } else {
                return j2;
            }
        }
        aa aaVar = this.e;
        if (aaVar == null || (j = aaVar.j(false)) == null || 100000 <= j.getOrder_limit()) {
            return 100000L;
        }
        return j.getOrder_limit();
    }

    public void L() {
        this.h = false;
        this.i = false;
        this.j = false;
        this.k = -1L;
    }

    public void M(d dVar) {
        List list;
        if (!com.android.efix.d.c(new Object[]{dVar}, this, f21377a, false, 13068).f1422a && !this.ak.isEmpty() && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.al, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ak, 0))) != null && !list.isEmpty()) {
            dVar.b(this.ak, this.al);
        }
    }

    public List<SkuItem> N(int i, boolean z) {
        List<String> ay;
        List<SkuEntity> list;
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, f21377a, false, 13072);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (z) {
            ay = U();
        } else {
            ay = ay();
        }
        if (ay.isEmpty() || (list = this.ai) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= i || i < 0 || (skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ai, i)) == null) {
            return null;
        }
        return (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.am, skuEntity.getSku_id());
    }

    public void O(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f21377a, false, 13076).f1422a && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.al, str);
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
            if (skuItem != null && skuItem.status != 1 && skuItem.status != 3) {
                if (skuItem.status == 0) {
                    this.aj.put(skuItem.key, skuItem);
                    if (!ax()) {
                        this.aj.clear();
                        this.aj.put(skuItem.key, skuItem);
                    }
                }
                Q();
            }
        }
    }

    public void P(SkuItem skuItem, Boolean bool) {
        if (!com.android.efix.d.c(new Object[]{skuItem, bool}, this, f21377a, false, 13081).f1422a && skuItem != null && skuItem.status != 2 && skuItem.status != 3) {
            if (bool == null) {
                if (skuItem.status == 0) {
                    this.aj.put(skuItem.key, skuItem);
                } else if (skuItem.status == 1) {
                    this.aj.remove(skuItem.key);
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                this.aj.put(skuItem.key, skuItem);
            } else {
                this.aj.remove(skuItem.key);
            }
        }
    }

    public void Q() {
        SkuItem value;
        List list;
        int i;
        Map<String, SpecsEntity> specsMap;
        SpecsEntity specsEntity;
        SkuItem value2;
        if (com.android.efix.d.c(new Object[0], this, f21377a, false, 13086).f1422a) {
            return;
        }
        if (!ax()) {
            this.aj.clear();
        }
        this.d = null;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ak);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str) && (list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.al, str)) != null && !list.isEmpty()) {
                SkuItem skuItem = this.aj.get(str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, SkuItem> entry : this.aj.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key) && !TextUtils.equals(key, str) && (value2 = entry.getValue()) != null) {
                        linkedHashMap.put(key, value2);
                    }
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    SkuItem skuItem2 = (SkuItem) V2.next();
                    if (skuItem2 != null && skuItem2 != skuItem && skuItem2.status != 3) {
                        linkedHashMap.put(str, skuItem2);
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ah);
                        boolean z = false;
                        while (V3.hasNext()) {
                            SkuEntity skuEntity = (SkuEntity) V3.next();
                            if (R(skuEntity) && (specsMap = skuEntity.getSpecsMap()) != null && !specsMap.isEmpty()) {
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    if (entry2 != null) {
                                        String str2 = (String) entry2.getKey();
                                        SkuItem skuItem3 = (SkuItem) entry2.getValue();
                                        if (!TextUtils.isEmpty(str2) && skuItem3 != null && ((specsEntity = (SpecsEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(specsMap, str2)) == null || !TextUtils.equals(specsEntity.getValue(), skuItem3.desc))) {
                                            z = false;
                                            break;
                                        }
                                    }
                                }
                                z = true;
                                if (z) {
                                    break;
                                }
                            }
                        }
                        if (z) {
                            i = 0;
                        } else {
                            i = 2;
                        }
                        skuItem2.status = i;
                    }
                }
            }
        }
        for (Map.Entry<String, SkuItem> entry3 : this.aj.entrySet()) {
            if (entry3 != null && (value = entry3.getValue()) != null) {
                value.status = 1;
            }
        }
        this.b.r();
    }

    public boolean R(SkuEntity skuEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, f21377a, false, 13099);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return skuEntity != null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0;
    }

    public String S(SkuItem skuItem) {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, f21377a, false, 13101);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (skuItem == null) {
            return null;
        }
        SkuEntity E = E();
        this.d = E;
        if (E != null && (specs = E.getSpecs()) != null && !specs.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
            while (V.hasNext()) {
                SpecsEntity specsEntity = (SpecsEntity) V.next();
                if (specsEntity != null && TextUtils.equals(specsEntity.getKey(), skuItem.key) && TextUtils.equals(skuItem.desc, specsEntity.getValue())) {
                    return this.d.getThumb_url();
                }
            }
        }
        SkuEntity G = G(com.xunmeng.pinduoduo.arch.config.internal.util.b.a(skuItem.key, skuItem).c(), false);
        if (G == null) {
            return null;
        }
        return G.getThumb_url();
    }

    public String T(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, f21377a, false, 13103);
        if (c.f1422a) {
            return (String) c.b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.aj);
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, skuItem.key, skuItem);
        SkuEntity G = G(linkedHashMap, false);
        if (G != null) {
            return G.getThumb_url();
        }
        return null;
    }

    public int V(List<com.xunmeng.pinduoduo.sku_checkout.entity.r> list, String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21377a, false, 13118);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int aE = aE(list, str, z);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku_checkout.entity.r rVar = (com.xunmeng.pinduoduo.sku_checkout.entity.r) V.next();
            SkuEntity skuEntity = rVar.d;
            rVar.c = aD(skuEntity, false, false).toString();
            rVar.e = aC(skuEntity);
            if (skuEntity != null) {
                rVar.f = skuEntity.getSku_id();
            }
        }
        return aE;
    }

    public String W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13132);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getGoods_name();
    }

    public String X() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13133);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.at()) {
            return com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.q(this.an.m);
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getMall_id();
    }

    public String Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13135);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.c(this.e)).h(n.f21387a).h(o.f21388a).h(p.f21389a).j(null);
    }

    public JSONObject Z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13136);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(this.an.aL()));
        } catch (JSONException unused) {
            return null;
        }
    }

    public String aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13137);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getGoods_id();
    }

    public String ab() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13138);
        if (c.f1422a) {
            return (String) c.b;
        }
        aa aaVar = this.e;
        if (aaVar == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.sku.n.k.g(aaVar);
    }

    public String ac() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13139);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 != null) {
            return a2.getPreviewShareLink();
        }
        return com.pushsdk.a.d;
    }

    public void ad(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f21377a, false, 13146).f1422a) {
            return;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("sku_list");
            this.ap.clear();
            if (optJSONArray == null) {
                return;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                long j = optJSONArray.getJSONObject(i).getLong("select_number");
                String string = optJSONArray.getJSONObject(i).getString("sku_id");
                Iterator<SkuEntity> it = this.ah.iterator();
                while (true) {
                    if (it.hasNext()) {
                        SkuEntity next = it.next();
                        if (TextUtils.equals(string, next.getSku_id())) {
                            this.ap.add(new a(next, j));
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("MultiSkuWindow", e);
        }
    }

    public b af() {
        long j;
        JSONObject jSONObject;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13148);
        if (c.f1422a) {
            return (b) c.b;
        }
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ap);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            String sku_id = aVar.f21380a.getSku_id();
            if (sku_id != null && !TextUtils.isEmpty(sku_id)) {
                linkedList.add(new b.a(com.xunmeng.pinduoduo.aop_defensor.h.d(sku_id), aVar.b));
            }
        }
        String aF = aF();
        if (aF != null && !TextUtils.isEmpty(aF)) {
            j = com.xunmeng.pinduoduo.aop_defensor.h.d(aF);
        } else {
            j = 0;
        }
        long j2 = j;
        String aa = aa();
        String aG = aG();
        String valueOf = String.valueOf(aH());
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.n()) {
            jSONObject = Z();
        } else {
            jSONObject = null;
        }
        return new b(aa, j2, 3, aG, valueOf, jSONObject, linkedList);
    }

    public void ag(CommonCallback<c> commonCallback) {
        if (com.android.efix.d.c(new Object[]{commonCallback}, this, f21377a, false, 13149).f1422a) {
            return;
        }
        HttpCall.get().url(com.xunmeng.pinduoduo.sku.i.a.i()).method("POST").requestTimeout(1500L).params(JSONFormatUtils.toJson(af())).callback(commonCallback).build().execute();
    }

    public SkuSection.NewMultiChoose o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 12956);
        if (c.f1422a) {
            return (SkuSection.NewMultiChoose) c.b;
        }
        return (SkuSection.NewMultiChoose) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.k(this.e)).h(h.f21381a).h(i.f21382a).j(null);
    }

    public com.xunmeng.pinduoduo.checkout_core.data.g p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 12962);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.g) c.b;
        }
        return (com.xunmeng.pinduoduo.checkout_core.data.g) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.an).h(j.f21383a).h(k.f21384a).h(l.f21385a).j(null);
    }

    public boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 12963);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        SkuEntity E = E();
        if (E == null) {
            this.b.ab(D());
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ap);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (TextUtils.equals(aVar.f21380a.getSku_id(), E.getSku_id())) {
                aVar.b += this.g;
                this.l++;
                return true;
            }
        }
        this.ap.add(new a(E, this.g));
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.ap) == 1) {
            this.b.ab(ImString.get(R.string.app_sku_checkout_multi_sku_choose_success));
        }
        this.l++;
        return true;
    }

    public JSONObject r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 12967);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        a aVar = new a(E(), this.g);
        try {
            JSONObject jSONObject = new JSONObject(JSONFormatUtils.toJson(aVar.f21380a));
            jSONObject.put("select_number", aVar.b);
            return jSONObject;
        } catch (Exception e) {
            Logger.e("MultiSkuWindow", e);
            return null;
        }
    }

    public boolean s(JSONObject jSONObject) {
        long limitQuantity;
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, f21377a, false, 12970);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("sku_list");
            SkuSection.NewMultiChoose newMultiChoose = this.ao;
            if (newMultiChoose == null) {
                limitQuantity = 0;
            } else {
                limitQuantity = newMultiChoose.getLimitQuantity();
            }
            if (limitQuantity <= 0 || limitQuantity > jSONArray.length()) {
                for (SkuEntity skuEntity : this.ah) {
                    if (R(skuEntity)) {
                        int i = 0;
                        while (true) {
                            if (i < jSONArray.length()) {
                                if (TextUtils.equals(jSONArray.getJSONObject(i).getString("sku_id"), skuEntity.getSku_id())) {
                                    z = true;
                                    break;
                                }
                                i++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (!z) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return true;
        } catch (Exception e) {
            Logger.e("MultiSkuWindow", e);
            return false;
        }
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, f21377a, false, 12976).f1422a) {
            return;
        }
        this.d = null;
        this.g = 1L;
        this.aj.clear();
        Q();
    }

    public CharSequence u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 12979);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_sku_checkout_multi_sku_title), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.ap) + 1));
    }

    public CharSequence v(TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView}, this, f21377a, false, 12981);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.ap);
        if (u <= 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String h = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_sku_checkout_multi_sku_select), Integer.valueOf(u));
        spannableStringBuilder.append((CharSequence) h);
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(h) + 0;
        as(spannableStringBuilder, 0, m);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ap);
        while (V.hasNext()) {
            SkuEntity skuEntity = ((a) V.next()).f21380a;
            String thumb_url = skuEntity.getThumb_url();
            if (!TextUtils.isEmpty(thumb_url)) {
                spannableStringBuilder.append(" ");
                int i = m + 1;
                spannableStringBuilder.setSpan(new GlideCenterImageSpan(textView, new GlideCenterImageSpan.a().n(thumb_url).k(ScreenUtil.dip2px(30.0f)).l(ScreenUtil.dip2px(30.0f)).q(ScreenUtil.dip2px(4.0f)).r(ScreenUtil.dip2px(4.0f)), null), m, i, 33);
                m = i;
            }
            List<SpecsEntity> specs = skuEntity.getSpecs();
            StringBuilder sb = new StringBuilder();
            if (specs != null && !specs.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                while (V2.hasNext()) {
                    sb.append(((SpecsEntity) V2.next()).getSpec_value());
                    sb.append(" ");
                }
                sb.replace(sb.length() - 1, sb.length(), ",");
            } else {
                sb.append(",");
            }
            spannableStringBuilder.append((CharSequence) sb);
            int length = sb.length() + m;
            as(spannableStringBuilder, m, length);
            m = length;
        }
        spannableStringBuilder.replace(m - 1, m, com.pushsdk.a.d);
        return spannableStringBuilder;
    }

    public String w() {
        SkuEntity G;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 12994);
        if (c.f1422a) {
            return (String) c.b;
        }
        aa aaVar = this.e;
        if (aaVar != null && aaVar.d() != null) {
            String str = null;
            SkuEntity E = E();
            this.d = E;
            if (E != null) {
                str = E.getThumb_url();
            }
            if (TextUtils.isEmpty(str)) {
                Iterator<Map.Entry<String, SkuItem>> it = this.aj.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next().getValue() != null) {
                        z = true;
                        break;
                    }
                }
                if (z && (G = G(this.aj, true)) != null) {
                    str = G.getThumb_url();
                }
            }
            if (TextUtils.isEmpty(str)) {
                return H();
            }
            return str;
        }
        return com.pushsdk.a.d;
    }

    public Set<String> x() {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13000);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet(com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ah);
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

    public String y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13004);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder("¥");
        SkuEntity E = E();
        this.d = E;
        if (E != null) {
            sb.append(SourceReFormat.regularFormatPrice(E.getGroup_price()));
        } else {
            GoodsEntity goodsEntity = (GoodsEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(m.f21386a).j(null);
            if (goodsEntity != null) {
                long min_on_sale_group_price = goodsEntity.getMin_on_sale_group_price();
                long max_on_sale_group_price = goodsEntity.getMax_on_sale_group_price();
                sb.append(SourceReFormat.regularFormatPrice(min_on_sale_group_price));
                if (max_on_sale_group_price > min_on_sale_group_price) {
                    sb.append("-");
                    sb.append(SourceReFormat.regularFormatPrice(max_on_sale_group_price));
                }
            }
        }
        return sb.toString();
    }

    public String z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21377a, false, 13008);
        if (c.f1422a) {
            return (String) c.b;
        }
        SkuEntity E = E();
        this.d = E;
        if (E != null) {
            return E.getNewMultiChooseTip();
        }
        return null;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final SkuEntity f21380a;
        public long b;

        public a(SkuEntity skuEntity, long j) {
            this.f21380a = skuEntity;
            this.b = j;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int aE(List<com.xunmeng.pinduoduo.sku_checkout.entity.r> list, String str, boolean z) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21377a, false, 13124);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.ah.isEmpty()) {
            list.add(new com.xunmeng.pinduoduo.sku_checkout.entity.r(str, com.pushsdk.a.d, null));
            return 0;
        }
        List<String> ay = ay();
        if (ay.isEmpty()) {
            ay = U();
            i = !z ? 1 : 0;
            if (ay.isEmpty()) {
                return -1;
            }
        } else {
            i = 0;
        }
        SkuEntity[] skuEntityArr = new SkuEntity[2];
        if (i == 0) {
            LinkedList linkedList = new LinkedList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ak);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (!ay.contains(str2)) {
                    linkedList.add(str2);
                }
            }
            if (!linkedList.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(linkedList);
                while (V2.hasNext()) {
                    List list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.al, (String) V2.next());
                    if (list2 != null && !list2.isEmpty()) {
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                        while (true) {
                            if (!V3.hasNext()) {
                                break;
                            }
                            SkuItem skuItem = (SkuItem) V3.next();
                            if (skuItem.status == 0) {
                                P(skuItem, true);
                                break;
                            }
                        }
                    }
                    if (skuEntityArr[0] != null) {
                        break;
                    }
                }
            }
        }
        az(false);
        List<SkuEntity> list3 = this.ai;
        if (list3 == null) {
            list3 = this.ah;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list3); i3++) {
            SkuEntity skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, i3);
            if (skuEntity != null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0) {
                list.add(new com.xunmeng.pinduoduo.sku_checkout.entity.r(aA(skuEntity, str), aB(skuEntity, i ^ 1, skuEntityArr[0]), skuEntity));
                if (E() == skuEntity || (skuEntityArr[0] != null && skuEntityArr[0] == skuEntity)) {
                    i2 = i3;
                }
            }
        }
        if (i != 0) {
            return -1;
        }
        return i2;
    }

    private int aL() {
        return this.b.c;
    }

    public JSONObject ae(int i) {
        String cartUrl;
        boolean z = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21377a, false, 13147);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        int px2dip = ScreenUtil.px2dip(aL());
        try {
            JSONObject jSONObject = new JSONObject();
            HashMap hashMap = new HashMap();
            hashMap.put("load_from", Integer.valueOf(i));
            long j = 0;
            if (this.an.at("multi_choose_new", 0L) != 1) {
                z = false;
            }
            hashMap.put("multi_choose_new", Boolean.valueOf(z));
            SkuSection.NewMultiChoose newMultiChoose = this.ao;
            if (newMultiChoose != null) {
                j = newMultiChoose.getLimitQuantity();
            }
            hashMap.put("limit_quantity", Long.valueOf(j));
            SkuSection.NewMultiChoose newMultiChoose2 = this.ao;
            if (newMultiChoose2 == null) {
                cartUrl = null;
            } else {
                cartUrl = newMultiChoose2.getCartUrl();
            }
            hashMap.put("cart_url", cartUrl);
            hashMap.put("check_quantity", Integer.valueOf(aK()));
            hashMap.put("mall_id", X());
            hashMap.put("detail_id", Y());
            hashMap.put("single_url", aJ());
            hashMap.put("oc_params", Z());
            hashMap.put("ab_new_multi_choose", Boolean.valueOf(com.xunmeng.pinduoduo.sku_checkout.i.a.N()));
            hashMap.put("height", Integer.valueOf(px2dip));
            HashMap hashMap2 = new HashMap();
            hashMap2.put("goods_id", aa());
            hashMap2.put("group_id", aF());
            hashMap2.put("front_env", 3);
            hashMap2.put("page_from", aG());
            hashMap2.put("_oc_biz_type", Integer.valueOf(aH()));
            hashMap2.put("cart_sku_list", aI());
            jSONObject.put("extend", new JSONObject(hashMap));
            jSONObject.put("request", new JSONObject(hashMap2));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public g(q qVar, com.xunmeng.pinduoduo.sku_checkout.d.d dVar, Activity activity) {
        this.b = qVar;
        this.c = activity;
        aq(dVar);
    }

    public void C(List<a> list) {
        this.ap = list;
    }

    public List<a> B() {
        return this.ap;
    }

    public List<String> U() {
        return this.ak;
    }
}
