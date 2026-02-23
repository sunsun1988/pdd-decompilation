package com.xunmeng.pinduoduo.social.common.looper;

import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f21854a = new e();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((WeakReference) obj).get();
    }

    private e() {
    }
}
