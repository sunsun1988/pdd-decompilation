package com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a;

import com.xunmeng.pinduoduo.chat.mallsdk.entity.MessageListItem;
import com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint;

/* loaded from: classes4.dex */
public final /* synthetic */ class v implements com.xunmeng.pinduoduo.arch.foundation.a.c {
    private final IMallSDKOpenPoint b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.c a(IMallSDKOpenPoint iMallSDKOpenPoint) {
        return new v(iMallSDKOpenPoint);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return this.b.toNew((MessageListItem) obj);
    }

    private v(IMallSDKOpenPoint iMallSDKOpenPoint) {
        this.b = iMallSDKOpenPoint;
    }
}
