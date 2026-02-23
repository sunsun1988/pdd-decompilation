package com.xunmeng.pinduoduo.cdn_test;

import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T> implements QuickCall.b<T> {
    @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
    public abstract void onFailure(IOException iOException);

    @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
    public abstract void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<T> fVar);

    public void a() {
    }
}
