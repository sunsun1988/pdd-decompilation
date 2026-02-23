package com.xunmeng.pinduoduo.chat.unifylayer.sync;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sync.a.c;
import com.xunmeng.pinduoduo.chat.mallsdk.g;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.IConsumerSyncDataService;
import com.xunmeng.pinduoduo.chat.unifylayer.config.a;
import com.xunmeng.pinduoduo.chat.unifylayer.config.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ConsumerSyncDataService implements IConsumerSyncDataService {
    @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.IConsumerSyncDataService
    public void onSyncDataFinish(int i, int i2) {
        if (i != 1 && i != 11) {
            if (i != 100 && i != 101) {
                onSyncDataFinishDatasdk(i, i2);
                return;
            } else {
                onSyncDataFinishMsgbox(i, i2);
                return;
            }
        }
        onSyncDataFinishMall(i, i2);
    }

    @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.IConsumerSyncDataService
    public boolean syncDataReceived(int i, String str, int i2) {
        if (i2 != 1 && i2 != 11) {
            if (i2 != 100 && i2 != 101) {
                return syncDataReceivedDatasdk(i, str, i2);
            }
            return syncDataReceivedMsgbox(i, str, i2);
        }
        return syncDataReceivedMall(i, str, i2);
    }

    private List<String> getDatasdkIdentifierList() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : b.a().b().values()) {
            arrayList.add(aVar.i());
        }
        return arrayList;
    }

    private void onSyncDataFinishDatasdk(int i, int i2) {
        if (com.aimi.android.common.build.b.k()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000735e", "0");
            return;
        }
        Iterator V = l.V(getDatasdkIdentifierList());
        while (V.hasNext()) {
            String str = (String) V.next();
            if (b.a().e(str).f() == i) {
                new c(str).b(i, i2);
            }
        }
    }

    private void onSyncDataFinishMall(int i, int i2) {
        if (com.aimi.android.common.build.b.k()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734J", "0");
        } else {
            g.a().j(i, i2);
        }
    }

    private void onSyncDataFinishMsgbox(int i, int i2) {
        com.xunmeng.pinduoduo.chat.messagebox.sync.a.a().c(i, i2);
    }

    private boolean syncConversation(String str, int i, String str2) {
        if (b.a().e(str).g() != i) {
            return false;
        }
        new com.xunmeng.pinduoduo.chat.datasdk.sync.a.a(str).a(1, str2, i, false);
        return true;
    }

    private boolean syncDataReceivedDatasdk(int i, String str, int i2) {
        boolean z = false;
        if (com.aimi.android.common.build.b.k()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007351", "0");
            return false;
        }
        Iterator V = l.V(getDatasdkIdentifierList());
        while (V.hasNext()) {
            String str2 = (String) V.next();
            boolean syncMessage = syncMessage(str2, i, str, i2);
            boolean syncConversation = syncConversation(str2, i2, str);
            if (syncMessage || syncConversation) {
                z = true;
            }
        }
        return z;
    }

    private boolean syncDataReceivedMall(int i, String str, int i2) {
        if (com.aimi.android.common.build.b.k()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734y", "0");
            return false;
        }
        g.a().i(i, str, i2);
        return true;
    }

    private boolean syncDataReceivedMsgbox(int i, String str, int i2) {
        com.xunmeng.pinduoduo.chat.messagebox.sync.a.a().b(i, str, i2, true);
        return true;
    }

    private boolean syncMessage(String str, int i, String str2, int i2) {
        if (b.a().e(str).f() != i2) {
            return false;
        }
        new c(str).a(i, str2, i2, false);
        return true;
    }
}
