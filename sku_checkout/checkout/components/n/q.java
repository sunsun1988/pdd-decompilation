package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.goods.model.z;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.c;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.g;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.Iterator;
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
public class q implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21390a;
    private g ak;
    private Activity al;
    private d am;
    public u b;
    public int c;

    private int an(List<com.xunmeng.pinduoduo.sku_checkout.entity.r> list, String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21390a, false, 12966);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int V = this.ak.V(list, str, z);
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.sku_checkout.entity.r rVar = (com.xunmeng.pinduoduo.sku_checkout.entity.r) V2.next();
            SkuEntity skuEntity = rVar.d;
            rVar.c = ao(skuEntity, false, false).toString();
            rVar.e = ap(skuEntity);
            if (skuEntity != null) {
                rVar.f = skuEntity.getSku_id();
            }
        }
        return V;
    }

    private CharSequence ao(SkuEntity skuEntity, boolean z, boolean z2) {
        long group_price;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f21390a, false, 12973);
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
            group_price *= I();
        }
        return SourceReFormat.regularFormatPrice(group_price);
    }

    private String ap(SkuEntity skuEntity) {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, f21390a, false, 12978);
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

    private JSONObject aq(JSONArray jSONArray, int i, int i2, boolean z, boolean z2, boolean z3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONArray, new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f21390a, false, 13070);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("browse_items", jSONArray);
            jSONObject.put("current_index", i);
            if (i2 != 0) {
                jSONObject.put("identify", i2);
            }
            jSONObject.put("show_indicator", z);
            jSONObject.put("show_label", z2);
            jSONObject.put("is_loop", z3);
        } catch (Exception e) {
            Logger.e("MultiSkuPresenter", e);
        }
        return jSONObject;
    }

    public List<g.a> C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 12998);
        if (c.f1422a) {
            return (List) c.b;
        }
        return this.ak.B();
    }

    public void D(List<g.a> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f21390a, false, 12999).f1422a) {
            return;
        }
        this.ak.C(list);
    }

    public JSONObject E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13002);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        return this.ak.r();
    }

    public JSONObject F(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21390a, false, 13005);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        return this.ak.ae(i);
    }

    public CharSequence G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13007);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return this.ak.u();
    }

    public CharSequence H(TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView}, this, f21390a, false, 13010);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return this.ak.v(textView);
    }

    public String J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13013);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.w();
    }

    public Set<String> K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13015);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return this.ak.x();
    }

    public String L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13017);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.y();
    }

    public String M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13019);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.z();
    }

    public String N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13021);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.D();
    }

    public void O(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f21390a, false, 13024).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        int q = com.xunmeng.pinduoduo.aop_defensor.l.q(this);
        int V = this.ak.V(linkedList, str, false);
        if (V == -1) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(linkedList, 0, new com.xunmeng.pinduoduo.sku_checkout.entity.r(str, ImString.getString((int) R.string.app_sku_checkout_default_goods_tip), null));
        }
        JSONArray ac = ac(linkedList);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z = true;
        } else {
            z = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject aq = aq(ac, V, q, z, true, z2);
        this.al.overridePendingTransition(0, 0);
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", aq.toString());
        bundle.putString("view_attrs", str3);
        bundle.putString("start_label", com.pushsdk.a.d);
        bundle.putString("goods_name", this.ak.W());
        bundle.putString("goods_id", this.ak.aa());
        bundle.putString("min_price", this.ak.ab());
        bundle.putString("share_url", this.ak.ac());
        Router.build("SkuPhotoBrowseActivity").with(bundle).anim(0, 0).go(this.al);
    }

    public void Q(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f21390a, false, 13033).f1422a) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("bottom_display_items");
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < jSONArray.length(); i++) {
                linkedList.add(new c.a(jSONArray.getJSONObject(i).getString("txt"), jSONArray.getJSONObject(i).getString("color"), jSONArray.getJSONObject(i).getInt("font")));
            }
            this.ak.f = T(linkedList);
        } catch (Exception e) {
            Logger.e("MultiSkuPresenter", e);
        }
    }

    public void S() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 13036).f1422a) {
            return;
        }
        this.ak.ag(new CommonCallback<c>() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.q.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21391a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, c cVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), cVar}, this, f21391a, false, 12913).f1422a) {
                    return;
                }
                if (cVar != null && cVar.f21372a) {
                    q.this.b.k(q.this.T(cVar.b()));
                } else {
                    q.this.b.k(q.this.P());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f21391a, false, 12915).f1422a) {
                    return;
                }
                super.onErrorWithOriginResponse(i, httpError, str);
                q.this.b.k(q.this.P());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f21391a, false, 12916).f1422a) {
                    return;
                }
                super.onFailure(exc);
                q.this.b.k(q.this.P());
            }
        });
    }

    public CharSequence T(List<c.a> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21390a, false, 13039);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                c.a aVar = (c.a) V.next();
                SpannableString spannableString = new SpannableString(aVar.f21373a);
                spannableString.setSpan(new v.a(ScreenUtil.dip2px(aVar.c), com.xunmeng.pinduoduo.util.r.b(aVar.b, -15395562), false), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
        }
        return spannableStringBuilder;
    }

    public void U() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 13043).f1422a) {
            return;
        }
        this.b.y();
    }

    public void V() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 13047).f1422a) {
            return;
        }
        this.b.h(true);
    }

    public void W(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f21390a, false, 13048).f1422a) {
            return;
        }
        this.ak.ad(jSONObject);
    }

    public boolean X(JSONObject jSONObject) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, f21390a, false, 13051);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            return this.ak.s(jSONObject.getJSONObject("result"));
        } catch (Exception e) {
            Logger.e("MultiSkuPresenter", e);
            return false;
        }
    }

    public boolean Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13054);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        SkuSection.NewMultiChoose o = this.ak.o();
        return o != null && com.xunmeng.pinduoduo.sku_checkout.i.a.N() && o.getConsultRecComb() == 1;
    }

    public void Z() {
        if (!com.android.efix.d.c(new Object[0], this, f21390a, false, 13057).f1422a && this.ak.q()) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.cm()) {
                this.b.g = false;
            }
            int i = this.ak.l;
            if (Y()) {
                com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuPresenter", "abNewMultiChoose 关闭一次选多款面板并回调购物车");
                this.b.y();
                this.b.x();
            } else if (i <= 1) {
                com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuPresenter", "刷新一次选多款面板，再选一款");
                this.ak.t();
                this.b.i();
            } else if (i == 2) {
                if (this.ak.m) {
                    com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuPresenter", "已选两次且购物车已打开，关闭一次选多款面板并回调购物车");
                    this.b.y();
                    this.b.x();
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuPresenter", "已选两次且购物车关闭，关闭一次选多款面板并跳购物车");
                this.b.y();
                this.b.E(0);
            } else {
                com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuPresenter", "已选三次，关闭一次选多款面板并回调购物车");
                this.b.y();
                this.b.x();
            }
        }
    }

    public void aa() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 13061).f1422a) {
            return;
        }
        if (this.ak.m) {
            com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuPresenter", "购物车已打开，直接关闭一次选多款面板");
            this.b.y();
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("MultiSkuPresenter", "购物车未打开，跳购物车");
        this.b.y();
        this.b.E(1);
    }

    public void ab(CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{charSequence}, this, f21390a, false, 13063).f1422a) {
            return;
        }
        this.b.l(charSequence);
    }

    public JSONArray ac(List<com.xunmeng.pinduoduo.sku_checkout.entity.r> list) {
        com.xunmeng.pinduoduo.sku_service.entity.a priceDisplay;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21390a, false, 13065);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku_checkout.entity.r rVar = (com.xunmeng.pinduoduo.sku_checkout.entity.r) V.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, rVar.f21642a);
                jSONObject.put("label", rVar.b);
                jSONObject.put("price", rVar.c);
                SkuEntity skuEntity = rVar.d;
                if (skuEntity != null && (priceDisplay = skuEntity.getPriceDisplay()) != null) {
                    try {
                        jSONObject.put("price_display", new JSONObject(JSONFormatUtils.toJson(priceDisplay)));
                    } catch (Exception unused) {
                    }
                }
                jSONObject.put("share_label", rVar.e);
                jSONObject.put("sku_id", rVar.f);
                jSONArray.put(jSONObject);
            } catch (JSONException unused2) {
            }
        }
        return jSONArray;
    }

    public void ad() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 13074).f1422a) {
            return;
        }
        MessageCenter.getInstance().register(this, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE);
    }

    public void ae() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 13075).f1422a) {
            return;
        }
        MessageCenter.getInstance().unregister(this, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE);
    }

    public String af() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13080);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.H();
    }

    public com.xunmeng.pinduoduo.interfaces.c ah() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 13083);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.interfaces.c) c.b;
        }
        if (j() != null) {
            return j().s();
        }
        return null;
    }

    public void aj() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 13084).f1422a) {
            return;
        }
        this.ak.t();
    }

    public void e(boolean z) {
        GoodsNumberLayoutN r;
        long currentNumber;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21390a, false, 12934).f1422a || (r = this.b.r()) == null) {
            return;
        }
        r.g();
        long K = this.ak.K();
        if (this.ak.h) {
            currentNumber = this.ak.g;
            if (z && currentNumber >= this.ak.k) {
                this.ak.J();
                return;
            }
        } else {
            currentNumber = r.getCurrentNumber();
        }
        if (currentNumber > K) {
            currentNumber = K;
        }
        r.setMaxNumber(K);
        r.b(currentNumber, true);
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 12937).f1422a) {
            return;
        }
        this.ak.I();
    }

    public void g() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 12938).f1422a) {
            return;
        }
        this.ak.L();
    }

    public String h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 12940);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.X();
    }

    public String i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 12942);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.aa();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 12943);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.ak.E() == null;
    }

    public long l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 12945);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return this.ak.K();
    }

    public void m(d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, f21390a, false, 12947).f1422a) {
            return;
        }
        this.am = dVar;
        this.ak.M(dVar);
    }

    public void n(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f21390a, false, 12948).f1422a) {
            return;
        }
        this.ak.O(str, str2);
    }

    public List<SkuItem> o(int i, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, f21390a, false, 12949);
        if (c.f1422a) {
            return (List) c.b;
        }
        return this.ak.N(i, z);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f21390a, false, 13078).f1422a) {
            return;
        }
        String str = message0.name;
        char c = 65535;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -562870152 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE)) {
            c = 0;
        }
        if (c == 0 && message0.payload.optInt("identify", 0) == com.xunmeng.pinduoduo.aop_defensor.l.q(this) && !message0.payload.optBoolean("destroy", false)) {
            q(true, o(message0.payload.optInt("page"), message0.payload.optBoolean("default_mode")));
        }
    }

    public void p(Boolean bool, SkuItem[] skuItemArr) {
        if (com.android.efix.d.c(new Object[]{bool, skuItemArr}, this, f21390a, false, 12951).f1422a) {
            return;
        }
        if (skuItemArr != null) {
            for (SkuItem skuItem : skuItemArr) {
                this.ak.P(skuItem, bool);
            }
        }
        this.ak.Q();
    }

    public void q(Boolean bool, List<SkuItem> list) {
        if (com.android.efix.d.c(new Object[]{bool, list}, this, f21390a, false, 12955).f1422a) {
            return;
        }
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                this.ak.P((SkuItem) V.next(), bool);
            }
        }
        this.ak.Q();
    }

    public void r() {
        if (com.android.efix.d.c(new Object[0], this, f21390a, false, 12957).f1422a) {
            return;
        }
        this.am.notifyDataSetChanged();
        this.b.j();
    }

    public void s(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{map, skuItem}, this, f21390a, false, 12961).f1422a) {
            return;
        }
        String u = u(skuItem);
        LinkedList linkedList = new LinkedList();
        int q = com.xunmeng.pinduoduo.aop_defensor.l.q(this);
        this.b.ae(true, false, skuItem);
        int an = an(linkedList, u, true);
        JSONArray ac = ac(linkedList);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z = true;
        } else {
            z = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject aq = aq(ac, an, q, z, true, z2);
        try {
            str = JSONFormatUtils.toJson(map);
        } catch (Exception unused) {
            str = com.pushsdk.a.d;
        }
        this.al.overridePendingTransition(0, 0);
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", aq.toString());
        bundle.putString("view_attrs", str);
        if (skuItem != null) {
            str2 = skuItem.desc;
        } else {
            str2 = null;
        }
        bundle.putString("start_label", str2);
        bundle.putString("goods_name", this.ak.W());
        bundle.putString("goods_id", i());
        bundle.putString("share_url", this.ak.ac());
        Router.build("SkuPhotoBrowseActivity").with(bundle).anim(0, 0).go(this.al);
    }

    public void t(TextView textView) {
        if (com.android.efix.d.c(new Object[]{textView}, this, f21390a, false, 12984).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_sku_checkout_multi_sku_make_sure), Integer.valueOf(this.ak.A() + 1)));
        EventTrackSafetyUtils.with(this.al).pageElSn(6664145).impr().track();
    }

    public String u(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, f21390a, false, 12985);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.S(skuItem);
    }

    public String v(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, f21390a, false, 12988);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ak.T(skuItem);
    }

    public com.xunmeng.pinduoduo.checkout_core.data.g w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 12992);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.g) c.b;
        }
        return this.ak.p();
    }

    public int x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21390a, false, 12997);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ak.A();
    }

    public void A(boolean z) {
        this.ak.m = z;
    }

    public void B(int i) {
        this.ak.l = i;
    }

    public long I() {
        return this.ak.g;
    }

    public CharSequence P() {
        return this.ak.f;
    }

    public void R(CharSequence charSequence) {
        this.ak.f = charSequence;
    }

    public z ag() {
        return this.ak.n;
    }

    public void ai(boolean z) {
        this.b.g = z;
    }

    public void d(long j) {
        this.ak.g = j;
    }

    public aa j() {
        return this.ak.e;
    }

    public int y() {
        return this.ak.l;
    }

    public boolean z() {
        return this.ak.m;
    }

    public q(u uVar, com.xunmeng.pinduoduo.sku_checkout.d.d dVar, Activity activity) {
        this.b = uVar;
        this.al = activity;
        this.ak = new g(this, dVar, activity);
    }
}
