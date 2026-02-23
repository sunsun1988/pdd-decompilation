package com.xunmeng.pinduoduo.social.mall.a.b;

import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;

/* loaded from: classes5.dex */
public final /* synthetic */ class u implements ModuleServiceCallback {

    /* renamed from: a  reason: collision with root package name */
    static final ModuleServiceCallback f22275a = new u();

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onAction(Object obj) {
        p.f((String) obj);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str, String str2) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
    }

    private u() {
    }
}
