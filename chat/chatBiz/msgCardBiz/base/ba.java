package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

/* loaded from: classes3.dex */
public final /* synthetic */ class ba implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10390a = new ba();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String replaceFirst;
        replaceFirst = ((String) obj).replaceFirst("^https://", com.pushsdk.a.d);
        return replaceFirst;
    }

    private ba() {
    }
}
