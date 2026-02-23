package com.xunmeng.pinduoduo.app_pay.core.cell;

import android.support.v4.app.FragmentActivity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7677a;
    public boolean b;
    private boolean g;
    private final JSONObject h;

    public void c(String str) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072cA", "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "error_info", str);
        com.xunmeng.pinduoduo.app_pay.e.l(60092, "免密二次确认弹框回调异常降级普通支付", hashMap);
        this.g = true;
        super.dispatch();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d, com.xunmeng.pinduoduo.app_pay.core.cell.a
    public void dispatch() {
        this.callback.d(getPeriod(), this.mPayInfo);
        this.g = false;
        this.b = false;
        try {
            FragmentActivity activity = this.mFragment.getActivity();
            JSONObject jSONObject = this.h;
            jSONObject.getClass();
            com.xunmeng.pinduoduo.popup.highlayer.a.b m = com.xunmeng.pinduoduo.popup.j.w().c("sku_nonpwd_pay_reconfirm_popup").b("sku_nonpwd_pay_reconfirm_popup.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order_v2%2Fget_config%2Fsku_nonpwd_pay_reconfirm_popup&lego_type=v8&rp=0").d(jSONObject.optString("double_confirm_alert_info")).o(5000).m().s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.e.1
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str) {
                    super.b(aVar, i, str);
                    Logger.logE("Pay.ConfirmSignedPayCell", "load error." + i + str, "0");
                    e.this.c("load error");
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                    JSONObject jSONObject2;
                    super.e(aVar, popupState, popupState2);
                    if (popupState2 == PopupState.IMPRN) {
                        e.this.b = true;
                    } else if (popupState2 != PopupState.DISMISSED) {
                    } else {
                        Object completeResult = aVar.getCompleteResult();
                        if (completeResult instanceof JSONObject) {
                            jSONObject2 = (JSONObject) completeResult;
                        } else {
                            jSONObject2 = null;
                        }
                        String str = "0";
                        if (jSONObject2 == null) {
                            Logger.logI("Pay.ConfirmSignedPayCell", "onStateChange dismiss LoadSuccess: " + e.this.b, "0");
                            if (e.this.b) {
                                e.this.sendMessage(3);
                                return;
                            }
                            return;
                        }
                        int optInt = jSONObject2.optInt("close_type");
                        boolean optBoolean = jSONObject2.optBoolean("checked");
                        Logger.logI("Pay.ConfirmSignedPayCell", "callback closeType: " + optInt + " checked: " + optBoolean, "0");
                        if (optInt != 0) {
                            if (optInt != 1) {
                                e.this.c("unknown type");
                            } else {
                                e.this.f7677a = true;
                                PayParam payParam = e.this.mPayParam;
                                if (optBoolean) {
                                    str = "1";
                                }
                                payParam.addExtra("sign_confirm_check", str);
                            }
                        } else {
                            e.this.f7677a = false;
                            e.this.sendMessage(3);
                        }
                        e.super.dispatch();
                    }
                }
            }).r(f.b).m();
            activity.getClass();
            m.A(activity);
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072cA", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "error_info", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            com.xunmeng.pinduoduo.app_pay.e.l(60091, "无法启动免密二次确认页面", hashMap);
            sendMessage(-1, (HttpError) null);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.a
    a next() {
        if (this.g) {
            this.mPayParam.addExtra("forbid_pappay", "true");
            this.mPayParam.addExtra("sign_confirm_failed", "true");
        }
        if (!this.g && !this.f7677a) {
            return null;
        }
        this.callback.c(this.mPayParam, this.mPayInfo);
        return new h(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(d dVar, JSONObject jSONObject) {
        super(dVar);
        this.h = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d
    int getPeriod() {
        return 11;
    }
}
