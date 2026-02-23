package com.xunmeng.pinduoduo.web;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    static final MessageReceiver f25929a = new a();

    private a() {
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        AppWebApiImpl.lambda$registerRefreshUA$0$AppWebApiImpl(message0);
    }
}
