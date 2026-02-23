package com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.pay_core.f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends c {
    public String d;
    public final com.xunmeng.pinduoduo.pay_ui.unipayment.item.a e;
    public boolean f;
    public final MessageReceiver g;
    private Fragment j;

    private void k() {
        Fragment fragment;
        if (!this.f && (fragment = this.j) != null && fragment.isAdded()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074jc", "0");
            this.f = true;
            MessageCenter.getInstance().register(this.g, "MSG_BIND_INSTALLMENT_CREDIT_CARD");
            this.j.getLifecycle().a(new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.CreditCardInstallmentBehavior$1
                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onDestroy(LifecycleOwner lifecycleOwner) {
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00074iD", "0");
                    a.this.f = false;
                    MessageCenter.getInstance().unregister(a.this.g);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onCreate(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.a(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onPause(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.d(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onResume(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.c(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onStart(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.b(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onStop(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.e(this, lifecycleOwner);
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.c, com.xunmeng.pinduoduo.pay_core.unipayment.item.b
    public void a(Fragment fragment) {
        if (this.j != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074iN", "0");
        } else {
            this.j = fragment;
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.c, com.xunmeng.pinduoduo.pay_core.unipayment.item.b
    public boolean b(com.xunmeng.pinduoduo.pay_core.unipayment.b.c cVar) {
        if (!this.e.D) {
            h();
            return true;
        }
        return false;
    }

    public a(com.xunmeng.pinduoduo.pay_ui.unipayment.item.a aVar) {
        super(aVar);
        this.f = false;
        this.g = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior.a.1
            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                if (l.R("MSG_BIND_INSTALLMENT_CREDIT_CARD", message0.name)) {
                    String e = f.e("Pay.CreditCardInstallmentBehavior", message0.payload, "tag");
                    if (a.this.d != null && l.R(a.this.d, e)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074iM", "0");
                        boolean optBoolean = message0.payload.optBoolean("extra_is_added_card");
                        String e2 = f.e("Pay.CreditCardInstallmentBehavior", message0.payload, "extra_selected_card_id");
                        com.xunmeng.pinduoduo.pay_core.unipayment.item.a aVar2 = a.this.e.G;
                        if (aVar2 != null) {
                            aVar2.a(optBoolean, e2, a.this.e.I());
                        }
                    }
                }
            }
        };
        this.e = aVar;
    }

    public void h() {
        JsonElement jsonElement;
        k();
        JSONObject jSONObject = new JSONObject();
        try {
            com.xunmeng.pinduoduo.pay_core.entity.creditcard.a aVar = this.e.F;
            JSONObject jSONObject2 = null;
            if (aVar != null && (jsonElement = aVar.b) != null && !jsonElement.isJsonNull()) {
                jSONObject2 = k.a(jsonElement.toString());
            }
            jSONObject.put("amount", this.e.E);
            String I = this.e.I();
            if (!TextUtils.isEmpty(I)) {
                jSONObject.put("selected_bind_id", I);
            }
            jSONObject.put("extra", jSONObject2);
            jSONObject.put("activity_style_", "1");
            String valueOf = String.valueOf(System.currentTimeMillis());
            this.d = valueOf;
            jSONObject.put("tag", valueOf);
        } catch (JSONException e) {
            Logger.e("Pay.CreditCardInstallmentBehavior", e);
        }
        Fragment fragment = this.j;
        if (fragment != null && fragment.isAdded()) {
            RouterService.getInstance().builder(this.j.getContext(), "wallet_select_installment_card.html").s(jSONObject).r();
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074jb", "0");
        }
    }
}
