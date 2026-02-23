package com.xunmeng.pinduoduo.timeline.jsapi;

import android.util.Pair;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;

/* loaded from: classes6.dex */
public final /* synthetic */ class f implements ModuleServiceCallback {

    /* renamed from: a  reason: collision with root package name */
    static final ModuleServiceCallback f23438a = new f();

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onAction(Object obj) {
        JSSocial.lambda$performFriendAction$5$JSSocial((Pair) obj);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
    }

    private f() {
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str, String str2) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
    }
}
