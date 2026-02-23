package com.xunmeng.pinduoduo.sku_checkout.checkout.components;

import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.entity.order.OrderResponse;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21257a;
    public com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a A;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a B;
    public com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a C;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a D;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.e E;
    public String F;
    public String G;
    public long H;
    public int I;
    public long J;
    public String K;
    public String L;
    public boolean M;
    public boolean N;
    public Bundle O;
    public boolean P;
    public int Q;
    public int R;
    public String S;
    public int W;
    public int X;
    public String Y;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.f aa;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.a b;
    private List<PayButtonContent> ba;
    private List<PayButtonContent> bb;
    public String c;
    public String d;
    public String e;
    public String f;
    public long g;
    public String h;
    public long i;
    public String j;
    public boolean k;
    public boolean l;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a m;
    public JsonElement n;
    public OrderResponse o;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a p;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a q;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a r;
    public com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c s;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.a t;
    public q u;
    public AdditionalDisplayVo v;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a w;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.b x;
    public g y;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a z;
    public boolean T = true;
    public boolean U = false;
    public boolean V = false;
    public String Z = null;

    public JsonObject aL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21257a, false, 12800);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        JsonObject jsonObject = null;
        if (aVar == null) {
            return null;
        }
        Map<String, String> B = aVar.B();
        if (aU() && B != null && !B.isEmpty()) {
            jsonObject = new JsonObject();
            for (Map.Entry<String, String> entry : B.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    jsonObject.addProperty(entry.getKey(), entry.getValue());
                }
            }
        }
        return jsonObject;
    }

    public Map<String, String> aM() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21257a, false, 12803);
        if (c.f1422a) {
            return (Map) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        return aVar.B();
    }

    public Map<String, String> aP() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21257a, false, 12805);
        if (c.f1422a) {
            return (Map) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        return aVar.D();
    }

    public void aS() {
        long j;
        long j2;
        if (com.android.efix.d.c(new Object[0], this, f21257a, false, 12807).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar != null) {
            j = aVar.A;
        } else {
            j = 0;
        }
        if (j > 0) {
            j2 = j * 1000;
        } else {
            j2 = 1800000;
        }
        this.J = p.c(TimeStamp.getRealLocalTime()) + j2;
    }

    public boolean aT() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21257a, false, 12809);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku_checkout.i.a.O() && this.N;
    }

    public boolean aU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21257a, false, 12811);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku_checkout.i.a.bl() || (!TextUtils.isEmpty(this.c) && TextUtils.equals(this.d, this.c));
    }

    public void ab(com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{aVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21257a, false, 12775).f1422a) {
            return;
        }
        this.b = aVar;
        ac(z);
    }

    public void ac(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21257a, false, 12777).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            this.c = aVar.g;
            this.d = this.b.g;
            this.e = this.b.h;
            this.f = this.b.i;
            this.h = this.b.j;
            this.i = this.b.k;
            this.j = this.b.l;
            this.K = this.b.b;
        } else {
            this.c = null;
            this.e = null;
            this.f = null;
            this.h = null;
            this.i = 0L;
            this.j = null;
        }
        if (!z) {
            this.m = null;
            bc();
        }
        am(null);
        this.r = null;
        this.p = null;
        this.q = null;
        this.s = null;
        this.t = null;
        this.A = null;
        this.C = null;
        this.l = false;
        this.J = 0L;
    }

    public JsonElement af() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21257a, false, 12778);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        if (this.k) {
            if (!aU()) {
                return null;
            }
            return aL();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(aVar.B, this.m.C);
    }

    public JsonElement ag() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21257a, false, 12780);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        JsonObject jsonObject = new JsonObject();
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax = ax();
        if (ax != null) {
            jsonObject.addProperty("pay_app_id", Integer.valueOf(com.xunmeng.pinduoduo.pay_core.a.a(ax.b.type)));
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar = this.p;
        if (aVar != null && aVar.b) {
            jsonObject.addProperty("address_gift_status", (Number) 1);
        }
        if (this.M) {
            jsonObject.addProperty("hmt_conso_tip_not_use", "1");
        }
        int i = this.W;
        if (i > 0) {
            jsonObject.addProperty("neck_bar_vo_type", Integer.valueOf(i));
        }
        int i2 = this.X;
        if (i2 > 0) {
            jsonObject.addProperty("goods_waist_vo_type", Integer.valueOf(i2));
        }
        return jsonObject;
    }

    public JsonElement ah(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21257a, false, 12782);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        JsonElement ag = ag();
        if (ag instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) ag;
            jsonObject.remove("address_gift_status");
            if (z) {
                jsonObject.addProperty("address_gift_status", (Number) 1);
            }
        }
        return ag;
    }

    public boolean an(String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21257a, false, 12784);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar == null) {
            return z;
        }
        JsonElement jsonElement = aVar.U;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsBoolean();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return z;
    }

    public boolean ao(String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21257a, false, 23114);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar == null) {
            return z;
        }
        JsonElement jsonElement = aVar.V;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsBoolean();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return z;
    }

    public int ap(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f21257a, false, 12786);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar == null) {
            return i;
        }
        JsonElement jsonElement = aVar.V;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsInt();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return i;
    }

    public int aq(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f21257a, false, 23119);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar == null) {
            return i;
        }
        JsonElement jsonElement = aVar.U;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsInt();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return i;
    }

    public String ar(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f21257a, false, 12787);
        if (c.f1422a) {
            return (String) c.b;
        }
        JsonElement ad = ad();
        if (ad != null && ad.isJsonObject()) {
            JsonObject asJsonObject = ad.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsString();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                    return com.pushsdk.a.d;
                }
            }
            return com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    public String as(String str) {
        JsonElement jsonElement;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f21257a, false, 12790);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.m != null && !TextUtils.isEmpty(str) && (jsonElement = this.m.U) != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsString();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return null;
    }

    public long at(String str, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f21257a, false, 12792);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        JsonElement ai = ai();
        if (ai != null && ai.isJsonObject()) {
            JsonObject asJsonObject = ai.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsLong();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return j;
    }

    public long au(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f21257a, false, 12795);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        JsonElement ai = ai();
        if (ai != null && ai.isJsonObject()) {
            JsonObject asJsonObject = ai.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsInt();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return i;
    }

    public long av(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f21257a, false, 23128);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        JsonElement aj = aj();
        if (aj != null && aj.isJsonObject()) {
            JsonObject asJsonObject = aj.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsInt();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return i;
    }

    public String aw(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, f21257a, false, 12797);
        if (c.f1422a) {
            return (String) c.b;
        }
        JsonElement ai = ai();
        if (ai != null && ai.isJsonObject()) {
            JsonObject asJsonObject = ai.getAsJsonObject();
            if (asJsonObject.has(str)) {
                try {
                    return asJsonObject.get(str).getAsString();
                } catch (Exception e) {
                    Logger.e("CheckoutEntity", e);
                }
            }
        }
        return str2;
    }

    @Deprecated
    public void ay(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f21257a, false, 12799).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.M(this);
    }

    private void bc() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = this.B;
        if (aVar != null) {
            aVar.c = null;
            this.B.d = null;
            this.B.e = null;
        }
    }

    public int aA() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.o;
        }
        return 0;
    }

    public int aB() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.p;
        }
        return 0;
    }

    public String aC() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.q;
        }
        return null;
    }

    public String aD() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.u;
        }
        return null;
    }

    public String aE() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.r;
        }
        return null;
    }

    public int aF() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.x;
        }
        return 0;
    }

    public String aG() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.s;
        }
        return null;
    }

    public int aH() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.v;
        }
        return 0;
    }

    public String aI() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.m;
        }
        return null;
    }

    public String aJ() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.t;
        }
        return null;
    }

    public ForwardProps aK() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.f21474a;
        }
        return null;
    }

    public int aN() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.w;
        }
        return 0;
    }

    public void aO(int i) {
        this.I = i;
        if (i != 0) {
            this.R = i;
        }
    }

    public JsonElement aQ() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        return aVar.c;
    }

    public JsonElement aR() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        return aVar.d;
    }

    public boolean aZ() {
        boolean z = this.V;
        this.V = !z;
        return z;
    }

    public JsonElement ad() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar != null) {
            return aVar.B;
        }
        return null;
    }

    public JsonElement ae() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar != null) {
            return aVar.K;
        }
        return null;
    }

    public JsonElement ai() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar != null) {
            return aVar.E;
        }
        return null;
    }

    public JsonElement aj() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar != null) {
            return aVar.F;
        }
        return null;
    }

    public JsonElement ak() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.m;
        if (aVar != null) {
            return aVar.D;
        }
        return null;
    }

    public String al() {
        OrderResponse orderResponse = this.o;
        if (orderResponse != null) {
            return orderResponse.order_sn;
        }
        return null;
    }

    public void am(OrderResponse orderResponse) {
        this.o = orderResponse;
        if (orderResponse != null) {
            this.S = orderResponse.order_sn;
        }
    }

    public com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax() {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = this.s;
        if (cVar == null) {
            return null;
        }
        return cVar.b;
    }

    public int az() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = this.b;
        if (aVar != null) {
            return aVar.n;
        }
        return 0;
    }

    public void aW(List<PayButtonContent> list) {
        this.ba = list;
    }

    public void aY(List<PayButtonContent> list) {
        this.bb = list;
    }

    public List<PayButtonContent> aV() {
        return this.ba;
    }

    public List<PayButtonContent> aX() {
        return this.bb;
    }
}
