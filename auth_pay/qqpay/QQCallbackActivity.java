package com.xunmeng.pinduoduo.auth_pay.qqpay;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mobileqq.openpay.api.IOpenApi;
import com.tencent.mobileqq.openpay.api.IOpenApiListener;
import com.tencent.mobileqq.openpay.api.OpenApiFactory;
import com.tencent.mobileqq.openpay.data.base.BaseResponse;
import com.tencent.mobileqq.openpay.data.pay.PayResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class QQCallbackActivity extends Activity implements IOpenApiListener {

    /* renamed from: a  reason: collision with root package name */
    IOpenApi f8643a;

    private void c(PayResultInfo payResultInfo) {
        Message0 message0 = new Message0("pay_message");
        message0.put("extra", payResultInfo);
        MessageCenter.getInstance().send(message0);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Bundle bundle2;
        PayResponse payResponse;
        String str;
        super.onCreate(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fk", "0");
        IOpenApi openApiFactory = OpenApiFactory.getInstance(this, com.xunmeng.pinduoduo.j.a.a().c());
        this.f8643a = openApiFactory;
        try {
            if (!openApiFactory.handleIntent(getIntent(), this)) {
                Intent intent = getIntent();
                Integer num = null;
                if (intent != null) {
                    bundle2 = intent.getExtras();
                } else {
                    bundle2 = null;
                }
                if (bundle2 != null) {
                    payResponse = new PayResponse();
                    payResponse.fromBundle(bundle2);
                    payResponse.retCode = bundle2.getInt("_mqqpay_baseresp_retcode", -9999999);
                } else {
                    payResponse = null;
                }
                Object[] objArr = new Object[2];
                if (bundle2 != null) {
                    str = bundle2.getString("com_tencent_mobileqq_open_pay");
                } else {
                    str = null;
                }
                objArr[0] = str;
                if (payResponse != null) {
                    num = Integer.valueOf(payResponse.apiMark);
                }
                objArr[1] = num;
                Logger.logW("QQCallbackActivity", "[onCreate] qq api not handled, pkg name: %s, api ,mark: %s", "0", objArr);
                onOpenResponse(payResponse);
            }
        } catch (Throwable th) {
            Logger.e("QQCallbackActivity", th);
            finish();
        }
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072FK", "0");
        super.onNewIntent(intent);
        setIntent(intent);
        try {
            this.f8643a.handleIntent(intent, this);
        } catch (Throwable th) {
            Logger.w("QQCallbackActivity", th);
            finish();
        }
    }

    @Override // com.tencent.mobileqq.openpay.api.IOpenApiListener
    public void onOpenResponse(BaseResponse baseResponse) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072FL", "0");
        PayResultInfo payResultInfo = new PayResultInfo();
        int i = 3;
        payResultInfo.setPaymentType(3);
        if (baseResponse == null) {
            payResultInfo.setPayResult(2);
        } else if (baseResponse instanceof PayResponse) {
            PayResponse payResponse = (PayResponse) baseResponse;
            if (payResponse.isSuccess()) {
                payResultInfo.setPayResult(1);
            } else {
                if (payResponse.retCode != -1) {
                    i = 2;
                }
                payResultInfo.setPayResult(i);
                payResultInfo.addExtra("sdk_return_code", String.valueOf(payResponse.retCode));
                payResultInfo.addExtra("sdk_return_msg", payResponse.retMsg);
            }
        } else {
            payResultInfo.setPayResult(2);
        }
        c(payResultInfo);
        runOnUiThread(new Runnable(this) { // from class: com.xunmeng.pinduoduo.auth_pay.qqpay.a

            /* renamed from: a  reason: collision with root package name */
            private final QQCallbackActivity f8644a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8644a.b();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8644a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }
}
