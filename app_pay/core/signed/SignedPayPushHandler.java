package com.xunmeng.pinduoduo.app_pay.core.signed;

import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SignedPayPushHandler implements com.xunmeng.basiccomponent.titan.push.b {
    private String c;
    private String d;
    private a e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(SignedPayResult signedPayResult);
    }

    private SignedPayResult f(TitanPushMessage titanPushMessage) {
        if (titanPushMessage != null && (10050 == titanPushMessage.bizType || 3 == titanPushMessage.bizType || 10137 == titanPushMessage.bizType)) {
            return (SignedPayResult) JSONFormatUtils.fromJson(titanPushMessage.msgBody, SignedPayResult.class);
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072d2", "0");
        return null;
    }

    public void b(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dQ", "0");
        this.e = null;
        i.w(i);
    }

    public SignedPayPushHandler(String str, String str2) {
        this.c = str;
        this.d = str2;
    }

    public void a(int i, a aVar) {
        b(i);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ds", "0");
        this.e = aVar;
        i.o(i, this);
    }

    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        SignedPayResult f = f(titanPushMessage);
        if (f != null) {
            String orderSn = f.getOrderSn();
            String channel = f.getChannel();
            if (orderSn != null && l.R(orderSn, this.c) && channel != null && l.R(channel, this.d)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072cJ", "0");
                a aVar = this.e;
                if (aVar == null) {
                    return true;
                }
                aVar.a(f);
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072cK", "0");
        }
        return false;
    }
}
