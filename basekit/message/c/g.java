package com.xunmeng.pinduoduo.basekit.message.c;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class g {
    public static void a(f fVar, d dVar) {
        Message0 message0 = dVar.f8795a;
        MessageReceiver messageReceiver = dVar.b;
        d.e(dVar);
        messageReceiver.onReceive(message0);
    }
}
