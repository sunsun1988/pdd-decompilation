package com.xunmeng.pinduoduo.mall.combiner_order.b;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.combiner_order.n;
import com.xunmeng.pinduoduo.mall.combiner_order.q;
import com.xunmeng.pinduoduo.mall.combiner_order.v;
import com.xunmeng.pinduoduo.mall.combiner_order.z;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.b;
import com.xunmeng.pinduoduo.mall.entity.p;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements MessageReceiver, a, n, com.xunmeng.pinduoduo.popup.highlayer.a.a {
    private PDDFragment A;
    private CombinedOrderModel B;
    private Context C;
    private int D;
    private String E;
    private JsonElement F;
    private com.xunmeng.pinduoduo.popup.highlayer.a G;
    private int H = 114514;
    private boolean I = s.bf();
    private final MallCombinedOrderView v;
    private final ViewGroup w;
    private p x;
    private String y;
    private String z;

    private int J() {
        return ScreenUtil.dip2px(14.5f);
    }

    private JSONObject K() {
        MallTabInfo mallTabInfo;
        String str;
        String str2;
        List<z> list;
        JSONObject jSONObject = new JSONObject();
        try {
            p pVar = this.x;
            if (pVar != null) {
                mallTabInfo = pVar.c();
            } else {
                mallTabInfo = null;
            }
            if (mallTabInfo != null) {
                str2 = mallTabInfo.getPromotionSn();
                str = mallTabInfo.getPromotionType();
            } else {
                str = null;
                str2 = null;
            }
            jSONObject.put("mall_id", this.y);
            jSONObject.put("scene_id", v.j(this.x));
            if (!TextUtils.isEmpty(this.z)) {
                jSONObject.put("page_sn", this.z);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("promotion_sn", str2);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("promotion_type", str);
            }
            CombinedOrderModel combinedOrderModel = this.B;
            if (combinedOrderModel != null) {
                list = combinedOrderModel.n(this.x);
            } else {
                list = null;
            }
            if (list != null && l.u(list) > 0) {
                JSONObject jSONObject2 = new JSONObject();
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    z zVar = (z) V.next();
                    String h = zVar.h();
                    String sku_id = zVar.b().getSku_id();
                    JSONArray optJSONArray = jSONObject2.optJSONArray(h);
                    if (optJSONArray == null) {
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(sku_id);
                        jSONObject2.put(h, jSONArray);
                    } else {
                        optJSONArray.put(sku_id);
                    }
                }
                jSONObject.put("selected_goods_ids", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            Logger.logE("LegoOrderListWrapper", "requestFavListData fail: " + e.getMessage(), "0");
            return null;
        }
    }

    private void L(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        e eVar = (e) JSONFormatUtils.fromJson(jSONObject, e.class);
        if (this.B != null && eVar != null && eVar.f17471a > 0 && eVar.b != null) {
            this.B.e.g(this.x, Long.toString(eVar.f17471a), com.xunmeng.pinduoduo.mall.p.a.a(eVar.b).b(c.f17470a).c(d.b).f());
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
    public void a(JSONObject jSONObject) {
        this.v.I();
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
    public void e(com.xunmeng.pinduoduo.mall.entity.combinedOrder.d dVar, int i, boolean z, JsonElement jsonElement) {
        this.F = jsonElement;
        CombinedOrderModel combinedOrderModel = this.B;
        if (combinedOrderModel != null) {
            Set<String> l = combinedOrderModel.l();
            Iterator V = l.V(dVar.a());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar = (com.xunmeng.pinduoduo.mall.entity.combinedOrder.c) V.next();
                cVar.b(l.contains(cVar.getGoodsId()));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void h(String str, String str2, String str3, PDDFragment pDDFragment, CombinedOrderModel combinedOrderModel, Context context) {
        this.y = str;
        this.z = str3;
        this.A = pDDFragment;
        this.B = combinedOrderModel;
        this.C = context;
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void i() {
        com.xunmeng.pinduoduo.popup.highlayer.a aVar = this.G;
        if (aVar != null) {
            aVar.dismiss();
            this.G = null;
        }
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void l() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        MallTabInfo c;
        CombinedOrderModel combinedOrderModel = this.B;
        if (combinedOrderModel != null && (this.C instanceof FragmentActivity)) {
            List<z> n = combinedOrderModel.n(this.x);
            try {
                JSONObject jSONObject = new JSONObject("{\"discount_req_params\":{\"sub_biz_type\":\"mall_goods_list\"},\"goods_detail_jump_params\":{\"page_from\":39}}");
                JSONObject optJSONObject = jSONObject.optJSONObject("discount_req_params");
                if (optJSONObject != null) {
                    optJSONObject.put("scene_id", v.j(this.x));
                    p pVar = this.x;
                    if (pVar != null && (c = pVar.c()) != null) {
                        String promotionSn = c.getPromotionSn();
                        if (!TextUtils.isEmpty(promotionSn)) {
                            optJSONObject.put("promotion_id", promotionSn);
                        }
                    }
                }
                jSONObject.put("cart_goods_list", z.i(n));
                jSONObject.put("list_req_params", K());
                jSONObject.put("paybar_height", J());
                p pVar2 = this.x;
                if (pVar2 != null && pVar2.d()) {
                    jSONObject.put("mall_merge_pay_use_collection_data", true);
                }
                if (this.w != null && (supportFragmentManager = (fragmentActivity = (FragmentActivity) this.C).getSupportFragmentManager()) != null) {
                    this.w.setVisibility(0);
                    this.G = com.xunmeng.pinduoduo.mall.g.a.f(jSONObject, fragmentActivity, this.w, supportFragmentManager, this);
                }
            } catch (Exception e) {
                Logger.i("LegoOrderListWrapper", e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void o(p pVar, com.xunmeng.pinduoduo.mall.combiner_order.f fVar) {
        String str;
        String str2;
        String str3;
        CombinedOrderModel combinedOrderModel = this.B;
        if (combinedOrderModel == null) {
            return;
        }
        List<z> n = combinedOrderModel.n(pVar);
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(n);
        while (V.hasNext()) {
            z zVar = (z) V.next();
            String goods_id = zVar.b().getGoods_id();
            String a2 = zVar.a();
            String sku_id = zVar.b().getSku_id();
            if (!TextUtils.isEmpty(goods_id) && !TextUtils.isEmpty(a2) && !TextUtils.isEmpty(sku_id)) {
                arrayList.add(new com.xunmeng.pinduoduo.mall.combiner_order.c(goods_id, a2, zVar.c(), sku_id));
            }
        }
        String str4 = System.currentTimeMillis() + com.pushsdk.a.d;
        MallTabInfo c = pVar.c();
        if (c != null) {
            str = c.getPromotionSn();
            str2 = c.getPromotionType();
        } else {
            str = null;
            str2 = null;
        }
        if (c != null && c.isHitMergePayExtendGray()) {
            str3 = this.y;
        } else {
            str3 = null;
        }
        if (!s.aQ()) {
            pVar = this.x;
        }
        q.d(pVar, str4, arrayList, fVar, this.E, str, str2, str3, new HashMap());
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        int hashCode;
        PDDFragment pDDFragment = this.A;
        if (pDDFragment != null && !pDDFragment.isResumed()) {
            return;
        }
        try {
            hashCode = message0.payload.toString().hashCode();
        } catch (Throwable th) {
            Logger.e("LegoOrderListWrapper", th);
        }
        if (this.I && this.H == hashCode) {
            return;
        }
        this.H = hashCode;
        String str = message0.name;
        char c = 65535;
        int i = l.i(str);
        if (i != -1786877642) {
            if (i == 802113759 && l.R(str, "mall_merge_pay_update_discount_info")) {
                c = 0;
            }
        } else if (l.R(str, "mall_sku_update")) {
            c = 1;
        }
        if (c != 0) {
            if (c == 1) {
                this.v.M();
                L(message0.payload);
                return;
            }
            return;
        }
        this.v.M();
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void q(String str, String str2) {
        this.y = str;
        this.E = str2;
    }

    public b(MallCombinedOrderView mallCombinedOrderView, View view, Context context, p pVar) {
        this.v = mallCombinedOrderView;
        this.C = context;
        this.x = pVar;
        MessageCenter.getInstance().register(this, Arrays.asList("mall_merge_pay_update_discount_info", "mall_sku_update", "mall_merge_pay_show_pop_up"));
        this.w = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090735);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean t(Long l) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.c(l) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void s() {
        MessageCenter.getInstance().unregister(this);
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
    public void d(p pVar, List<String> list, boolean z, List<z> list2) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void g(boolean z, Context context, PDDFragment pDDFragment) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
    public void b(String str) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void j(int i) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void m(int i) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void r(p pVar) {
        this.x = pVar;
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
    public void c(com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.n
    public void f(int i, int i2) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void k(boolean z, int i) {
        this.D = i;
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public void p(b.a aVar, List<b.j> list) {
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.b.a
    public ImpressionTracker n() {
        return null;
    }
}
