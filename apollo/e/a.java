package com.xunmeng.pinduoduo.apollo.e;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.internal.UpdateManager;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements MessageReceiver {
    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        String a2 = c.c().e().a();
        String f = com.xunmeng.pinduoduo.apollo.a.i.s("mango-config", true).get().f("KEY_LOCAL_PROPERTY_PREFIX_" + UpdateManager.ResourceType.MONICA + UpdateManager.LocalProperty.PDD_ID, com.pushsdk.a.d);
        if (TextUtils.equals(a2, f)) {
            Logger.logW("Apollo.PddIdReceiver", "pddId is equal: " + a2, "0");
            return;
        }
        Logger.logI("Apollo.PddIdReceiver", "onReceive pddId: " + a2 + " lastPddId：" + f, "0");
        a();
    }

    private void a() {
        com.xunmeng.pinduoduo.apollo.a.p();
        com.xunmeng.pinduoduo.apollo.a.q();
    }
}
