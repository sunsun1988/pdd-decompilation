package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

/* loaded from: classes3.dex */
public final /* synthetic */ class az implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10389a = new az();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String replaceFirst;
        replaceFirst = ((String) obj).replaceFirst("^http://", com.pushsdk.a.d);
        return replaceFirst;
    }

    private az() {
    }
}
