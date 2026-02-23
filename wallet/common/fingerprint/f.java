package com.xunmeng.pinduoduo.wallet.common.fingerprint;

import android.app.Activity;
import android.os.Build;
import android.support.v4.a.a.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.FingerprintAuthenticateDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.c;
import com.xunmeng.pinduoduo.wallet.common.util.WalletSignatureException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void c(int i);

        Map<String, String> d(String str);

        FingerprintAuthenticateDialogFragment.a e();

        void f(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment);

        void g(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, String str, String str2);

        void h(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, int i, CharSequence charSequence);

        void i(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment);

        void j(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment);
    }

    public static void b(c cVar, a aVar) {
        d(true, cVar, aVar);
    }

    public static void c(c cVar, a aVar) {
        d(false, cVar, aVar);
    }

    private static void d(boolean z, c cVar, final a aVar) {
        try {
            cVar.i(z, new c.b() { // from class: com.xunmeng.pinduoduo.wallet.common.fingerprint.f.1
                String h;
                FingerprintAuthenticateDialogFragment i;

                @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.b
                public void a(int i) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075FA\u0005\u0007%s", "0", Integer.valueOf(i));
                    a aVar2 = a.this;
                    if (aVar2 != null) {
                        aVar2.c(i);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.b
                public void e(int i, CharSequence charSequence) {
                    boolean z2 = false;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gp\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), charSequence);
                    if ((Build.VERSION.SDK_INT >= 23 && i == 5) || (Build.VERSION.SDK_INT >= 27 && i == 10)) {
                        z2 = true;
                    }
                    a aVar2 = a.this;
                    if (aVar2 != null) {
                        if (z2) {
                            aVar2.j(this.i);
                        } else {
                            aVar2.h(this.i, i, charSequence);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.b
                public void c(c.a aVar2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075FB", "0");
                    a aVar3 = a.this;
                    if (aVar3 != null) {
                        FingerprintAuthenticateDialogFragment.a e = aVar3.e();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gn", "0");
                        this.i = e.f();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Go", "0");
                        this.i.a(aVar2);
                        a.this.f(this.i);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.b
                public Map<String, String> d() {
                    a aVar2 = a.this;
                    if (aVar2 != null) {
                        return aVar2.d(this.h);
                    }
                    return null;
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.b
                public void f(a.b bVar, String str) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gq", "0");
                    a aVar2 = a.this;
                    if (aVar2 != null) {
                        aVar2.g(this.i, this.h, str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.b
                public void g() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gr", "0");
                    a aVar2 = a.this;
                    if (aVar2 != null) {
                        aVar2.i(this.i);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.c.b
                public void b(String str) {
                    this.h = str;
                }
            });
        } catch (WalletSignatureException e) {
            Logger.e("DDPay.WalletFingerprintHelper", "[execFingerprintAuth]", e);
            if (aVar != null) {
                aVar.c(e.getError());
            }
        }
    }

    public static void a(Activity activity, c cVar, a aVar) {
        String str;
        String str2;
        if (aa.a()) {
            HashMap hashMap = new HashMap();
            if (activity instanceof BaseActivity) {
                PageStack pageStack = ((BaseActivity) activity).getPageStack();
                str2 = pageStack.page_url;
                str = pageStack.getActivityName();
            } else {
                str = com.pushsdk.a.d;
                str2 = str;
            }
            l.I(hashMap, "page_url", str2);
            l.I(hashMap, "activity_name", str);
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075FC\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            WalletMarmot.d(WalletMarmot.MarmotError.PAY_OPEN_BIOMETRIC_JSAPI_FAST_CLICK).g(hashMap).l();
        }
        b(cVar, aVar);
    }
}
