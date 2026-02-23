package com.xunmeng.pinduoduo.basekit.message.apm;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MessageInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (a.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Li", "0");
            MessageCenter.getInstance().addInterceptor(new b());
            d.b();
        }
    }
}
