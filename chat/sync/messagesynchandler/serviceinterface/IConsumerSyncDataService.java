package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface;

import com.xunmeng.router.GlobalService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface IConsumerSyncDataService extends GlobalService {
    void onSyncDataFinish(int i, int i2);

    boolean syncDataReceived(int i, String str, int i2);
}
