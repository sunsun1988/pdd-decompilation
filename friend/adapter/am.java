package com.xunmeng.pinduoduo.friend.adapter;

import android.util.Pair;
import com.xunmeng.pinduoduo.friend.adapter.ai;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;

/* loaded from: classes4.dex */
public final /* synthetic */ class am implements ModuleServiceCallback {

    /* renamed from: a  reason: collision with root package name */
    static final ModuleServiceCallback f15340a = new am();

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onAction(Object obj) {
        ai.AnonymousClass1.f((Pair) obj);
    }

    private am() {
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str, String str2) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
    }
}
