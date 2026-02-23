package com.xunmeng.pinduoduo.timeline.media_browser.component;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;

/* loaded from: classes6.dex */
public final /* synthetic */ class bd implements ModuleServiceCallback {

    /* renamed from: a  reason: collision with root package name */
    static final ModuleServiceCallback f23557a = new bd();

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onAction(Object obj) {
        PLog.logI("PxqMallThumbUpComponent", "toSendQuoteQuest unQuoted: action = " + ((String) obj), "0");
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
    }

    private bd() {
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
    public void onError(int i, String str, String str2) {
        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
    }
}
