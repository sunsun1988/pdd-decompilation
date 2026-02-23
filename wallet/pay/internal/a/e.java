package com.xunmeng.pinduoduo.wallet.pay.internal.a;

import android.text.TextUtils;
import com.aimi.android.common.interfaces.TagFactory;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.s;
import com.xunmeng.pinduoduo.wallet.common.auth.status.ChallengeFactorResp;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.network.g;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.pay.internal.a.c;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.InstallmentCardListResponse;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeInfo;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e implements d {
    public static com.android.efix.a t;
    public com.xunmeng.pinduoduo.arch.foundation.a.e<String> u;
    private TagFactory w;
    private final boolean x = com.xunmeng.pinduoduo.wallet.pay.internal.c.a.b();

    private void A(c.n nVar, a aVar, boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{nVar, aVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, t, false, 18384).f1422a) {
            return;
        }
        g y = y();
        if (z) {
            i = 100011;
        } else {
            i = 100153;
        }
        g c = y.c("service_code", Integer.valueOf(i)).c("total_amount", nVar.g).c("prepay_id", nVar.e).c("extend_pay_info", nVar.o).c("merchant_id", nVar.f).c("promotion_flow_id_list", nVar.m).c("ext_promotion_info", nVar.n).c("pay_type_info_list", D(nVar)).c("wormhole_ext_map", nVar.p).c("wormhole_extend_map_info", nVar.q).c("bind_pay", Boolean.valueOf(nVar.b)).c("use_balance", Boolean.valueOf(nVar.c)).c("biometry_fallback_reason", Integer.valueOf(nVar.s));
        if (z) {
            c.c("pay_token", nVar.f25756a);
        }
        if (!TextUtils.isEmpty(nVar.t)) {
            c.e("cvv_code", nVar.t);
        }
        if (!TextUtils.isEmpty(nVar.u)) {
            c.c("out_fee_amount", nVar.u);
        }
        if (this.x) {
            c.c("sign_type", Integer.valueOf(nVar.l));
        }
        if (!TextUtils.isEmpty(nVar.d)) {
            c.c("verify_ticket", nVar.d);
            c.c("support_combine_pay", Boolean.valueOf(nVar.r));
        }
        if (!TextUtils.isEmpty(nVar.A)) {
            c.c("process_id", nVar.A);
        }
        if (nVar.k) {
            c.c("sign_default_selected", "1");
        }
        n.h(E(), c, B(aVar));
    }

    private com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> B(a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, t, false, 18398);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.wallet.common.network.a) c.b;
        }
        return C(false, null, aVar);
    }

    private com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> C(final boolean z, final String str, final a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, aVar}, this, t, false, 18399);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.wallet.common.network.a) c.b;
        }
        return new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.a.e.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                e.this.v(z, str, aVar, i, httpError, jSONObject, action);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: f */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.b(jSONObject);
                }
            }
        };
    }

    private com.google.gson.g D(c.j jVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jVar}, this, t, false, 18401);
        if (c.f1422a) {
            return (com.google.gson.g) c.b;
        }
        com.google.gson.g gVar = new com.google.gson.g();
        if (jVar.j != null) {
            Iterator V = l.V(jVar.j);
            while (V.hasNext()) {
                PayTypeInfo payTypeInfo = (PayTypeInfo) V.next();
                if (payTypeInfo != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("pay_amt", payTypeInfo.payAmount);
                    jsonObject.addProperty("pay_type", Integer.valueOf(payTypeInfo.payType));
                    if (!TextUtils.isEmpty(payTypeInfo.bindId)) {
                        jsonObject.addProperty("pay_voucher", payTypeInfo.bindId);
                    }
                    gVar.d(jsonObject);
                }
            }
        } else {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("pay_amt", jVar.g);
            jsonObject2.addProperty("pay_type", Integer.valueOf(jVar.h));
            if (!TextUtils.isEmpty(jVar.i)) {
                jsonObject2.addProperty("pay_voucher", jVar.i);
            }
            gVar.d(jsonObject2);
        }
        return gVar;
    }

    private Object E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, t, false, 18402);
        if (c.f1422a) {
            return c.b;
        }
        TagFactory tagFactory = this.w;
        if (tagFactory != null) {
            return tagFactory.requestTag();
        }
        return null;
    }

    private g F(c.j jVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jVar}, this, t, false, 18403);
        if (c.f1422a) {
            return (g) c.b;
        }
        g c2 = y().c("ext_promotion_info", jVar.n).c("extend_pay_info", jVar.o).c("wormhole_ext_map", jVar.p).c("wormhole_extend_map_info", jVar.q).c("total_amount", jVar.g).c("prepay_id", jVar.e).c("merchant_id", jVar.f).c("promotion_flow_id_list", jVar.m).c("support_combine_pay", Boolean.valueOf(jVar.r)).c("biometry_fallback_reason", Integer.valueOf(jVar.s));
        if (!jVar.w) {
            c2.c("pay_type_info_list", D(jVar));
        }
        if (!TextUtils.isEmpty(jVar.t)) {
            c2.e("cvv_code", jVar.t);
        }
        if (!TextUtils.isEmpty(jVar.u)) {
            c2.c("out_fee_amount", jVar.u);
        }
        if (jVar.k) {
            c2.c("sign_default_selected", "1");
        }
        if (this.x) {
            c2.c("sign_type", Integer.valueOf(jVar.l));
        }
        return c2;
    }

    private g y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, t, false, 18378);
        if (c.f1422a) {
            return (g) c.b;
        }
        g gVar = new g();
        com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar = this.u;
        if (eVar != null) {
            String str = eVar.get();
            if (!TextUtils.isEmpty(str)) {
                gVar.c("wallet_dis_language", str);
            }
        }
        return gVar;
    }

    private g z(c.p pVar) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{pVar}, this, t, false, 18380);
        if (c.f1422a) {
            return (g) c.b;
        }
        g c2 = y().c("service_code", 100010).c("prepay_id", pVar.j).c("merchant_id", pVar.k);
        pVar.getClass();
        g c3 = c2.c("support_biometric_type", 1).c("support_verify_biometric", pVar.p);
        if (!pVar.l) {
            str = "0";
        } else {
            str = "1";
        }
        g c4 = c3.c("from_otherapp", str);
        if (!TextUtils.isEmpty(pVar.n)) {
            c4.c("bind_id", pVar.n);
        }
        if (!TextUtils.isEmpty(pVar.q)) {
            c4.c("cashier_query_scene", pVar.q);
        }
        if (!TextUtils.isEmpty(pVar.m)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kk", "0");
            try {
                JSONObject a2 = k.a(pVar.m);
                Iterator<String> keys = a2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.equals("front_extra_params", next)) {
                        c4.c(next, a2.optString(next));
                    }
                }
                if (a2.optInt("change_card_pay") == 1) {
                    c4.c("cashier_query_scene", 1);
                }
            } catch (JSONException e) {
                Logger.e("DDPay.WalletPayModelImpl", e);
            }
        }
        return c4;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void c(c.p pVar, com.xunmeng.pinduoduo.wallet.common.network.a<PayInfoResult> aVar) {
        if (com.android.efix.d.c(new Object[]{pVar, aVar}, this, t, false, 18379).f1422a) {
            return;
        }
        n.h(E(), z(pVar), aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void d(c.a aVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar2) {
        if (com.android.efix.d.c(new Object[]{aVar, aVar2}, this, t, false, 18381).f1422a) {
            return;
        }
        g z = z(aVar);
        g c = z.c("service_code", 100095).c("pay_type", Integer.valueOf(aVar.f25744a)).c("bind_id", aVar.c).c("card_type", aVar.b).c("bank_code", aVar.d).c("use_balance", Boolean.valueOf(aVar.e)).c("is_preload", Boolean.valueOf(aVar.g)).c("input_password_num", Integer.valueOf(aVar.h));
        aVar.getClass();
        c.c("support_biometric_type", 1).c("support_verify_biometric", aVar.p).c("wormhole_extend_map_info", aVar.i);
        if (aVar.f > 0) {
            z.c("last_show_time", Long.valueOf(aVar.f));
        }
        n.h(E(), z, aVar2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void e(c.n nVar, a aVar) {
        if (com.android.efix.d.c(new Object[]{nVar, aVar}, this, t, false, 18382).f1422a) {
            return;
        }
        A(nVar, aVar, true);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void f(c.n nVar, a aVar) {
        if (com.android.efix.d.c(new Object[]{nVar, aVar}, this, t, false, 18383).f1422a) {
            return;
        }
        A(nVar, aVar, false);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void g(c.o oVar, a aVar) {
        if (com.android.efix.d.c(new Object[]{oVar, aVar}, this, t, false, 18385).f1422a) {
            return;
        }
        g c = y().c("service_code", 100160).c("total_amount", oVar.g).c("prepay_id", oVar.e).c("extend_pay_info", oVar.o).c("merchant_id", oVar.f).c("promotion_flow_id_list", oVar.m).c("ext_promotion_info", oVar.n).c("pay_type_info_list", D(oVar)).c("wormhole_ext_map", oVar.p).c("biometry_fallback_reason", Integer.valueOf(oVar.s)).c("virtual_ticket", oVar.f25757a);
        if (oVar.k) {
            c.c("sign_default_selected", "1");
        }
        if (this.x) {
            c.c("sign_type", Integer.valueOf(oVar.l));
        }
        if (!TextUtils.isEmpty(oVar.t)) {
            c.e("cvv_code", oVar.t);
        }
        if (!TextUtils.isEmpty(oVar.u)) {
            c.c("out_fee_amount", oVar.u);
        }
        n.h(E(), c, B(aVar));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void h(c.i iVar, a aVar) {
        if (com.android.efix.d.c(new Object[]{iVar, aVar}, this, t, false, 18386).f1422a) {
            return;
        }
        g g = y().c("service_code", 100012).f("pay_password", iVar.f25752a).c("total_amount", iVar.g).c("prepay_id", iVar.e).c("extend_pay_info", iVar.o).c("merchant_id", iVar.f).c("promotion_flow_id_list", iVar.m).c("ext_promotion_info", iVar.n).c("pay_type_info_list", D(iVar)).c("support_biometric_pay", Boolean.valueOf(iVar.c)).c("wormhole_ext_map", iVar.p).c("wormhole_extend_map_info", iVar.q).c("support_combine_pay", Boolean.valueOf(iVar.r)).c("biometry_fallback_reason", Integer.valueOf(iVar.s)).c("sign_type", Integer.valueOf(iVar.l)).c("client_extend_info", iVar.d).g("prepay_id", iVar.e);
        if (!TextUtils.isEmpty(iVar.t)) {
            g.e("cvv_code", iVar.t);
        }
        if (!TextUtils.isEmpty(iVar.u)) {
            g.c("out_fee_amount", iVar.u);
        }
        if (!TextUtils.isEmpty(iVar.b)) {
            g.c("biz_type", iVar.b);
        }
        if (iVar.k) {
            g.c("sign_default_selected", "1");
        }
        n.h(E(), g, C(iVar.v, iVar.e, aVar));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void i(c.C0941c c0941c, a aVar) {
        if (com.android.efix.d.c(new Object[]{c0941c, aVar}, this, t, false, 18387).f1422a) {
            return;
        }
        g c = y().c("service_code", 100012).c("verify_ticket", c0941c.f25746a).c("total_amount", c0941c.g).c("prepay_id", c0941c.e).c("extend_pay_info", c0941c.o).c("merchant_id", c0941c.f).c("promotion_flow_id_list", c0941c.m).c("ext_promotion_info", c0941c.n).c("pay_type_info_list", D(c0941c)).c("wormhole_ext_map", c0941c.p).c("wormhole_extend_map_info", c0941c.q).c("support_combine_pay", Boolean.valueOf(c0941c.r)).c("support_biometric_pay", Boolean.valueOf(c0941c.b));
        if (c0941c.k) {
            c.c("sign_default_selected", "1");
        }
        if (this.x) {
            c.c("sign_type", Integer.valueOf(c0941c.l));
        }
        if (!TextUtils.isEmpty(c0941c.t)) {
            c.e("cvv_code", c0941c.t);
        }
        if (!TextUtils.isEmpty(c0941c.u)) {
            c.c("out_fee_amount", c0941c.u);
        }
        n.h(E(), c, B(aVar));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void j(c.k kVar, a aVar) {
        if (com.android.efix.d.c(new Object[]{kVar, aVar}, this, t, false, 18392).f1422a) {
            return;
        }
        n.h(E(), F(kVar).c("service_code", 100190).c("total_amount", kVar.g).c("first_fail_pay_tool", kVar.f25753a).c("available_pay_tool_list", kVar.b).c("verify_type", 2).c("cipher_text", kVar.c), B(aVar));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void k(c.d dVar, com.xunmeng.pinduoduo.wallet.common.network.a<ChallengeFactorResp> aVar) {
        if (com.android.efix.d.c(new Object[]{dVar, aVar}, this, t, false, 18388).f1422a) {
            return;
        }
        n.h(E(), y().c("service_code", 100034).c("business_id", dVar.f25747a), aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void l(c.e eVar, a aVar) {
        if (com.android.efix.d.c(new Object[]{eVar, aVar}, this, t, false, 18389).f1422a) {
            return;
        }
        g c = y().c("service_code", 100037).c("verify_type", 3).c("challenge_factor", eVar.f25748a).c("sign", eVar.b).c("penetrate_field", eVar.c).c("total_amount", eVar.g).c("prepay_id", eVar.e).c("extend_pay_info", eVar.o).c("merchant_id", eVar.f).c("promotion_flow_id_list", eVar.m).c("ext_promotion_info", eVar.n).c("pay_type_info_list", D(eVar)).c("support_combine_pay", Boolean.valueOf(eVar.r)).c("wormhole_extend_map_info", eVar.q);
        if (!TextUtils.isEmpty(eVar.t)) {
            c.e("cvv_code", eVar.t);
        }
        if (!TextUtils.isEmpty(eVar.u)) {
            c.c("out_fee_amount", eVar.u);
        }
        if (eVar.k) {
            c.c("sign_default_selected", "1");
        }
        if (this.x) {
            c.c("sign_type", Integer.valueOf(eVar.l));
        }
        n.h(E(), c, C(eVar.v, eVar.e, aVar));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void m(c.h hVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar) {
        if (com.android.efix.d.c(new Object[]{hVar, aVar}, this, t, false, 18390).f1422a) {
            return;
        }
        n.h(E(), y().c("service_code", 100035).c("reset_public_key", 1).c("public_key", hVar.b).c("pay_token", hVar.f25751a).c("sign", hVar.c).c("biometric_type", "1"), aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void n(c.h hVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar) {
        if (com.android.efix.d.c(new Object[]{hVar, aVar}, this, t, false, 18391).f1422a) {
            return;
        }
        n.h(E(), y().c("service_code", 100031).c("public_key", hVar.b).c("pay_token", hVar.f25751a).c("sign", hVar.c).c("prepay_id", hVar.d).c("biometric_type", "1").c("open_type", hVar.e), aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void o(c.l lVar, a aVar) {
        if (com.android.efix.d.c(new Object[]{lVar, aVar}, this, t, false, 18393).f1422a) {
            return;
        }
        g c = y().c("service_code", 100039).c("total_amount", lVar.g).c("prepay_id", lVar.e).c("extend_pay_info", lVar.o).c("merchant_id", lVar.f).c("promotion_flow_id_list", lVar.m).c("ext_promotion_info", lVar.n).c("pay_token", lVar.f25754a).c("sms_code", lVar.b).c("pay_type_info_list", D(lVar)).c("wormhole_ext_map", lVar.p).c("wormhole_extend_map_info", lVar.q).c("support_combine_pay", Boolean.valueOf(lVar.r)).c("biometry_fallback_reason", Integer.valueOf(lVar.s));
        if (lVar.k) {
            c.c("sign_default_selected", "1");
        }
        if (this.x) {
            c.c("sign_type", Integer.valueOf(lVar.l));
        }
        if (!TextUtils.isEmpty(lVar.t)) {
            c.e("cvv_code", lVar.t);
        }
        if (!TextUtils.isEmpty(lVar.u)) {
            c.c("out_fee_amount", lVar.u);
        }
        n.h(E(), c, B(aVar));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void p(c.m mVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar) {
        if (com.android.efix.d.c(new Object[]{mVar, aVar}, this, t, false, 18394).f1422a) {
            return;
        }
        n.h(E(), s.a(mVar.f25755a, mVar.b), aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void q(c.g gVar, com.xunmeng.pinduoduo.wallet.common.network.a<InstallmentCardListResponse> aVar) {
        if (com.android.efix.d.c(new Object[]{gVar, aVar}, this, t, false, 18395).f1422a) {
            return;
        }
        g c = y().c("service_code", 100119).c("amount", Long.valueOf(gVar.f25750a));
        if (!TextUtils.isEmpty(gVar.b)) {
            c.c("selected_bind_id", gVar.b);
        }
        JSONObject jSONObject = gVar.c;
        if (jSONObject != null) {
            c.d("extra", jSONObject.toString());
        }
        n.h(E(), c, aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void r(c.b bVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar) {
        if (com.android.efix.d.c(new Object[]{bVar, aVar}, this, t, false, 18397).f1422a) {
            return;
        }
        n.h(E(), y().c("service_code", 100138).c("public_key", bVar.f25745a).c("sms_code", bVar.b).c("prepay_id", bVar.c).c("pay_token", bVar.d).c("support_digital_cert", Boolean.valueOf(com.xunmeng.pinduoduo.wallet.common.dc.b.o())), aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void s(c.f fVar, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar) {
        if (com.android.efix.d.c(new Object[]{fVar, aVar}, this, t, false, 18396).f1422a) {
            return;
        }
        n.h(E(), y().c("service_code", 100049).c("contract_id", fVar.f25749a).c("verify_type", 2).c("token", fVar.b).c("limit_amount", Integer.valueOf(fVar.c)).c("prepay_id", fVar.d), aVar);
    }

    public void v(boolean z, String str, final a aVar, int i, HttpError httpError, final JSONObject jSONObject, Action action) {
        String str2;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, aVar, new Integer(i), httpError, jSONObject, action}, this, t, false, 18400).f1422a) {
            return;
        }
        if (jSONObject != null) {
            str2 = jSONObject.optString("payment_portfolio_id");
        } else {
            str2 = null;
        }
        if (httpError != null && com.xunmeng.pinduoduo.wallet.common.f.c.h(httpError.getError_code())) {
            z2 = true;
        }
        com.xunmeng.pinduoduo.wallet.common.f.a aVar2 = new com.xunmeng.pinduoduo.wallet.common.f.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.a.e.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25759a;

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void d(com.xunmeng.pinduoduo.wallet.common.f.b bVar) {
                a aVar3;
                if (!com.android.efix.d.c(new Object[]{bVar}, this, f25759a, false, 18372).f1422a && (aVar3 = aVar) != null) {
                    aVar3.b(jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void e(int i2, HttpError httpError2) {
                a aVar3;
                if (!com.android.efix.d.c(new Object[]{new Integer(i2), httpError2}, this, f25759a, false, 18373).f1422a && (aVar3 = aVar) != null) {
                    aVar3.a(i2, httpError2, null, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void f(String str3) {
                String str4;
                if (com.android.efix.d.c(new Object[]{str3}, this, f25759a, false, 18375).f1422a) {
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Kg\u0005\u0007%s", "0", str3);
                if (aVar != null) {
                    if (e.this.u != null) {
                        str4 = e.this.u.get();
                    } else {
                        str4 = null;
                    }
                    aVar.c(com.xunmeng.pinduoduo.wallet.common.c.a.c(R.string.wallet_common_error_unknown, str4));
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public boolean c() {
                return true;
            }
        };
        if (z2) {
            if (!TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.wallet.common.f.c.b(str2, aVar2);
                return;
            }
            HashMap hashMap = new HashMap();
            l.I(hashMap, "prepay_id", str);
            l.I(hashMap, "is_foreign", String.valueOf(z));
            WalletMarmot.d(WalletMarmot.MarmotError.FOREIGN_CARD_PAY_ERROR).g(hashMap).l();
            com.xunmeng.pinduoduo.wallet.common.f.c.e(str, aVar2);
        } else if (aVar != null) {
            aVar.a(i, httpError, jSONObject, action);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void a(TagFactory tagFactory) {
        this.w = tagFactory;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.d
    public void b(com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar) {
        this.u = eVar;
    }
}
