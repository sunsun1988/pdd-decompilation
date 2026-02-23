package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.checkout_core.data.CssVO;
import com.xunmeng.pinduoduo.checkout_core.data.address.AddressTipContent;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21079a;

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a b(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21079a, true, 12359);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a) c.b;
        }
        if (bVar == null || bVar.m == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a();
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar2 = bVar.m;
        aVar.f = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.E(aVar2);
        aVar.g = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.F(aVar2);
        aVar.c = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.s(aVar2);
        aVar.t = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aJ(aVar2);
        aVar.d = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.t(aVar2);
        aVar.e = c(bVar);
        aVar.i = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.v(aVar2);
        aVar.h = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.u(aVar2);
        aVar.j = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.w(aVar2);
        aVar.k = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.x(aVar2);
        aVar.l = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.y(aVar2);
        aVar.m = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.z(aVar2);
        aVar.C(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.A(aVar2));
        aVar.n = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.B(aVar2);
        aVar.o = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.C(aVar2);
        aVar.p = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.D(aVar2);
        aVar.q = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.H(aVar2);
        aVar.r = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.J(aVar2);
        aVar.u = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.M(aVar2);
        aVar.H(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aR(aVar2));
        aVar.w = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aS(aVar2);
        aVar.s = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.L(aVar2);
        aVar.A(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.N(aVar2));
        aVar.E(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.O(aVar2));
        aVar.B(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.P(aVar2));
        aVar.b = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.Q(aVar2);
        aVar.v = (int) bVar.au("fold_address", 0);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wv\u0005\u0007%s", "0", JSONFormatUtils.toJson(aVar));
        return aVar;
    }

    public static boolean c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21079a, true, 12364);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return bVar != null && 1 == bVar.av("order_not_modify_address", 0);
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a d(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, AddressEntity addressEntity) {
        String str;
        String str2;
        String str3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, addressEntity}, null, f21079a, true, 12366);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a) c.b;
        }
        if (bVar == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a();
        if (addressEntity != null) {
            aVar.c = true;
            aVar.f = addressEntity.getAddress_id();
            aVar.g = addressEntity.getAddressSnapshotId();
            aVar.d = i(addressEntity.getProvince_id(), com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.G(bVar.m));
            aVar.e = c(bVar);
            aVar.i = addressEntity.getName();
            aVar.n = addressEntity.getMobile();
            aVar.q = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.I(addressEntity);
            aVar.u = addressEntity.getAddress();
            aVar.r = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.K(addressEntity);
            StringBuilder sb = new StringBuilder();
            String province = addressEntity.getProvince();
            String str4 = com.pushsdk.a.d;
            if (province != null) {
                str = addressEntity.getProvince();
            } else {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            if (addressEntity.getCity() != null) {
                str2 = addressEntity.getCity();
            } else {
                str2 = com.pushsdk.a.d;
            }
            sb.append(str2);
            if (addressEntity.getDistrict() != null) {
                str3 = addressEntity.getDistrict();
            } else {
                str3 = com.pushsdk.a.d;
            }
            sb.append(str3);
            if (addressEntity.getAddress() != null) {
                str4 = addressEntity.getAddress();
            }
            sb.append(str4);
            aVar.s = sb.toString();
            aVar.A(null);
            aVar.E(null);
            aVar.B(null);
            aVar.C(null);
            aVar.b = false;
        } else {
            aVar.c = false;
            aVar.b = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.Q(bVar.m);
        }
        aVar.v = (int) bVar.au("fold_address", 0);
        bVar.p = aVar;
        return aVar;
    }

    public static JSONArray e(List<AddressTipContent> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f21079a, true, 12383);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                AddressTipContent addressTipContent = (AddressTipContent) V.next();
                if (addressTipContent != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, addressTipContent.getContent());
                    CssVO cssVO = addressTipContent.getCssVO();
                    if (cssVO != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("font_size", cssVO.getFontSize());
                        jSONObject2.put("font_color", cssVO.getFontColor());
                        jSONObject.put("css_vo", jSONObject2);
                    }
                    jSONArray.put(jSONObject);
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONArray;
    }

    public static boolean f(AddressEntity addressEntity, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{addressEntity, aVar}, null, f21079a, true, 12387);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (addressEntity == null && aVar == null) {
            return true;
        }
        if (addressEntity == null || aVar == null || !TextUtils.equals(addressEntity.getAddress_id(), aVar.f)) {
            return false;
        }
        String displayAddress = addressEntity.getDisplayAddress();
        if (!TextUtils.equals(displayAddress, aVar.q + aVar.r) || !TextUtils.equals(addressEntity.getName(), aVar.i) || !TextUtils.equals(addressEntity.getMobile(), aVar.n)) {
            return false;
        }
        return true;
    }

    public static boolean g(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar;
        if (bVar == null || (aVar = bVar.p) == null) {
            return false;
        }
        return aVar.b;
    }

    public static String h(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21079a, true, 12390);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (bVar == null) {
            return null;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(b.f21105a).h(c.f21133a).j(null);
    }

    private static boolean i(String str, List<String> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, null, f21079a, true, 12376);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (str != null && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (!TextUtils.isEmpty(str2) && com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.aop_defensor.l.l(str2), com.xunmeng.pinduoduo.aop_defensor.l.l(str))) {
                    return true;
                }
            }
        }
        return false;
    }
}
