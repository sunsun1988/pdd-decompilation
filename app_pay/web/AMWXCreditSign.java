package com.xunmeng.pinduoduo.app_pay.web;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.biz.e.d;
import com.xunmeng.pinduoduo.app_pay.biz.e.e;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMWXCreditSign extends c {
    public JSONObject createWXCreditSignStatus(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sign_status", i);
        } catch (Exception unused) {
            Logger.logE(a.d, "\u0005\u00072dJ", "0");
        }
        return jSONObject;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void signWechatCreditScore(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        if (iCommonCallBack == null) {
            Logger.logE(a.d, "\u0005\u00072dF", "0");
        } else if (bridgeRequest == null) {
            Logger.logE(a.d, "\u0005\u00072dG", "0");
            iCommonCallBack.invoke(60003, null);
        } else {
            final String optString = bridgeRequest.optString("sign_scene");
            final boolean optBoolean = bridgeRequest.optBoolean("not_need_result");
            if (TextUtils.isEmpty(optString)) {
                Logger.logE(a.d, "\u0005\u00072dH", "0");
                iCommonCallBack.invoke(60003, null);
                return;
            }
            final Fragment fragment = getFragment();
            if (fragment == null) {
                Logger.logE(a.d, "\u0005\u00072dI", "0");
                iCommonCallBack.invoke(60003, null);
                return;
            }
            final LoadingViewHolder loadingViewHolder = new LoadingViewHolder();
            d dVar = new d(optString, "before_sign", new e.a() { // from class: com.xunmeng.pinduoduo.app_pay.web.AMWXCreditSign.1
                @Override // com.xunmeng.pinduoduo.app_pay.biz.e.e.a
                public void a(String str) {
                    loadingViewHolder.hideLoading();
                    iCommonCallBack.invoke(0, AMWXCreditSign.this.createWXCreditSignStatus(1));
                }

                @Override // com.xunmeng.pinduoduo.app_pay.biz.e.e.a
                public void b(String str, String str2) {
                    loadingViewHolder.hideLoading();
                    com.xunmeng.pinduoduo.pay_core.common.c cVar = new com.xunmeng.pinduoduo.pay_core.common.c();
                    cVar.c = optBoolean;
                    cVar.b = optString;
                    cVar.f18895a = fragment.getView();
                    cVar.d = str2;
                    new com.xunmeng.pinduoduo.app_pay.core.signed.wxcredit.d(fragment, cVar, new IPaymentService.c() { // from class: com.xunmeng.pinduoduo.app_pay.web.AMWXCreditSign.1.1
                        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
                        public void b() {
                            iCommonCallBack.invoke(0, AMWXCreditSign.this.createWXCreditSignStatus(3));
                        }

                        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
                        public void c() {
                            iCommonCallBack.invoke(0, AMWXCreditSign.this.createWXCreditSignStatus(4));
                        }

                        @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
                        public void d(String str3) {
                            iCommonCallBack.invoke(0, AMWXCreditSign.this.createWXCreditSignStatus(5));
                        }
                    }).c();
                }

                @Override // com.xunmeng.pinduoduo.app_pay.biz.e.e.a
                public void j(String str, String str2) {
                    loadingViewHolder.hideLoading();
                    if (!TextUtils.equals(str2, "onSafeFailure") && !TextUtils.equals(str2, "onSafeResponseError")) {
                        iCommonCallBack.invoke(0, AMWXCreditSign.this.createWXCreditSignStatus(2));
                    } else {
                        iCommonCallBack.invoke(600243, null);
                    }
                }
            });
            loadingViewHolder.showLoading(fragment.getView(), a.d, LoadingType.BLACK);
            dVar.h();
        }
    }
}
