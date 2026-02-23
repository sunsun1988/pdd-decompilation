package com.xunmeng.pinduoduo.wallet.common.dc;

import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.goldenarch.IGoldenArchCertificateService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DigitalCertNetCommProvider implements IGoldenArchCertificateService {
    @Override // com.xunmeng.goldenarch.IGoldenArchCertificateService
    public IGoldenArchCertificateService.a getCertInfo() {
        String str;
        String str2;
        IGoldenArchCertificateService.a aVar = new IGoldenArchCertificateService.a();
        Pair<String, String> f = b.a().f();
        if (f.first == null) {
            str = com.pushsdk.a.d;
        } else {
            str = (String) f.first;
        }
        aVar.f2882a = str;
        if (f.second == null) {
            str2 = com.pushsdk.a.d;
        } else {
            str2 = (String) f.second;
        }
        aVar.b = str2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fc\u0005\u0007%s\u0005\u0007%s", "0", f.first, f.second);
        return aVar;
    }

    @Override // com.xunmeng.goldenarch.IGoldenArchCertificateService
    public void suspendCert(String str) {
        Logger.logI("DDPay.DigitalCertNetCommProvider", "[suspend]: " + str, "0");
        b.a().deleteLocalCert(str, false);
    }
}
