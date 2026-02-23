package com.xunmeng.pinduoduo.mall.combiner_order;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.mall.bg;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {
    public static HashMap<String, MallGoods.a> f = new HashMap<>();
    private static boolean m = false;
    private static AtomicInteger n = new AtomicInteger();
    public String c;
    public JSONObject e;
    public String b = com.pushsdk.a.d;
    public boolean d = false;
    public boolean g = com.xunmeng.pinduoduo.mall.c.s.C();

    /* renamed from: a  reason: collision with root package name */
    public JSONArray f17490a = new JSONArray();

    public static void h() {
        if (n.get() == 0) {
            m = com.xunmeng.pinduoduo.mall.c.s.ac();
        }
        n.incrementAndGet();
    }

    public static void i() {
        if (n.decrementAndGet() <= 0 && m) {
            f.clear();
        }
    }

    @Deprecated
    public static void j() {
        if (!m) {
            f.clear();
        }
    }

    public static void k(List<MallGoods> list) {
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MallGoods mallGoods = (MallGoods) V.next();
            if (mallGoods != null) {
                String str = mallGoods.goods_id;
                MallGoods.a aVar = mallGoods.extendMap;
                if (!TextUtils.isEmpty(str) && aVar != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.K(f, str, aVar);
                }
            }
        }
    }

    private void o(List<z> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            z zVar = (z) V.next();
            c cVar = new c();
            cVar.f17474a = zVar.b().getGoods_id();
            cVar.d = zVar.b().getSku_id();
            cVar.b = zVar.a();
            cVar.c = zVar.c();
            arrayList.add(cVar);
        }
        if (com.xunmeng.pinduoduo.mall.c.s.ad()) {
            CollectionUtils.removeDuplicate(arrayList);
        }
        Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(arrayList);
        while (W.hasNext()) {
            c cVar2 = (c) W.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("goods_id", cVar2.f17474a);
                jSONObject.put("sku_id", cVar2.d);
                jSONObject.put("group_id", cVar2.b);
                jSONObject.put("goods_number", cVar2.c);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            JSONArray jSONArray = this.f17490a;
            if (jSONArray != null) {
                jSONArray.put(jSONObject);
            }
        }
    }

    private void p(String str, JSONArray jSONArray, String str2) {
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(str);
        v.l(jSONArray2, jSONArray, str2, new CMTCallback<com.xunmeng.pinduoduo.mall.entity.f>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.p.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.mall.entity.f fVar) {
                if (fVar != null) {
                    p.this.b = fVar.f17599a;
                    return;
                }
                p.this.b = com.pushsdk.a.d;
            }
        });
    }

    private void q() throws JSONException {
        MallGoods.a aVar;
        JSONArray jSONArray = this.f17490a;
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        boolean z = true;
        if (length != 1) {
            z = false;
        }
        this.d = z;
        if (z) {
            this.e = this.f17490a.getJSONObject(0);
        }
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = this.f17490a.getJSONObject(i);
            if (jSONObject != null) {
                String string = jSONObject.getString("goods_id");
                if (!TextUtils.isEmpty(string) && (aVar = (MallGoods.a) com.xunmeng.pinduoduo.aop_defensor.l.L(f, string)) != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("mkt_domain", aVar.f17552a);
                    jSONObject2.put("mkt_tr_sc", aVar.b);
                    jSONObject2.put("mkt_tr_token", aVar.c);
                    jSONObject.put("extend_map", jSONObject2);
                }
            }
        }
    }

    public void l(final Context context, String str, JSONArray jSONArray, final String str2, final String str3) throws JSONException {
        if (this.f17490a != null) {
            if (!TextUtils.isEmpty(str) || (jSONArray != null && jSONArray.length() > 0)) {
                p(str, jSONArray, str2);
            }
            q();
            bg.a().b("JumpWebPay#mall_JumpWebPay_jump", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.p.1
                @Override // java.lang.Runnable
                public void run() {
                    Uri.Builder appendQueryParameter;
                    MallGoods.a aVar;
                    if (com.xunmeng.pinduoduo.util.a.c(context)) {
                        return;
                    }
                    if (p.this.g && p.this.d && p.this.e != null) {
                        appendQueryParameter = com.xunmeng.pinduoduo.aop_defensor.r.a("order_checkout.html?").buildUpon();
                        try {
                            appendQueryParameter = appendQueryParameter.appendQueryParameter("sku_id", p.this.e.getString("sku_id")).appendQueryParameter("group_id", p.this.e.getString("group_id")).appendQueryParameter("goods_id", p.this.e.getString("goods_id")).appendQueryParameter("goods_number", p.this.e.getString("goods_number")).appendQueryParameter("source_channel", com.xunmeng.pinduoduo.mall.e.a.e).appendQueryParameter("msn", str2);
                            String string = p.this.e.getString("goods_id");
                            if (!TextUtils.isEmpty(string) && (aVar = (MallGoods.a) com.xunmeng.pinduoduo.aop_defensor.l.L(p.f, string)) != null) {
                                appendQueryParameter = appendQueryParameter.appendQueryParameter("_oc_mkt_domain", aVar.f17552a).appendQueryParameter("_oc_mkt_tr_sc", aVar.b).appendQueryParameter("_oc_mkt_tr_token", aVar.c);
                            }
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    } else {
                        appendQueryParameter = com.xunmeng.pinduoduo.aop_defensor.r.a("transac_batch_checkout.html?").buildUpon().appendQueryParameter("goods_list", p.this.f17490a.toString()).appendQueryParameter("source_channel", com.xunmeng.pinduoduo.mall.e.a.e).appendQueryParameter("msn", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        appendQueryParameter.appendQueryParameter("_oc_promotion_tag", str3);
                    }
                    if (!TextUtils.isEmpty(p.this.b) && com.xunmeng.pinduoduo.mall.c.s.n()) {
                        Message0 message0 = new Message0("click_go_pay_take_coupon_success");
                        message0.put("mall_id", p.this.c);
                        MessageCenter.getInstance().send(message0);
                        com.xunmeng.pinduoduo.base_pinbridge.b.a("H5OrderCheckoutParams").putString("OrderCheckoutFirstScreenToast", p.this.b);
                    }
                    RouterService.getInstance().go(context, appendQueryParameter.build().toString(), null);
                }
            }, 300L);
        }
    }

    public p(List<z> list, String str) {
        this.c = str;
        o(list);
    }
}
