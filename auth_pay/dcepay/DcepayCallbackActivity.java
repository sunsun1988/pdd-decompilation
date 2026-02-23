package com.xunmeng.pinduoduo.auth_pay.dcepay;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DcepayCallbackActivity extends Activity {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String a2;
        char c;
        super.onCreate(bundle);
        try {
            Uri data = getIntent().getData();
            PayResultInfo payResultInfo = new PayResultInfo();
            payResultInfo.setPaymentType(18);
            if (data != null && (a2 = q.a(data, "procSts")) != null) {
                switch (l.i(a2)) {
                    case 1477632:
                        if (l.R(a2, "0000")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1477633:
                        if (l.R(a2, "0001")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1477634:
                        if (l.R(a2, "0002")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1477635:
                        if (l.R(a2, "0003")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1477636:
                        if (l.R(a2, "0004")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c != 0 && c != 1 && c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            payResultInfo.setPayResult(-1);
                        } else {
                            payResultInfo.setPayResult(3);
                        }
                    } else {
                        payResultInfo.setPayResult(2);
                    }
                } else {
                    payResultInfo.setPayResult(1);
                }
            } else {
                payResultInfo.setPayResultCode(2);
            }
            Message0 message0 = new Message0("pay_message");
            message0.put("extra", payResultInfo);
            MessageCenter.getInstance().send(message0);
            finish();
            com.xunmeng.pdd_av_foundation.a.a.c();
        } catch (Throwable th) {
            Logger.w("Pay.DcepayCallbackActivity", th);
            finish();
            com.xunmeng.pdd_av_foundation.a.a.c();
        }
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
