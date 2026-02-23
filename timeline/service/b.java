package com.xunmeng.pinduoduo.timeline.service;

import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;

/* loaded from: classes6.dex */
public final /* synthetic */ class b implements ModuleServiceCallback {

    /* renamed from: a  reason: collision with root package name */
    static final ModuleServiceCallback f24778a = new b();

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onAction(Object obj) {
        TimelineAction.lambda$refreshMoments$0$TimelineAction((MomentResp) obj);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
    }

    private b() {
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str, String str2) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
    }
}
