package com.xunmeng.pinduoduo.goods.bottom;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomSection;
import com.xunmeng.pinduoduo.goods.entity.PrescriptionTip;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Map<String, JSONObject> i;
    private static Map<String, JSONObject> j;

    public static void a(ProductDetailFragment productDetailFragment, int i2) {
        if (productDetailFragment != null && h(productDetailFragment.z())) {
            if (g(productDetailFragment.aj())) {
                productDetailFragment.aj().n(i2);
            } else if (i2 == 1) {
                p(productDetailFragment);
            }
        }
    }

    public static void b(ProductDetailFragment productDetailFragment, boolean z, boolean z2) {
        if (productDetailFragment == null) {
            return;
        }
        m z3 = productDetailFragment.z();
        if (z3 != null) {
            z3.R = z;
        }
        productDetailFragment.aj().c(z3, z2 ? 1 : 0);
    }

    public static JSONArray c(String str) {
        JSONObject f;
        JSONArray jSONArray = new JSONArray((Collection) n().values());
        if (j.bd() && !TextUtils.isEmpty(str) && (f = f(str)) != null) {
            Iterator<String> keys = f.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.isEmpty(next)) {
                    try {
                        jSONArray.put(k.a(f.getString(next)));
                    } catch (JSONException e) {
                        Logger.e("GoodsDetail.BottomController", e);
                    }
                }
            }
        }
        return jSONArray;
    }

    public static void d(com.xunmeng.pinduoduo.goods.bottom.a.b bVar, int i2, String str) {
        com.xunmeng.pinduoduo.goods.entity.section.a.b bVar2;
        com.xunmeng.pinduoduo.goods.entity.section.a.a aVar;
        if (bVar != null && i2 > 0 && (aVar = (bVar2 = bVar.b).f15832a) != null && aVar.k(i2)) {
            if (j.bd() && aVar.h()) {
                e(bVar2.getSectionId(), aVar, str);
            } else {
                k(bVar2.getSectionId(), aVar);
            }
        }
    }

    private static Map<String, JSONObject> n() {
        Map<String, JSONObject> map = i;
        if (map == null) {
            map = m("GoodsDetail.BottomController");
            i = map;
        }
        if (map == null) {
            HashMap hashMap = new HashMap(8);
            i = hashMap;
            return hashMap;
        }
        return map;
    }

    private static Map<String, JSONObject> o() {
        Map<String, JSONObject> map = j;
        if (map == null) {
            map = m("GoodsDetail.BottomController_GoodsID");
            j = map;
        }
        if (map == null) {
            HashMap hashMap = new HashMap(8);
            j = hashMap;
            return hashMap;
        }
        return map;
    }

    public static void e(String str, com.xunmeng.pinduoduo.goods.entity.section.a.a aVar, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        long c = p.c(TimeStamp.getRealLocalTime());
        JSONObject jSONObject = (JSONObject) l.h(o(), str2);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            l.I(o(), str2, jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("section_id", str);
            if (aVar.d == 2) {
                jSONObject2.put("close_timestamp", c);
            } else {
                jSONObject2.put("show_timestamp", c);
            }
            jSONObject.put(str, jSONObject2.toString());
        } catch (JSONException e) {
            Logger.logI("GoodsDetail.BottomController", "putStampMap, e=" + e, "0");
        }
        com.xunmeng.pinduoduo.goods.helper.c.e().edit().putString("GoodsDetail.BottomController_GoodsID", JSONFormatUtils.toJson(o())).apply();
    }

    public static JSONObject f(String str) {
        HashMap hashMap = (HashMap) JSONFormatUtils.c(com.xunmeng.pinduoduo.goods.helper.c.e().getString("GoodsDetail.BottomController_GoodsID", null), new TypeToken<HashMap<String, JSONObject>>() { // from class: com.xunmeng.pinduoduo.goods.bottom.BottomController$1
        });
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return (JSONObject) l.L(hashMap, str);
    }

    public static boolean g(c cVar) {
        com.xunmeng.pinduoduo.goods.entity.section.a.b t = cVar.t();
        if (t != null && t.f15832a != null) {
            return true;
        }
        return false;
    }

    public static boolean h(m mVar) {
        if (n.x(mVar) != null) {
            return true;
        }
        return false;
    }

    private static void k(String str, com.xunmeng.pinduoduo.goods.entity.section.a.a aVar) {
        long c = p.c(TimeStamp.getRealLocalTime());
        JSONObject jSONObject = (JSONObject) l.h(n(), str);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            l.I(n(), str, jSONObject);
        }
        try {
            jSONObject.put("section_id", str);
            if (aVar.d == 2) {
                jSONObject.put("close_timestamp", c);
            } else {
                jSONObject.put("show_timestamp", c);
            }
        } catch (JSONException e) {
            Logger.logI("GoodsDetail.BottomController", "putStampMap, e=" + e, "0");
        }
        l();
    }

    private static void l() {
        com.xunmeng.pinduoduo.goods.helper.c.e().edit().putString("GoodsDetail.BottomController", JSONFormatUtils.toJson(n())).apply();
    }

    private static Map<String, JSONObject> m(String str) {
        return (Map) JSONFormatUtils.c(com.xunmeng.pinduoduo.goods.helper.c.e().getString(str, null), new TypeToken<HashMap<String, JSONObject>>() { // from class: com.xunmeng.pinduoduo.goods.bottom.BottomController$2
        });
    }

    private static void p(ProductDetailFragment productDetailFragment) {
        PrescriptionTip prescriptionTip;
        BottomSection f = ab.f(productDetailFragment.z());
        if (f != null && (prescriptionTip = f.getPrescriptionTip()) != null && !TextUtils.isEmpty(prescriptionTip.getTip())) {
            c aj = productDetailFragment.aj();
            if (aj.o("perscription_tip_section") && aj.q()) {
                aj.r();
                com.xunmeng.pinduoduo.goods.helper.c.e().f(true);
            }
        }
    }
}
