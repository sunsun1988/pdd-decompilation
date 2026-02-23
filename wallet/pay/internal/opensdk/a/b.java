package com.xunmeng.pinduoduo.wallet.pay.internal.opensdk.a;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.network.g;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet_api.entity.PayReq;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.wallet.common.network.a<PayInfoResult> {
    private final a d;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(PayInfoResult payInfoResult);

        void c(boolean z);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.network.i
    /* renamed from: c */
    public void onResponseErrorWithAction(int i, HttpError httpError, PayInfoResult payInfoResult, Action action) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MU\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
        this.d.c(false);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
    public void onFailure(Exception exc) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ni\u0005\u0007%s", "0", Log.getStackTraceString(exc));
        this.d.c(true);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.network.i
    /* renamed from: b */
    public void onResponseSuccess(int i, PayInfoResult payInfoResult) {
        if (payInfoResult == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075ML", "0");
            this.d.c(false);
            return;
        }
        this.d.b(payInfoResult);
    }

    public b(a aVar) {
        this.d = aVar;
    }

    public void a(PayReq payReq) {
        if (!payReq.checkArgs()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075MK", "0");
            this.d.c(false);
            return;
        }
        n.h(null, new g().c("service_code", 100010).c("prepay_id", payReq.prepayId).c("merchant_id", payReq.merchantId), this);
    }
}
