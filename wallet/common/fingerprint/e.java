package com.xunmeng.pinduoduo.wallet.common.fingerprint;

import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends com.xunmeng.pinduoduo.wallet.common.util.a.b {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.util.a.b
    public String a() {
        return "PDD_WALLET_FINGERPRINT_KEY_" + com.aimi.android.common.auth.b.g();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.util.a.b
    protected void e(Exception exc) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "error_stack", Log.getStackTraceString(exc));
        WalletMarmot.d(WalletMarmot.MarmotError.FINGERPRINT_EXCEPTION).g(hashMap).l();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.util.a.b
    protected String d() {
        return "DDPay.FingerprintSignatureUtils";
    }
}
