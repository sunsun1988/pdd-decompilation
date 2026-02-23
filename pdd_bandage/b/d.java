package com.xunmeng.pinduoduo.pdd_bandage.b;

import android.os.Bundle;
import android.os.Message;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.c.e;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements b {
    @Override // com.xunmeng.pinduoduo.pdd_bandage.b.b
    public boolean a(Message message) {
        if (message.what == 302 && (message.obj instanceof Bundle) && com.xunmeng.pinduoduo.c.a.a()) {
            ((Bundle) message.obj).putString("method", com.pushsdk.a.d);
            Logger.logI("Pdd.Bandage_MsgInterceptor", "intercept " + message.toString(), "0");
            e.b("vivo");
            return false;
        }
        return false;
    }
}
